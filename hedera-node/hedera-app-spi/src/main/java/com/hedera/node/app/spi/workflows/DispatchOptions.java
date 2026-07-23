// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.spi.workflows;

import static com.hedera.node.app.spi.fees.NoopFeeCharging.UNIVERSAL_NOOP_FEE_CHARGING;
import static com.hedera.node.app.spi.workflows.HandleContext.DispatchMetadata.EMPTY_METADATA;
import static com.hedera.node.app.spi.workflows.HandleContext.DispatchMetadata.Type.CUSTOM_FEE_CHARGING;
import static com.hedera.node.app.spi.workflows.record.StreamBuilder.SignedTxCustomizer.NOOP_SIGNED_TX_CUSTOMIZER;
import static com.hedera.node.app.spi.workflows.record.StreamBuilder.SignedTxCustomizer.SUPPRESSING_SIGNED_TX_CUSTOMIZER;
import static java.util.Collections.emptySet;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.HederaFunctionality;
import com.hedera.hapi.node.base.Key;
import com.hedera.hapi.node.transaction.TransactionBody;
import com.hedera.node.app.spi.fees.FeeCharging;
import com.hedera.node.app.spi.workflows.HandleContext.ConsensusThrottling;
import com.hedera.node.app.spi.workflows.HandleContext.DispatchMetadata;
import com.hedera.node.app.spi.workflows.HandleContext.TransactionCategory;
import com.hedera.node.app.spi.workflows.record.StreamBuilder;
import com.hedera.node.app.spi.workflows.record.StreamBuilder.ReversingBehavior;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.Set;
import java.util.function.Predicate;

/**
 * The options a {@link HandleContext} client can customize its dispatch with.
 */
public record DispatchOptions<T extends StreamBuilder>(@NonNull Commit commit, @NonNull AccountID payerId, @NonNull TransactionBody body, @NonNull UsePresetTxnId usePresetTxnId, @NonNull Predicate<Key> keyVerifier, @NonNull Set<Key> authorizingKeys, @NonNull TransactionCategory category, @NonNull ConsensusThrottling throttling, @NonNull Class<T> streamBuilderType, @NonNull ReversingBehavior reversingBehavior, @NonNull StreamBuilder.SignedTxCustomizer signedTxCustomizer, @NonNull DispatchMetadata dispatchMetadata, @Nullable FeeCharging customFeeCharging) {

    /**
     * The set of keys that are authorized to sign the transaction. This should be used only for the dispatches
     * that don't have any signatures to verify.
     */
    private static final Predicate<Key> PREAUTHORIZED_KEYS = k -> true;

    /**
     * The set of keys that are authorized to sign the transaction. If none of the keys sign
     * for atomic batch inner transaction dispatches, the transaction will fail.
     */
    private static final Predicate<Key> NO_AUTHORIZED_KEYS = k -> false;

    /**
     * The choice of when to commit the dispatched transaction's effects on state.
     */
    public enum Commit {

        /**
         * Wait to commit the dispatched transaction's effects with its parent; hence, only commit these effects
         * if the parent dispatch does not roll back.
         */
        WITH_PARENT
    }

    /**
     * Whether a dispatch can trigger staking rewards to involved accounts.
     */
    public enum StakingRewards {

        /**
         * The dispatch can trigger staking rewards.
         */
        ON,
        /**
         * The dispatch cannot trigger staking rewards.
         */
        OFF
    }

    /**
     * Whether the dispatch's {@link TransactionBody} should use a preset transaction ID
     * instead of receiving one at the end of the dispatch.
     */
    public enum UsePresetTxnId {

        /**
         * The dispatch's {@link TransactionBody} should include the expected transaction ID.
         */
        YES,
        /**
         * The dispatch's {@link TransactionBody} should not include the expected transaction ID.
         */
        NO
    }

    /**
     * Whether a dispatch's custom fee charging strategy should propagate from the receiving handler.
     */
    public enum PropagateFeeChargingStrategy {

        /**
         * The receiving handler should propagate the custom fee charging strategy.
         */
        YES,
        /**
         * The receiving handler should not propagate the custom fee charging strategy.
         */
        NO
    }

    public DispatchOptions {
        requireNonNull(commit);
        requireNonNull(payerId);
        requireNonNull(body);
        requireNonNull(usePresetTxnId);
        requireNonNull(keyVerifier);
        requireNonNull(category);
        requireNonNull(throttling);
        requireNonNull(authorizingKeys);
        requireNonNull(streamBuilderType);
        requireNonNull(reversingBehavior);
        requireNonNull(signedTxCustomizer);
        requireNonNull(dispatchMetadata);
    }

    @Nullable
    public Predicate<Key> effectiveKeyVerifier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T extends StreamBuilder> DispatchOptions<T> setupDispatch(@NonNull final AccountID payerId, @NonNull final TransactionBody body, @NonNull final Class<T> streamBuilderType, @Nullable final FeeCharging customFeeCharging, @NonNull final ConsensusThrottling consensusThrottling) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T extends StreamBuilder> DispatchOptions<T> subDispatch(@NonNull final AccountID payerId, @NonNull final TransactionBody body, @NonNull final Predicate<Key> keyVerifier, @NonNull final Set<Key> authorizingKeys, @NonNull final Class<T> streamBuilderType, @NonNull final StakingRewards stakingRewards, @NonNull final UsePresetTxnId usePresetTxnId, @NonNull final FeeCharging customFeeCharging, @NonNull final PropagateFeeChargingStrategy propagateFeeChargingStrategy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T extends StreamBuilder> DispatchOptions<T> stepDispatch(@NonNull final AccountID payerId, @NonNull final TransactionBody body, @NonNull final Class<T> streamBuilderType, @NonNull final StreamBuilder.SignedTxCustomizer signedTxCustomizer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T extends StreamBuilder> DispatchOptions<T> stepDispatch(@NonNull final AccountID payerId, @NonNull final TransactionBody body, @NonNull final Class<T> streamBuilderType, @NonNull final StreamBuilder.SignedTxCustomizer signedTxCustomizer, @NonNull final ReversingBehavior reversingBehavior, @NonNull final DispatchMetadata metadata) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T extends StreamBuilder> DispatchOptions<T> stepDispatch(@NonNull final AccountID payerId, @NonNull final TransactionBody body, @NonNull final Class<T> streamBuilderType, @NonNull final StreamBuilder.SignedTxCustomizer signedTxCustomizer, @NonNull final DispatchMetadata metaData) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T extends StreamBuilder> DispatchOptions<T> atomicBatchDispatch(@NonNull final AccountID payerId, @NonNull final TransactionBody body, @NonNull final Class<T> streamBuilderType, @NonNull final FeeCharging customFeeCharging, @NonNull final DispatchMetadata dispatchMetadata) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T extends StreamBuilder> DispatchOptions<T> hookDispatch(@NonNull final AccountID payerId, @NonNull final TransactionBody body, @NonNull final Class<T> streamBuilderType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T extends StreamBuilder> DispatchOptions<T> hookDispatchForExecution(@NonNull final AccountID payerId, @NonNull final TransactionBody body, @NonNull final Class<T> streamBuilderType, @NonNull final StreamBuilder.SignedTxCustomizer signedTxCustomizer, @NonNull final DispatchMetadata metadata) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
