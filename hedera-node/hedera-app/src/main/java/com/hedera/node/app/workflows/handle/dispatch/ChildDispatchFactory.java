// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.workflows.handle.dispatch;

import static com.hedera.hapi.node.base.HederaFunctionality.CONTRACT_CALL;
import static com.hedera.hapi.node.base.HederaFunctionality.CONTRACT_CREATE;
import static com.hedera.hapi.node.base.HederaFunctionality.ETHEREUM_TRANSACTION;
import static com.hedera.hapi.node.base.ResponseCodeEnum.OK;
import static com.hedera.hapi.util.HapiUtils.functionOf;
import static com.hedera.node.app.service.schedule.impl.handlers.HandlerUtility.functionalityForType;
import static com.hedera.node.app.spi.key.KeyVerifier.NO_AUTHORIZING_KEYS;
import static com.hedera.node.app.spi.workflows.ComputeDispatchFeesAsTopLevel.YES;
import static com.hedera.node.app.spi.workflows.DispatchOptions.UsePresetTxnId.NO;
import static com.hedera.node.app.spi.workflows.HandleContext.TransactionCategory.BATCH_INNER;
import static com.hedera.node.app.workflows.prehandle.PreHandleResult.Status.PRE_HANDLE_FAILURE;
import static com.hedera.node.app.workflows.prehandle.PreHandleResult.Status.SO_FAR_SO_GOOD;
import static java.util.Collections.emptyMap;
import static java.util.Collections.unmodifiableSortedSet;
import static java.util.Objects.requireNonNull;
import static org.hiero.hapi.fees.HighVolumePricingCalculator.HIGH_VOLUME_PRICING_FUNCTIONS;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.HederaFunctionality;
import com.hedera.hapi.node.base.Key;
import com.hedera.hapi.node.base.SignatureMap;
import com.hedera.hapi.node.base.TransactionID;
import com.hedera.hapi.node.scheduled.SchedulableTransactionBody;
import com.hedera.hapi.node.transaction.SignedTransaction;
import com.hedera.hapi.node.transaction.TransactionBody;
import com.hedera.hapi.util.UnknownHederaFunctionality;
import com.hedera.node.app.fees.AppFeeCharging;
import com.hedera.node.app.fees.ExchangeRateManager;
import com.hedera.node.app.fees.FeeAccumulator;
import com.hedera.node.app.fees.FeeManager;
import com.hedera.node.app.fees.ResourcePriceCalculatorImpl;
import com.hedera.node.app.hapi.utils.keys.KeyComparator;
import com.hedera.node.app.service.entityid.EntityIdService;
import com.hedera.node.app.service.entityid.impl.EntityNumGeneratorImpl;
import com.hedera.node.app.service.entityid.impl.WritableEntityIdStoreImpl;
import com.hedera.node.app.service.token.api.FeeStreamBuilder;
import com.hedera.node.app.service.token.api.TokenServiceApi;
import com.hedera.node.app.services.ServiceScopeLookup;
import com.hedera.node.app.signature.AppKeyVerifier;
import com.hedera.node.app.signature.DefaultKeyVerifier;
import com.hedera.node.app.signature.impl.SignatureVerificationImpl;
import com.hedera.node.app.spi.api.ServiceApiProvider;
import com.hedera.node.app.spi.authorization.Authorizer;
import com.hedera.node.app.spi.fees.FeeCharging;
import com.hedera.node.app.spi.fees.NodeFeeAccumulator;
import com.hedera.node.app.spi.info.NetworkInfo;
import com.hedera.node.app.spi.info.NodeInfo;
import com.hedera.node.app.spi.records.BlockRecordInfo;
import com.hedera.node.app.spi.signatures.SignatureVerification;
import com.hedera.node.app.spi.signatures.VerificationAssistant;
import com.hedera.node.app.spi.store.ReadableStoreFactory;
import com.hedera.node.app.spi.throttle.ThrottleAdviser;
import com.hedera.node.app.spi.workflows.DispatchOptions;
import com.hedera.node.app.spi.workflows.HandleContext;
import com.hedera.node.app.spi.workflows.HandleContext.ConsensusThrottling;
import com.hedera.node.app.spi.workflows.HandleContext.DispatchMetadata;
import com.hedera.node.app.spi.workflows.HandleException;
import com.hedera.node.app.spi.workflows.PreCheckException;
import com.hedera.node.app.spi.workflows.record.StreamBuilder;
import com.hedera.node.app.store.ReadableStoreFactoryImpl;
import com.hedera.node.app.store.ServiceApiFactory;
import com.hedera.node.app.store.StoreFactoryImpl;
import com.hedera.node.app.store.WritableStoreFactory;
import com.hedera.node.app.workflows.TransactionChecker;
import com.hedera.node.app.workflows.TransactionInfo;
import com.hedera.node.app.workflows.dispatcher.TransactionDispatcher;
import com.hedera.node.app.workflows.handle.Dispatch;
import com.hedera.node.app.workflows.handle.DispatchHandleContext;
import com.hedera.node.app.workflows.handle.DispatchProcessor;
import com.hedera.node.app.workflows.handle.RecordDispatch;
import com.hedera.node.app.workflows.handle.record.TokenContextImpl;
import com.hedera.node.app.workflows.handle.stack.SavepointStackImpl;
import com.hedera.node.app.workflows.prehandle.PreHandleContextImpl;
import com.hedera.node.app.workflows.prehandle.PreHandleResult;
import com.hedera.node.app.workflows.purechecks.PureChecksContextImpl;
import com.hedera.node.config.data.BlockStreamConfig;
import com.hedera.node.config.data.HederaConfig;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.swirlds.config.api.Configuration;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.time.Instant;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.function.Predicate;
import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * A factory for constructing child dispatches.This also gets the pre-handle result for the child transaction,
 * and signature verifications for the child transaction.
 */
@Singleton
public class ChildDispatchFactory {

    private static final KeyComparator KEY_COMPARATOR = new KeyComparator();

    public static final NoOpKeyVerifier NO_OP_KEY_VERIFIER = new NoOpKeyVerifier();

    private static final Set<HederaFunctionality> RECURSIVE_FUNCTIONS = EnumSet.of(CONTRACT_CALL, CONTRACT_CREATE, ETHEREUM_TRANSACTION);

    private final TransactionDispatcher dispatcher;

    private final Authorizer authorizer;

    private final NetworkInfo networkInfo;

    private final FeeManager feeManager;

    private final AppFeeCharging appFeeCharging;

    private final DispatchProcessor dispatchProcessor;

    private final ServiceScopeLookup serviceScopeLookup;

    private final ExchangeRateManager exchangeRateManager;

    private final TransactionChecker transactionChecker;

    private final Map<Class<?>, ServiceApiProvider<?>> apiProviders;

    private final NodeFeeAccumulator nodeFeeAccumulator;

    @Inject
    public ChildDispatchFactory(@NonNull final TransactionDispatcher dispatcher, @NonNull final Authorizer authorizer, @NonNull final NetworkInfo networkInfo, @NonNull final FeeManager feeManager, @NonNull final AppFeeCharging appFeeCharging, @NonNull final DispatchProcessor dispatchProcessor, @NonNull final ServiceScopeLookup serviceScopeLookup, @NonNull final ExchangeRateManager exchangeRateManager, @NonNull final TransactionChecker transactionChecker, @NonNull final Map<Class<?>, ServiceApiProvider<?>> apiProviders, @NonNull final NodeFeeAccumulator nodeFeeAccumulator) {
        this.dispatcher = requireNonNull(dispatcher);
        this.authorizer = requireNonNull(authorizer);
        this.networkInfo = requireNonNull(networkInfo);
        this.feeManager = requireNonNull(feeManager);
        this.appFeeCharging = requireNonNull(appFeeCharging);
        this.dispatchProcessor = requireNonNull(dispatchProcessor);
        this.serviceScopeLookup = requireNonNull(serviceScopeLookup);
        this.exchangeRateManager = requireNonNull(exchangeRateManager);
        this.transactionChecker = requireNonNull(transactionChecker);
        this.apiProviders = requireNonNull(apiProviders);
        this.nodeFeeAccumulator = requireNonNull(nodeFeeAccumulator);
    }

    public Dispatch createChildDispatch(@NonNull final Configuration config, @NonNull final SavepointStackImpl stack, @NonNull final ReadableStoreFactory readableStoreFactory, @NonNull final NodeInfo creatorInfo, @NonNull final HederaFunctionality topLevelFunction, @NonNull final ThrottleAdviser throttleAdviser, @NonNull final Instant consensusNow, @NonNull final BlockRecordInfo blockRecordInfo, @NonNull final DispatchOptions<?> options, @Nullable final PreHandleResult overridePreHandleResult) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private RecordDispatch newChildDispatch(// @ChildDispatchScope
    @NonNull final StreamBuilder builder, @NonNull final TransactionInfo txnInfo, @NonNull final AccountID payerId, @NonNull final HandleContext.TransactionCategory category, @NonNull final SavepointStackImpl childStack, @NonNull final PreHandleResult preHandleResult, @NonNull final AppKeyVerifier keyVerifier, @NonNull final Instant consensusNow, @NonNull final DispatchMetadata dispatchMetadata, @NonNull final ConsensusThrottling consensusThrottling, @Nullable final FeeCharging customFeeCharging, // @UserTxnScope
    @NonNull final NodeInfo creatorInfo, @NonNull final Configuration config, @NonNull final HederaFunctionality topLevelFunction, @NonNull final ThrottleAdviser throttleAdviser, // @Singleton
    @NonNull final Authorizer authorizer, @NonNull final NetworkInfo networkInfo, @NonNull final FeeManager feeManager, @NonNull final DispatchProcessor dispatchProcessor, @NonNull final BlockRecordInfo blockRecordInfo, @NonNull final ServiceScopeLookup serviceScopeLookup, @NonNull final ExchangeRateManager exchangeRateManager, @NonNull final TransactionDispatcher dispatcher) {
        final var readableStoreFactory = new ReadableStoreFactoryImpl(childStack);
        final var writableEntityIdStore = new WritableEntityIdStoreImpl(childStack.getWritableStates(EntityIdService.NAME));
        final var entityNumGenerator = new EntityNumGeneratorImpl(writableEntityIdStore);
        final var writableStoreFactory = new WritableStoreFactory(childStack, serviceScopeLookup.getServiceName(txnInfo.txBody()), writableEntityIdStore);
        final var serviceApiFactory = new ServiceApiFactory(childStack, config, apiProviders, nodeFeeAccumulator);
        final var priceCalculator = new ResourcePriceCalculatorImpl(consensusNow, txnInfo, feeManager, readableStoreFactory);
        final var storeFactory = new StoreFactoryImpl(readableStoreFactory, writableStoreFactory, serviceApiFactory);
        final var childFeeAccumulator = new FeeAccumulator(serviceApiFactory.getApi(TokenServiceApi.class), (FeeStreamBuilder) builder, childStack);
        final var feeCharging = customFeeCharging != null ? customFeeCharging : appFeeCharging;
        final var dispatchHandleContext = new DispatchHandleContext(consensusNow, creatorInfo, txnInfo, config, authorizer, blockRecordInfo, priceCalculator, feeManager, feeCharging, storeFactory, payerId, keyVerifier, topLevelFunction, Key.DEFAULT, exchangeRateManager, childStack, entityNumGenerator, dispatcher, networkInfo, this, dispatchProcessor, throttleAdviser, childFeeAccumulator, dispatchMetadata, transactionChecker, null, null, category);
        // Charge as top-level transactions if the category is BATCH_INNER.
        final var childFees = category == BATCH_INNER ? dispatchHandleContext.dispatchComputeFees(txnInfo.txBody(), payerId, YES) : dispatchHandleContext.dispatchComputeFees(txnInfo.txBody(), payerId);
        // Child transactions can inherit highVolume from a parent synthetic dispatch.
        final var isHighVolume = txnInfo.txBody().highVolume();
        if (isHighVolume && HIGH_VOLUME_PRICING_FUNCTIONS.contains(txnInfo.functionality())) {
            // High-volume pricing and congestion multipliers are mutually exclusive; only record the
            // one that was actually applied to the fee so the block stream is not misleading.
            builder.highVolumePricingMultiplier(childFees.highVolumeMultiplier());
        } else {
            final var congestionMultiplier = feeManager.congestionMultiplierFor(txnInfo.txBody(), txnInfo.functionality(), storeFactory.asReadOnly());
            if (congestionMultiplier > 1) {
                builder.congestionMultiplier(congestionMultiplier);
            }
        }
        final var childTokenContext = new TokenContextImpl(config, childStack, consensusNow, writableEntityIdStore);
        return new RecordDispatch(builder, config, childFees, txnInfo, payerId, readableStoreFactory, childFeeAccumulator, keyVerifier, creatorInfo, consensusNow, preHandleResult.getRequiredKeys(), preHandleResult.getHollowAccounts(), dispatchHandleContext, childStack, category, childTokenContext, preHandleResult, consensusThrottling, customFeeCharging);
    }

    /**
     * Dispatches the pre-handle checks for the child transaction. This runs pureChecks and then dispatches pre-handle
     * for child transaction.
     *
     * @param txBody the transaction body
     * @param syntheticPayerId the synthetic payer id
     * @param config the configuration
     * @param readableStoreFactory the readable store factory
     * @param creatorInfo the creator info
     * @return the pre-handle result
     */
    private PreHandleResult preHandleChild(@NonNull final TransactionBody txBody, @NonNull final AccountID syntheticPayerId, @NonNull final Configuration config, @NonNull final ReadableStoreFactory readableStoreFactory, @NonNull final NodeInfo creatorInfo) {
        try {
            final var pureChecksContext = new PureChecksContextImpl(txBody, dispatcher);
            dispatcher.dispatchPureChecks(pureChecksContext);
            final var preHandleContext = new PreHandleContextImpl(readableStoreFactory, txBody, syntheticPayerId, config, dispatcher, transactionChecker, creatorInfo);
            dispatcher.dispatchPreHandle(preHandleContext);
            return new PreHandleResult(null, null, SO_FAR_SO_GOOD, OK, null, preHandleContext.requiredNonPayerKeys(), null, preHandleContext.requiredHollowAccounts(), null, null, 0);
        } catch (final PreCheckException e) {
            return new PreHandleResult(null, null, PRE_HANDLE_FAILURE, e.responseCode(), null, Collections.emptySet(), null, Collections.emptySet(), null, null, 0);
        }
    }

    /**
     * A {@link AppKeyVerifier} that always returns {@link SignatureVerificationImpl} with a
     * passed verification.
     */
    public static class NoOpKeyVerifier implements AppKeyVerifier {

        private static final SignatureVerification PASSED_VERIFICATION = new SignatureVerificationImpl(Key.DEFAULT, Bytes.EMPTY, true);

        @NonNull
        @Override
        public SignatureVerification verificationFor(@NonNull final Key key) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        @Override
        public SignatureVerification verificationFor(@NonNull final Key key, @NonNull final VerificationAssistant callback) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        @Override
        public SignatureVerification verificationFor(@NonNull final Bytes evmAlias) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int numSignaturesVerified() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static AppKeyVerifier getKeyVerifier(@Nullable final Predicate<Key> callback, @NonNull final Configuration config, @NonNull final Set<Key> authorizingKeys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TransactionInfo getTxnInfoFrom(@NonNull final AccountID payerId, @NonNull final TransactionBody txBody) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static HederaFunctionality functionOfTxn(final TransactionBody txBody) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Initializes the user stream item builder with the transaction information.
     *
     * @param builder the stream item builder
     * @param txnInfo the transaction info
     */
    private StreamBuilder initializedForChild(@NonNull final StreamBuilder builder, @NonNull final TransactionInfo txnInfo) {
        builder.signedTx(txnInfo.signedTx()).functionality(txnInfo.functionality()).memo(txnInfo.txBody().memo());
        final var transactionID = txnInfo.txBody().transactionID();
        if (transactionID != null) {
            builder.transactionID(transactionID);
        }
        return builder;
    }

    /**
     * Returns the given set of keys as a sorted set.
     *
     * @param keys the keys
     * @return the sorted set
     */
    private static SortedSet<Key> asSortedSet(@NonNull final Set<Key> keys) {
        return keys.isEmpty() ? NO_AUTHORIZING_KEYS : unmodifiableSortedSet(new TreeSet<>(KEY_COMPARATOR) {

            {
                addAll(keys);
            }
        });
    }
}
