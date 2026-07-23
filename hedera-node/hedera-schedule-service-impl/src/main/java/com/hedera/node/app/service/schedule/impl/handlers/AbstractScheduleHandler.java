// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.schedule.impl.handlers;

import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_SCHEDULE_ID;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_TRANSACTION;
import static com.hedera.hapi.node.base.ResponseCodeEnum.OK;
import static com.hedera.hapi.node.base.ResponseCodeEnum.SCHEDULE_ALREADY_DELETED;
import static com.hedera.hapi.node.base.ResponseCodeEnum.SCHEDULE_ALREADY_EXECUTED;
import static com.hedera.hapi.node.base.ResponseCodeEnum.SCHEDULE_PENDING_EXPIRATION;
import static com.hedera.hapi.node.base.ResponseCodeEnum.SUCCESS;
import static com.hedera.hapi.node.base.ResponseCodeEnum.UNRESOLVABLE_REQUIRED_SIGNERS;
import static com.hedera.hapi.util.HapiUtils.asTimestamp;
import static com.hedera.node.app.service.schedule.impl.handlers.HandlerUtility.childAsOrdinary;
import static com.hedera.node.app.spi.workflows.DispatchOptions.subDispatch;
import static java.util.Collections.emptySet;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.ContractID;
import com.hedera.hapi.node.base.ContractID.ContractOneOfType;
import com.hedera.hapi.node.base.Key;
import com.hedera.hapi.node.base.Key.KeyOneOfType;
import com.hedera.hapi.node.base.ResponseCodeEnum;
import com.hedera.hapi.node.base.ScheduleID;
import com.hedera.hapi.node.state.schedule.Schedule;
import com.hedera.hapi.node.transaction.TransactionBody;
import com.hedera.node.app.hapi.utils.keys.KeyComparator;
import com.hedera.node.app.service.schedule.ReadableScheduleStore;
import com.hedera.node.app.service.schedule.ScheduleStreamBuilder;
import com.hedera.node.app.service.token.ReadableAccountStore;
import com.hedera.node.app.spi.fees.FeeCharging;
import com.hedera.node.app.spi.signatures.VerificationAssistant;
import com.hedera.node.app.spi.workflows.DispatchOptions;
import com.hedera.node.app.spi.workflows.DispatchOptions.PropagateFeeChargingStrategy;
import com.hedera.node.app.spi.workflows.DispatchOptions.StakingRewards;
import com.hedera.node.app.spi.workflows.HandleContext;
import com.hedera.node.app.spi.workflows.HandleException;
import com.hedera.node.app.spi.workflows.PreCheckException;
import com.hedera.node.app.spi.workflows.TransactionKeys;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.function.Predicate;

/**
 * Provides some implementation support needed for both the {@link ScheduleCreateHandler} and {@link
 * ScheduleSignHandler}.
 */
public abstract class AbstractScheduleHandler {

    static final Comparator<Key> KEY_COMPARATOR = new KeyComparator();

    private final FeeCharging customFeeCharging;

    protected AbstractScheduleHandler(@NonNull final FeeCharging customFeeCharging) {
        this.customFeeCharging = requireNonNull(customFeeCharging);
    }

    @FunctionalInterface
    protected interface TransactionKeysFn {

        TransactionKeys apply(@NonNull TransactionBody body, @NonNull AccountID payerId) throws PreCheckException;
    }

    @NonNull
    protected TransactionKeys getTransactionKeysOrThrow(@NonNull final Schedule schedule, @NonNull final TransactionKeysFn fn) throws HandleException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    protected TransactionKeys getRequiredKeys(@NonNull final Schedule schedule, @NonNull final TransactionKeysFn fn) throws PreCheckException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    protected List<Key> allRequiredKeys(@NonNull final TransactionKeys keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    protected static List<Key> newSignatories(@NonNull final SortedSet<Key> authorizingKeys, @NonNull final List<Key> signatories, @NonNull final List<Key> requiredKeys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    protected Schedule getValidated(@NonNull final ScheduleID scheduleId, @NonNull final ReadableScheduleStore scheduleStore, final boolean isLongTermEnabled) throws PreCheckException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    protected ResponseCodeEnum validate(@Nullable final Schedule schedule, @Nullable final Instant consensusNow, final boolean isLongTermEnabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean isMaybeExecutable(@NonNull final ResponseCodeEnum validationResult) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean tryToExecuteSchedule(@NonNull final HandleContext context, @NonNull final Schedule schedule, @NonNull final List<Key> requiredKeys, @NonNull final ResponseCodeEnum validationResult, final boolean isLongTermEnabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Predicate<Key> simpleKeyVerifierFrom(@NonNull final ReadableAccountStore accountStore, @NonNull final List<Key> signatories) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    protected static Schedule markedExecuted(@NonNull final Schedule schedule, @NonNull final Instant consensusNow) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Evaluates whether a schedule with given remaining signatories, validation result, and can be executed
     * in the context of long-term scheduling on or off.
     *
     * @param schedule the schedule to execute
     * @param remainingKeys the remaining keys that must sign
     * @param isExpired whether the schedule is expired
     * @param isLongTermEnabled the long term scheduling flag
     * @return boolean indicating if the schedule can be executed
     */
    private boolean canExecute(@NonNull final Schedule schedule, @NonNull final Set<Key> remainingKeys, final boolean isExpired, final boolean isLongTermEnabled) {
        // We can only execute if there are no remaining keys required to sign
        if (!remainingKeys.isEmpty()) {
            return false;
        }
        // If long-term transactions are disabled, everything executes immediately
        if (!isLongTermEnabled) {
            return true;
        }
        // Otherwise we can only execute in two cases,
        //   (1) The schedule is allowed to execute immediately, and is not expired.
        //   (2) The schedule is waiting for its expiry to execute, and is expired.
        return schedule.waitForExpiry() == isExpired;
    }

    /**
     * Accumulates the valid signatories from a key structure into a set of signatories.
     *
     * @param signatories the set of signatories to accumulate into
     * @param signingCryptoKeys the signing crypto keys
     * @param key the key structure to accumulate signatories from
     */
    private static void accumulateNewSignatories(@NonNull final Set<Key> signatories, @NonNull final Set<Key> signingCryptoKeys, @NonNull final Key key) {
        switch(key.key().kind()) {
            case ED25519, ECDSA_SECP256K1 ->
                {
                    if (signingCryptoKeys.contains(key)) {
                        signatories.add(key);
                    }
                }
            case KEY_LIST ->
                key.keyListOrThrow().keys().forEach(k -> accumulateNewSignatories(signatories, signingCryptoKeys, k));
            case THRESHOLD_KEY ->
                key.thresholdKeyOrThrow().keysOrThrow().keys().forEach(k -> accumulateNewSignatories(signatories, signingCryptoKeys, k));
        }
    }

    /**
     * Returns true if the given key is a contract id key with a contract number. This includes keys that provide both
     * direct authorization and the weaker "delegatable" authorization.
     * @param key the authorizing key to test
     * @return true if the key is a contract id key with a contract number
     */
    private static boolean isNumericContractIdKey(@NonNull final Key key) {
        return (key.hasContractID() && key.contractIDOrThrow().hasContractNum()) || (key.hasDelegatableContractId() && key.delegatableContractIdOrThrow().hasContractNum());
    }

    /**
     * Returns true if the given contract id is authorized by either of the given sets of authorized contract ids.
     * If the contract has {@link ContractOneOfType#EVM_ADDRESS}, uses the given account store to attempt to resolve
     * the alias and test the implied contract id.
     * @param contractId the contract id to test
     * @param accountStore the account store to use to resolve aliases
     * @param firstAuthorized the first set of authorized contract ids
     * @param secondAuthorized the second set of authorized contract ids
     * @return true if the contract id is authorized
     */
    private static boolean isAuthorized(@NonNull final ContractID contractId, @NonNull final ReadableAccountStore accountStore, @NonNull final Set<ContractID> firstAuthorized, @NonNull final Set<ContractID> secondAuthorized) {
        var effectiveId = ContractID.DEFAULT;
        if (contractId.hasContractNum()) {
            effectiveId = contractId;
        } else if (contractId.hasEvmAddress()) {
            final var accountId = accountStore.getAccountIDByAlias(contractId.shardNum(), contractId.realmNum(), contractId.evmAddressOrThrow());
            if (accountId != null) {
                effectiveId = ContractID.newBuilder().shardNum(accountId.shardNum()).realmNum(accountId.realmNum()).contractNum(accountId.accountNumOrThrow()).build();
            }
        }
        return firstAuthorized.contains(effectiveId) || secondAuthorized.contains(effectiveId);
    }
}
