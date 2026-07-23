// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.throttle;

import static com.hedera.hapi.node.base.HederaFunctionality.CONTRACT_CALL;
import static com.hedera.hapi.node.base.HederaFunctionality.CONTRACT_CALL_LOCAL;
import static com.hedera.hapi.node.base.HederaFunctionality.CONTRACT_CREATE;
import static com.hedera.hapi.node.base.HederaFunctionality.CRYPTO_CREATE;
import static com.hedera.hapi.node.base.HederaFunctionality.CRYPTO_GET_ACCOUNT_BALANCE;
import static com.hedera.hapi.node.base.HederaFunctionality.CRYPTO_TRANSFER;
import static com.hedera.hapi.node.base.HederaFunctionality.ETHEREUM_TRANSACTION;
import static com.hedera.hapi.node.base.HederaFunctionality.HOOK_DISPATCH;
import static com.hedera.hapi.node.base.HederaFunctionality.TOKEN_ASSOCIATE_TO_ACCOUNT;
import static com.hedera.hapi.util.HapiUtils.functionOf;
import static com.hedera.node.app.hapi.utils.CommonPbjConverters.fromPbj;
import static com.hedera.node.app.hapi.utils.ethereum.EthTxData.populateEthTxData;
import static com.hedera.node.app.hapi.utils.sysfiles.domain.throttling.ScaleFactor.ONE_TO_ONE;
import static com.hedera.node.app.hapi.utils.throttles.LeakyBucketThrottle.DEFAULT_BURST_SECONDS;
import static com.hedera.node.app.service.schedule.impl.handlers.HandlerUtility.childAsOrdinary;
import static com.hedera.node.app.service.token.AliasUtils.isAlias;
import static com.hedera.node.app.service.token.AliasUtils.isEntityNumAlias;
import static com.hedera.node.app.service.token.AliasUtils.isOfEvmAddressSize;
import static com.hedera.node.app.service.token.AliasUtils.isSerializedProtoKey;
import static com.hedera.node.app.throttle.ThrottleAccumulator.ThrottleType.FRONTEND_THROTTLE;
import static com.hedera.node.app.throttle.ThrottleAccumulator.ThrottleType.NOOP_THROTTLE;
import static java.util.Collections.emptyList;
import static java.util.Objects.requireNonNull;
import static org.hiero.hapi.fees.HighVolumePricingCalculator.HIGH_VOLUME_THROTTLE_FUNCTIONS;
import com.google.common.annotations.VisibleForTesting;
import com.hedera.hapi.node.base.AccountAmount;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.EvmHookCall;
import com.hedera.hapi.node.base.HederaFunctionality;
import com.hedera.hapi.node.base.HookCall;
import com.hedera.hapi.node.base.NftTransfer;
import com.hedera.hapi.node.base.Timestamp;
import com.hedera.hapi.node.base.TokenID;
import com.hedera.hapi.node.base.TransactionID;
import com.hedera.hapi.node.base.TransferList;
import com.hedera.hapi.node.contract.ContractCallLocalQuery;
import com.hedera.hapi.node.hooks.HookExecution;
import com.hedera.hapi.node.state.schedule.Schedule;
import com.hedera.hapi.node.token.CryptoTransferTransactionBody;
import com.hedera.hapi.node.token.TokenMintTransactionBody;
import com.hedera.hapi.node.transaction.Query;
import com.hedera.hapi.node.transaction.ThrottleDefinitions;
import com.hedera.hapi.node.transaction.TransactionBody;
import com.hedera.hapi.util.UnknownHederaFunctionality;
import com.hedera.node.app.hapi.utils.ethereum.EthTxData;
import com.hedera.node.app.hapi.utils.sysfiles.domain.throttling.ThrottleBucket;
import com.hedera.node.app.hapi.utils.sysfiles.domain.throttling.ThrottleGroup;
import com.hedera.node.app.hapi.utils.throttles.DeterministicThrottle;
import com.hedera.node.app.hapi.utils.throttles.LeakyBucketDeterministicThrottle;
import com.hedera.node.app.hapi.utils.throttles.OpsDurationDeterministicThrottle;
import com.hedera.node.app.service.entityid.EntityIdService;
import com.hedera.node.app.service.entityid.impl.ReadableEntityIdStoreImpl;
import com.hedera.node.app.service.schedule.ScheduleService;
import com.hedera.node.app.service.schedule.impl.ReadableScheduleStoreImpl;
import com.hedera.node.app.service.token.ReadableAccountStore;
import com.hedera.node.app.service.token.ReadableTokenRelationStore;
import com.hedera.node.app.spi.workflows.HandleException;
import com.hedera.node.app.store.ReadableStoreFactoryImpl;
import com.hedera.node.app.workflows.TransactionInfo;
import com.hedera.node.config.data.AccountsConfig;
import com.hedera.node.config.data.ContractsConfig;
import com.hedera.node.config.data.EntitiesConfig;
import com.hedera.node.config.data.FeesConfig;
import com.hedera.node.config.data.HederaConfig;
import com.hedera.node.config.data.JumboTransactionsConfig;
import com.hedera.node.config.data.LedgerConfig;
import com.hedera.node.config.data.NetworkAdminConfig;
import com.hedera.node.config.data.SchedulingConfig;
import com.hedera.node.config.data.TokensConfig;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.swirlds.config.api.Configuration;
import com.swirlds.state.State;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.math.BigInteger;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.function.IntSupplier;
import java.util.function.Supplier;
import org.apache.commons.lang3.tuple.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Keeps track of the amount of usage of different TPS throttle categories and gas, and returns whether a given
 * transaction or query should be throttled based on that.
 * Meant to be used in single-threaded context only as part of the {@link com.hedera.node.app.workflows.handle.HandleWorkflow}.
 */
public class ThrottleAccumulator {

    private static final Logger log = LogManager.getLogger(ThrottleAccumulator.class);

    private static final Set<HederaFunctionality> CONTRACT_FUNCTIONS = EnumSet.of(CONTRACT_CALL_LOCAL, CONTRACT_CALL, CONTRACT_CREATE, ETHEREUM_TRANSACTION, HOOK_DISPATCH);

    private static final Set<HederaFunctionality> AUTO_CREATE_FUNCTIONS = EnumSet.of(CRYPTO_TRANSFER, ETHEREUM_TRANSACTION);

    private static final int UNKNOWN_NUM_IMPLICIT_CREATIONS = -1;

    private EnumMap<HederaFunctionality, ThrottleReqsManager> functionReqs = new EnumMap<>(HederaFunctionality.class);

    private EnumMap<HederaFunctionality, ThrottleReqsManager> highVolumeFunctionReqs = new EnumMap<>(HederaFunctionality.class);

    private boolean lastTxnWasGasThrottled;

    private LeakyBucketDeterministicThrottle bytesThrottle;

    private LeakyBucketDeterministicThrottle gasThrottle;

    private OpsDurationDeterministicThrottle contractOpsDurationThrottle;

    private List<DeterministicThrottle> activeThrottles = emptyList();

    private List<DeterministicThrottle> highVolumeActiveThrottles = emptyList();

    @Nullable
    private final ThrottleMetrics throttleMetrics;

    private final Supplier<Configuration> configSupplier;

    private final IntSupplier capacitySplitSource;

    private final ThrottleType throttleType;

    private final Verbose verbose;

    /**
     * Whether the accumulator should log verbose definitions.
     */
    public enum Verbose {

        YES, NO
    }

    public ThrottleAccumulator(@NonNull final Supplier<Configuration> configSupplier, @NonNull final IntSupplier capacitySplitSource, @NonNull final ThrottleType throttleType) {
        this(capacitySplitSource, configSupplier, throttleType, null, Verbose.NO);
    }

    public ThrottleAccumulator(@NonNull final IntSupplier capacitySplitSource, @NonNull final Supplier<Configuration> configSupplier, @NonNull final ThrottleType throttleType, @Nullable final ThrottleMetrics throttleMetrics, @NonNull final Verbose verbose) {
        this.configSupplier = requireNonNull(configSupplier, "configProvider must not be null");
        this.capacitySplitSource = requireNonNull(capacitySplitSource, "capacitySplitSource must not be null");
        this.throttleType = requireNonNull(throttleType, "throttleType must not be null");
        this.verbose = requireNonNull(verbose);
        this.throttleMetrics = throttleMetrics;
    }

    // For testing purposes, in practice the gas throttle is
    // lazy-initialized based on the configuration before handling
    // any transactions
    @VisibleForTesting
    public ThrottleAccumulator(@NonNull final IntSupplier capacitySplitSource, @NonNull final Supplier<Configuration> configSupplier, @NonNull final ThrottleType throttleType, @NonNull final ThrottleMetrics throttleMetrics, @NonNull final LeakyBucketDeterministicThrottle gasThrottle, @NonNull final LeakyBucketDeterministicThrottle bytesThrottle, @NonNull final OpsDurationDeterministicThrottle contractOsDurationThrottle) {
        this.configSupplier = requireNonNull(configSupplier, "configProvider must not be null");
        this.capacitySplitSource = requireNonNull(capacitySplitSource, "capacitySplitSource must not be null");
        this.throttleType = requireNonNull(throttleType, "throttleType must not be null");
        this.gasThrottle = requireNonNull(gasThrottle, "gasThrottle must not be null");
        this.bytesThrottle = requireNonNull(bytesThrottle, "bytesThrottle must not be null");
        this.contractOpsDurationThrottle = requireNonNull(contractOsDurationThrottle, "contractOsDurationThrottle must not be null");
        this.throttleMetrics = throttleMetrics;
        this.throttleMetrics.setupGasThrottleMetric(gasThrottle, configSupplier.get());
        this.verbose = Verbose.YES;
    }

    public boolean checkAndEnforceThrottle(@NonNull final TransactionInfo txnInfo, @NonNull final Instant now, @NonNull final State state, @Nullable final List<ThrottleUsage> throttleUsages, final boolean gasThrottleAlwaysEnabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long availableOpsDurationCapacity(@NonNull final Instant now) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void consumeOpsDurationThrottleCapacity(final long opsDurationUnitsToConsume, @NonNull final Instant now) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean checkAndEnforceThrottle(@NonNull final HederaFunctionality queryFunction, @NonNull final Instant now, @NonNull final Query query, @NonNull final State state, @Nullable final AccountID queryPayerId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private int getAssociationCount(@NonNull final Query query, @NonNull final ReadableAccountStore accountStore) {
        final var hasAccountID = query.cryptogetAccountBalanceOrThrow().hasAccountID();
        final var hasContractID = query.cryptogetAccountBalanceOrThrow().hasContractID();
        if (hasAccountID) {
            final var accountID = query.cryptogetAccountBalanceOrThrow().accountIDOrThrow();
            final var account = accountStore.getAliasedAccountById(accountID);
            if (account != null) {
                return account.numberAssociations();
            }
        } else if (hasContractID) {
            final var contractID = query.cryptogetAccountBalanceOrThrow().contractIDOrThrow();
            final var account = accountStore.getContractById(contractID);
            if (account != null) {
                return account.numberAssociations();
            }
        }
        return 0;
    }

    public boolean shouldThrottleNOfUnscaled(final int n, @NonNull final HederaFunctionality function, @NonNull final Instant consensusTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void leakCapacityForNOfUnscaled(final int n, @NonNull final HederaFunctionality function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void leakUnusedGasPreviouslyReserved(@NonNull final TransactionInfo txnInfo, final long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public List<DeterministicThrottle> allActiveThrottles() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public List<DeterministicThrottle> allActiveHighVolumeThrottles() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public List<DeterministicThrottle> allActiveThrottlesIncludingHighVolume() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public List<DeterministicThrottle> activeThrottlesFor(@NonNull final HederaFunctionality function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean wasLastTxnGasThrottled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isGasThrottled(@NonNull final HederaFunctionality functionality) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean canAutoCreate(@NonNull final HederaFunctionality function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean canAutoAssociate(@NonNull final HederaFunctionality function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void updateAllMetrics() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean shouldThrottleTxn(@NonNull final TransactionInfo txnInfo, @NonNull final Instant now, @NonNull final State state, @Nullable final List<ThrottleUsage> throttleUsages, final boolean gasThrottleAlwaysEnabled) {
        final var function = txnInfo.functionality();
        final var txBody = txnInfo.txBody();
        final var configuration = configSupplier.get();
        final boolean isJumboTransactionsEnabled = configuration.getConfigData(JumboTransactionsConfig.class).isEnabled();
        // Note that by payer exempt from throttling we mean just that those transactions will not be throttled,
        // such payer accounts neither impact the throttles nor are they impacted by them
        // In the current mono-service implementation we have the same behavior, additionally it is
        // possible that transaction can also be exempt from affecting congestion levels separate from throttle
        // exemption
        // but this is only possible for the case of triggered transactions which is not yet implemented (see
        // MonoMultiplierSources.java)
        final boolean isPayerThrottleExempt = throttleExempt(txnInfo.payerID(), configuration);
        if (isPayerThrottleExempt) {
            return false;
        }
        final boolean throttleByGasFlag = configuration.getConfigData(ContractsConfig.class).throttleThrottleByGas();
        final boolean shouldThrottleByGas = throttleByGasFlag || gasThrottleAlwaysEnabled;
        if (shouldThrottleByGas && isGasExhausted(txnInfo, now, throttleUsages)) {
            lastTxnWasGasThrottled = true;
            return true;
        }
        if (isJumboTransactionsEnabled) {
            final var allowedHederaFunctionalities = configuration.getConfigData(JumboTransactionsConfig.class).allowedHederaFunctionalities();
            if (allowedHederaFunctionalities.contains(fromPbj(txnInfo.functionality()))) {
                final var bytesUsage = txnInfo.signedTx().protobufSize();
                final var maxRegularTxnSize = configuration.getConfigData(HederaConfig.class).transactionMaxBytes();
                final var excessBytes = bytesUsage > maxRegularTxnSize ? bytesUsage - maxRegularTxnSize : 0;
                if (shouldThrottleBasedExcessBytes(excessBytes, now, throttleUsages)) {
                    return true;
                }
            }
        }
        int transferImplicitCreationsCount = 0;
        if (function == CRYPTO_TRANSFER) {
            final var accountStore = new ReadableStoreFactoryImpl(state).readableStore(ReadableAccountStore.class);
            transferImplicitCreationsCount = getImplicitCreationsCount(txBody, accountStore);
        }
        // Check if this is a high-volume transaction and use appropriate throttle bucket.
        // Verify feature flags here (mirrors the ingest-time guard in IngestChecker) so a config
        // toggle between ingest and consensus does not silently route to the wrong throttle bucket.
        final boolean highVolumeEnabled = configuration.getConfigData(FeesConfig.class).simpleFeesEnabled() && configuration.getConfigData(NetworkAdminConfig.class).highVolumeThrottlesEnabled();
        final boolean isHighVolumeTxn = txBody.highVolume() && highVolumeEnabled;
        final boolean isHighVolumeFunction = HIGH_VOLUME_THROTTLE_FUNCTIONS.contains(function);
        final boolean useHighVolumeBucket = shouldUseHighVolumeBucket(isHighVolumeTxn, isHighVolumeFunction, function, transferImplicitCreationsCount);
        final var targetFunctionReqs = useHighVolumeBucket ? highVolumeFunctionReqs : functionReqs;
        final var manager = targetFunctionReqs.get(function);
        // If high-volume flag is set but no high-volume bucket exists for this function,
        // fall back to normal throttle bucket
        final var effectiveManager = (manager == null && useHighVolumeBucket) ? functionReqs.get(function) : manager;
        if (effectiveManager == null) {
            return true;
        }
        return switch(function) {
            case SCHEDULE_CREATE ->
                shouldThrottleScheduleCreate(effectiveManager, txnInfo, now, state, throttleUsages, useHighVolumeBucket);
            case TOKEN_MINT ->
                shouldThrottleMint(effectiveManager, txBody.tokenMintOrThrow(), now, configuration, throttleUsages);
            case CRYPTO_TRANSFER ->
                {
                    final var relationStore = new ReadableStoreFactoryImpl(state).readableStore(ReadableTokenRelationStore.class);
                    yield shouldThrottleCryptoTransfer(effectiveManager, now, configuration, transferImplicitCreationsCount, getAutoAssociationsCount(txBody, relationStore), throttleUsages, useHighVolumeBucket);
                }
            case ETHEREUM_TRANSACTION ->
                {
                    final var accountStore = new ReadableStoreFactoryImpl(state).readableStore(ReadableAccountStore.class);
                    yield shouldThrottleEthTxn(effectiveManager, now, getImplicitCreationsCount(txBody, accountStore), throttleUsages, useHighVolumeBucket);
                }
            default ->
                !effectiveManager.allReqsMetAt(now, throttleUsages);
        };
    }

    /**
     * Returns whether to use the high-volume bucket for the given transaction. If the transaction is a crypto transfer,
     * the high volume bucket is only used if the transaction has implicit creations.
     *
     * @param isHighVolumeTxn whether the transaction is high volume
     * @param isHighVolumeFunction whether the function is high volume
     * @param function the functionality of the transaction
     * @param transferImplicitCreationsCount the number of implicit creations in the transaction
     * @return whether to use the high-volume bucket
     */
    private boolean shouldUseHighVolumeBucket(final boolean isHighVolumeTxn, final boolean isHighVolumeFunction, @NonNull final HederaFunctionality function, final int transferImplicitCreationsCount) {
        if (!(isHighVolumeTxn && isHighVolumeFunction)) {
            return false;
        }
        if (function != CRYPTO_TRANSFER) {
            return true;
        }
        if (transferImplicitCreationsCount > 0) {
            return true;
        }
        // A CRYPTO_TRANSFER with highVolume=true but no implicit creations receives no throttle or
        // pricing benefit from the flag.  Log at DEBUG level to aid diagnosis without flooding logs.
        log.debug("CRYPTO_TRANSFER has highVolume=true but no implicit creations; high-volume flag has no effect");
        return false;
    }

    private boolean shouldThrottleScheduleCreate(final ThrottleReqsManager manager, final TransactionInfo txnInfo, final Instant now, final State state, List<ThrottleUsage> throttleUsages, final boolean useHighVolumeBucket) {
        final var txnBody = txnInfo.txBody();
        final var op = txnBody.scheduleCreateOrThrow();
        if (!op.hasScheduledTransactionBody()) {
            return true;
        }
        final var scheduled = op.scheduledTransactionBodyOrThrow();
        final var schedule = Schedule.newBuilder().originalCreateTransaction(txnBody).payerAccountId(txnInfo.payerID()).scheduledTransaction(scheduled).build();
        final TransactionBody innerTxn;
        final HederaFunctionality scheduledFunction;
        try {
            innerTxn = childAsOrdinary(schedule);
            scheduledFunction = functionOf(innerTxn);
        } catch (HandleException | UnknownHederaFunctionality ex) {
            log.debug("ScheduleCreate was associated with an invalid txn.", ex);
            return true;
        }
        // maintain legacy behaviour
        final var config = configSupplier.get();
        final var schedulingConfig = config.getConfigData(SchedulingConfig.class);
        if (!schedulingConfig.longTermEnabled()) {
            if (scheduledFunction == CRYPTO_TRANSFER) {
                final var transfer = scheduled.cryptoTransferOrThrow();
                if (usesAliases(transfer)) {
                    final var accountStore = new ReadableStoreFactoryImpl(state).readableStore(ReadableAccountStore.class);
                    final var transferTxnBody = TransactionBody.newBuilder().cryptoTransfer(transfer).build();
                    final int implicitCreationsCount = getImplicitCreationsCount(transferTxnBody, accountStore);
                    if (implicitCreationsCount > 0) {
                        return shouldThrottleImplicitCreations(implicitCreationsCount, now, throttleUsages, useHighVolumeBucket);
                    }
                }
            }
            return !manager.allReqsMetAt(now, throttleUsages);
        } else {
            // We first enforce the limit on the ScheduleCreate TPS
            if (!manager.allReqsMetAt(now, throttleUsages)) {
                return true;
            }
            // And then at ingest, ensure that not too many schedules will expire in a given second
            if (throttleType == FRONTEND_THROTTLE) {
                final long expiry;
                if (op.waitForExpiry()) {
                    expiry = op.expirationTimeOrElse(Timestamp.DEFAULT).seconds();
                } else {
                    final var ledgerConfig = config.getConfigData(LedgerConfig.class);
                    expiry = Optional.ofNullable(txnInfo.transactionID()).orElse(TransactionID.DEFAULT).transactionValidStartOrElse(Timestamp.DEFAULT).seconds() + ledgerConfig.scheduleTxExpiryTimeSecs();
                }
                final var entityIdStore = new ReadableEntityIdStoreImpl(state.getReadableStates(EntityIdService.NAME));
                final var scheduleStore = new ReadableScheduleStoreImpl(state.getReadableStates(ScheduleService.NAME), entityIdStore);
                final var numScheduled = scheduleStore.numTransactionsScheduledAt(expiry);
                return numScheduled >= schedulingConfig.maxTxnPerSec();
            }
            return false;
        }
    }

    private static boolean throttleExempt(@Nullable final AccountID accountID, @NonNull final Configuration configuration) {
        final long maxThrottleExemptNum = configuration.getConfigData(AccountsConfig.class).lastThrottleExempt();
        if (accountID != null) {
            final var accountNum = accountID.accountNumOrElse(0L);
            return 1L <= accountNum && accountNum <= maxThrottleExemptNum;
        }
        return false;
    }

    private void reclaimLastAllowedUse() {
        activeThrottles.forEach(DeterministicThrottle::reclaimLastAllowedUse);
        highVolumeActiveThrottles.forEach(DeterministicThrottle::reclaimLastAllowedUse);
        gasThrottle.reclaimLastAllowedUse();
    }

    private void resetLastAllowedUse() {
        activeThrottles.forEach(DeterministicThrottle::resetLastAllowedUse);
        highVolumeActiveThrottles.forEach(DeterministicThrottle::resetLastAllowedUse);
        gasThrottle.resetLastAllowedUse();
    }

    /**
     * Returns the gas limit for a contract transaction.
     *
     * @param txnBody the transaction body
     * @param function the functionality
     * @return the gas limit for a contract transaction
     */
    private long getGasLimitForContractTx(@NonNull final TransactionBody txnBody, @NonNull final HederaFunctionality function) {
        final long nominalGas = switch(function) {
            case CONTRACT_CREATE ->
                txnBody.contractCreateInstanceOrThrow().gas();
            case CONTRACT_CALL ->
                txnBody.contractCallOrThrow().gas();
            case ETHEREUM_TRANSACTION ->
                Optional.of(txnBody.ethereumTransactionOrThrow().ethereumData().toByteArray()).map(EthTxData::populateEthTxData).map(EthTxData::gasLimit).orElse(0L);
            case HOOK_DISPATCH ->
                txnBody.hookDispatchOrThrow().executionOrElse(HookExecution.DEFAULT).callOrElse(HookCall.DEFAULT).evmHookCallOrElse(EvmHookCall.DEFAULT).gasLimit();
            default ->
                0L;
        };
        // Interpret negative gas as overflow
        return nominalGas < 0 ? Long.MAX_VALUE : nominalGas;
    }

    private boolean isGasExhausted(@NonNull final TransactionInfo txnInfo, @NonNull final Instant now, @Nullable final List<ThrottleUsage> throttleUsages) {
        if (isGasThrottled(txnInfo.functionality())) {
            final long amount = getGasLimitForContractTx(txnInfo.txBody(), txnInfo.functionality());
            final boolean answer = !gasThrottle.allow(now, amount);
            if (!answer && throttleUsages != null) {
                throttleUsages.add(new BucketThrottleUsage(gasThrottle, amount));
            }
            return answer;
        } else {
            gasThrottle.leakUntil(now);
            return false;
        }
    }

    private boolean shouldThrottleMint(@NonNull final ThrottleReqsManager manager, @NonNull final TokenMintTransactionBody op, @NonNull final Instant now, @NonNull final Configuration configuration, List<ThrottleUsage> throttleUsages) {
        final int numNfts = op.metadata().size();
        if (numNfts == 0) {
            return !manager.allReqsMetAt(now, throttleUsages);
        } else {
            final var nftsMintThrottleScaleFactor = configuration.getConfigData(TokensConfig.class).nftsMintThrottleScaleFactor();
            return !manager.allReqsMetAt(now, numNfts, nftsMintThrottleScaleFactor, throttleUsages);
        }
    }

    private boolean shouldThrottleCryptoTransfer(@NonNull final ThrottleReqsManager manager, @NonNull final Instant now, @NonNull final Configuration configuration, final int implicitCreationsCount, final int autoAssociationsCount, List<ThrottleUsage> throttleUsages, final boolean useHighVolumeBucket) {
        final boolean unlimitedAutoAssociations = configuration.getConfigData(EntitiesConfig.class).unlimitedAutoAssociationsEnabled();
        if (implicitCreationsCount > 0) {
            return shouldThrottleBasedOnImplicitCreations(manager, implicitCreationsCount, now, throttleUsages, useHighVolumeBucket);
        } else if (unlimitedAutoAssociations && autoAssociationsCount > 0) {
            return shouldThrottleBasedOnAutoAssociations(manager, autoAssociationsCount, now, throttleUsages, useHighVolumeBucket);
        } else {
            return !manager.allReqsMetAt(now, throttleUsages);
        }
    }

    private boolean shouldThrottleEthTxn(@NonNull final ThrottleReqsManager manager, @NonNull final Instant now, final int implicitCreationsCount, @Nullable final List<ThrottleUsage> throttleUsages, final boolean useHighVolumeBucket) {
        return shouldThrottleBasedOnImplicitCreations(manager, implicitCreationsCount, now, throttleUsages, useHighVolumeBucket);
    }

    public int getImplicitCreationsCount(@NonNull final TransactionBody txnBody, @NonNull final ReadableAccountStore accountStore) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getAutoAssociationsCount(@NonNull final TransactionBody txnBody, @NonNull final ReadableTokenRelationStore relationStore) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean hasNoRelation(@NonNull ReadableTokenRelationStore relationStore, @NonNull AccountID accountID, @NonNull TokenID tokenID) {
        return relationStore.get(accountID, tokenID) == null;
    }

    private int hbarAdjustsImplicitCreationsCount(@NonNull final ReadableAccountStore accountStore, @NonNull final CryptoTransferTransactionBody cryptoTransferBody) {
        if (cryptoTransferBody.transfers() == null) {
            return 0;
        }
        int implicitCreationsCount = 0;
        for (var adjust : cryptoTransferBody.transfers().accountAmounts()) {
            if (referencesAliasNotInUse(adjust.accountIDOrElse(AccountID.DEFAULT), accountStore) && isPlausibleAutoCreate(adjust)) {
                implicitCreationsCount++;
            }
        }
        return implicitCreationsCount;
    }

    private int tokenAdjustsImplicitCreationsCount(@NonNull final ReadableAccountStore accountStore, @NonNull final CryptoTransferTransactionBody cryptoTransferBody) {
        if (cryptoTransferBody.tokenTransfers().isEmpty()) {
            return 0;
        }
        int implicitCreationsCount = 0;
        for (var tokenAdjust : cryptoTransferBody.tokenTransfers()) {
            for (final var adjust : tokenAdjust.transfers()) {
                if (adjust.hasAccountID()) {
                    if (referencesAliasNotInUse(adjust.accountIDOrThrow(), accountStore) && isPlausibleAutoCreate(adjust)) {
                        implicitCreationsCount++;
                    }
                }
            }
            for (final var change : tokenAdjust.nftTransfers()) {
                if (change.hasReceiverAccountID()) {
                    if (referencesAliasNotInUse(change.receiverAccountIDOrThrow(), accountStore) && isPlausibleAutoCreate(change)) {
                        implicitCreationsCount++;
                    }
                }
            }
        }
        return implicitCreationsCount;
    }

    private boolean usesAliases(final CryptoTransferTransactionBody transferBody) {
        for (var adjust : transferBody.transfersOrElse(TransferList.DEFAULT).accountAmounts()) {
            if (isAlias(adjust.accountIDOrElse(AccountID.DEFAULT))) {
                return true;
            }
        }
        for (var tokenAdjusts : transferBody.tokenTransfers()) {
            for (var ownershipChange : tokenAdjusts.nftTransfers()) {
                if (isAlias(ownershipChange.senderAccountIDOrElse(AccountID.DEFAULT)) || isAlias(ownershipChange.receiverAccountIDOrElse(AccountID.DEFAULT))) {
                    return true;
                }
            }
            for (var tokenAdjust : tokenAdjusts.transfers()) {
                if (isAlias(tokenAdjust.accountIDOrElse(AccountID.DEFAULT))) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean referencesAliasNotInUse(@NonNull final AccountID idOrAlias, @NonNull final ReadableAccountStore accountStore) {
        if (isAlias(idOrAlias)) {
            final var alias = idOrAlias.aliasOrElse(Bytes.EMPTY);
            if (isOfEvmAddressSize(alias) && isEntityNumAlias(alias)) {
                return false;
            }
            return accountStore.getAccountIDByAlias(idOrAlias.shardNum(), idOrAlias.realmNum(), alias) == null;
        }
        return false;
    }

    private boolean isPlausibleAutoCreate(@NonNull final AccountAmount adjust) {
        return isPlausibleAutoCreate(adjust.amount(), adjust.accountIDOrElse(AccountID.DEFAULT).aliasOrElse(Bytes.EMPTY));
    }

    private boolean isPlausibleAutoCreate(@NonNull final NftTransfer change) {
        return isPlausibleAutoCreate(change.serialNumber(), change.receiverAccountIDOrElse(AccountID.DEFAULT).aliasOrElse(Bytes.EMPTY));
    }

    private boolean isPlausibleAutoCreate(final long assetChange, @NonNull final Bytes alias) {
        if (assetChange > 0) {
            if (isSerializedProtoKey(alias)) {
                return true;
            } else {
                return isOfEvmAddressSize(alias);
            }
        }
        return false;
    }

    private boolean shouldThrottleBasedOnImplicitCreations(@NonNull final ThrottleReqsManager manager, final int implicitCreationsCount, @NonNull final Instant now, @Nullable final List<ThrottleUsage> throttleUsages, final boolean useHighVolumeBucket) {
        return (implicitCreationsCount == 0) ? !manager.allReqsMetAt(now, throttleUsages) : shouldThrottleImplicitCreations(implicitCreationsCount, now, throttleUsages, useHighVolumeBucket);
    }

    private boolean shouldThrottleBasedExcessBytes(final long bytesUsed, @NonNull final Instant now, @Nullable final List<ThrottleUsage> throttleUsages) {
        // If the bucket doesn't allow the txn enforce the throttle
        final boolean shouldThrottle = bytesThrottle != null && !bytesThrottle.allow(now, bytesUsed);
        // If the bucket allows the txn, record the usage
        if (!shouldThrottle && throttleUsages != null) {
            throttleUsages.add(new BucketThrottleUsage(bytesThrottle, bytesUsed));
        }
        return shouldThrottle;
    }

    private boolean shouldThrottleBasedOnAutoAssociations(@NonNull final ThrottleReqsManager manager, final int autoAssociations, @NonNull final Instant now, @Nullable final List<ThrottleUsage> throttleUsages, final boolean useHighVolumeBucket) {
        return (autoAssociations == 0) ? !manager.allReqsMetAt(now, throttleUsages) : shouldThrottleAutoAssociations(autoAssociations, now, throttleUsages, useHighVolumeBucket);
    }

    /**
     * Returns whether the given number of implicit creations should be throttled.
     *
     * @param n the number of implicit creations
     * @param now the current time
     * @param throttleUsages the list of throttle usages to update
     * @param useHighVolumeBucket whether to use the high-volume bucket
     * @return whether the given number of implicit creations should be throttled
     */
    private boolean shouldThrottleImplicitCreations(final int n, @NonNull final Instant now, @Nullable final List<ThrottleUsage> throttleUsages, final boolean useHighVolumeBucket) {
        final var manager = getReqsManager(CRYPTO_CREATE, useHighVolumeBucket);
        return manager == null || !manager.allReqsMetAt(now, n, ONE_TO_ONE, throttleUsages);
    }

    /**
     * Returns whether the given number of auto associations should be throttled.
     *
     * @param n the number of auto associations
     * @param now the current time
     * @param throttleUsages the list of throttle usages to update
     * @param useHighVolumeBucket whether to use the high-volume bucket
     * @return whether the given number of auto associations should be throttled
     */
    private boolean shouldThrottleAutoAssociations(final int n, @NonNull final Instant now, @Nullable final List<ThrottleUsage> throttleUsages, final boolean useHighVolumeBucket) {
        final var manager = getReqsManager(TOKEN_ASSOCIATE_TO_ACCOUNT, useHighVolumeBucket);
        return manager == null || !manager.allReqsMetAt(now, n, ONE_TO_ONE, throttleUsages);
    }

    /**
     * Returns the throttle requirements manager for the given functionality and high-volume flag.
     *
     * @param function the functionality to get the manager for
     * @param useHighVolumeBucket whether to use the high-volume bucket
     * @return the throttle requirements manager, or null if none exists
     */
    private ThrottleReqsManager getReqsManager(final HederaFunctionality function, final boolean useHighVolumeBucket) {
        return useHighVolumeBucket ? hasHighVolumeThrottleFor(function) ? highVolumeFunctionReqs.get(function) : functionReqs.get(function) : functionReqs.get(function);
    }

    public int getHighVolumeThrottleInstantaneousUtilizationBps(@NonNull final HederaFunctionality function, @NonNull final Instant consensusTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void rebuildFor(@NonNull final ThrottleDefinitions defs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void applyGasConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private long maxGasPerSecOf(@NonNull final ContractsConfig contractsConfig) {
        return throttleType.equals(ThrottleType.BACKEND_THROTTLE) ? contractsConfig.maxGasPerSecBackend() : contractsConfig.maxGasPerSec();
    }

    public void applyBytesConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void applyDurationConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    private ThrottleGroup<HederaFunctionality> hapiGroupFromPbj(@NonNull final com.hedera.hapi.node.transaction.ThrottleGroup pbjThrottleGroup) {
        return new ThrottleGroup<>(pbjThrottleGroup.milliOpsPerSec(), pbjThrottleGroup.operations());
    }

    private void logResolvedDefinitions(final int capacitySplit) {
        if (verbose != Verbose.YES) {
            return;
        }
        var sb = new StringBuilder("Resolved ").append(throttleType.name()).append(" ").append("(after splitting capacity ").append(capacitySplit).append(" ways) - \n");
        functionReqs.entrySet().stream().sorted(Comparator.comparing(entry -> entry.getKey().toString())).forEach(entry -> {
            var function = entry.getKey();
            var manager = entry.getValue();
            sb.append("  ").append(function).append(": ").append(manager.asReadableRequirements()).append("\n");
        });
        // Log high-volume throttle definitions if any exist
        if (!highVolumeFunctionReqs.isEmpty()) {
            sb.append("\nHigh-Volume Throttles:\n");
            highVolumeFunctionReqs.entrySet().stream().sorted(Comparator.comparing(entry -> entry.getKey().toString())).forEach(entry -> {
                var function = entry.getKey();
                var manager = entry.getValue();
                sb.append("  ").append(function).append(" (high-volume): ").append(manager.asReadableRequirements()).append("\n");
            });
        }
        log.info("{}", () -> sb.toString().trim());
    }

    @NonNull
    public LeakyBucketDeterministicThrottle gasLimitThrottle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public LeakyBucketDeterministicThrottle bytesLimitThrottle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public OpsDurationDeterministicThrottle opsDurationThrottle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    public List<DeterministicThrottle> activeThrottles() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    public List<DeterministicThrottle> highVolumeActiveThrottles() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    public boolean hasHighVolumeThrottleFor(@NonNull final HederaFunctionality function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public enum ThrottleType {

        FRONTEND_THROTTLE, BACKEND_THROTTLE, NOOP_THROTTLE
    }
}
