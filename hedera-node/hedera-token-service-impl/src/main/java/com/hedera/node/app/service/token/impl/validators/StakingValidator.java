// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.token.impl.validators;

import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_STAKING_ID;
import static com.hedera.node.app.spi.workflows.HandleException.validateTrue;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.node.app.service.token.ReadableAccountStore;
import com.hedera.node.app.spi.info.NetworkInfo;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * Validations needed for staking related fields in token operations.
 */
@Singleton
public class StakingValidator {

    /**
     * Default constructor for injection.
     */
    @Inject
    public StakingValidator() {
        // Dagger2
    }

    public static void validateStakedIdForCreation(final boolean hasDeclineRewardChange, @NonNull final String stakedIdKind, @Nullable final AccountID stakedAccountIdInOp, @Nullable final Long stakedNodeIdInOp, @NonNull final ReadableAccountStore accountStore, @NonNull final NetworkInfo networkInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void validateStakedIdForUpdate(final boolean hasDeclineRewardChange, @NonNull final String stakedIdKind, @Nullable final AccountID stakedAccountIdInOp, @Nullable final Long stakedNodeIdInOp, @NonNull final ReadableAccountStore accountStore, @NonNull final NetworkInfo networkInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Validates staked id if present.
     *
     * @param stakedIdKind           staked id kind (account or node)
     * @param stakedAccountIdInOp    staked account id
     * @param stakedNodeIdInOp       staked node id
     * @param accountStore           readable account store
     */
    private static void validateStakedId(@NonNull final String stakedIdKind, @Nullable final AccountID stakedAccountIdInOp, @Nullable final Long stakedNodeIdInOp, @NonNull final ReadableAccountStore accountStore, @NonNull final NetworkInfo networkInfo) {
        // If the stakedId is not sentinel values, then validate the accountId is present in account store
        // or nodeId is valid
        if (stakedIdKind.equals("STAKED_ACCOUNT_ID")) {
            validateTrue(accountStore.getAccountById(requireNonNull(stakedAccountIdInOp)) != null, INVALID_STAKING_ID);
        } else if (stakedIdKind.equals("STAKED_NODE_ID")) {
            requireNonNull(stakedNodeIdInOp);
            validateTrue(stakedNodeIdInOp >= -1L, INVALID_STAKING_ID);
            validateTrue(networkInfo.nodeInfo(stakedNodeIdInOp) != null, INVALID_STAKING_ID);
        }
    }

    /**
     * Validates if the staked id is a sentinel value. Sentinel values are used to reset staking
     * on an account. The sentinel values are -1 for stakedNodeId and 0.0.0 for stakedAccountId.
     * @param stakedIdKind staked id kind
     * @param stakedAccountId staked account id
     * @param stakedNodeId staked node id
     * @return true if staked id is a sentinel value
     */
    private static boolean isValidStakingSentinel(@NonNull String stakedIdKind, @Nullable AccountID stakedAccountId, @Nullable Long stakedNodeId) {
        if (stakedIdKind.equals("STAKED_ACCOUNT_ID")) {
            // current checking only account num since shard and realm are 0.0
            return requireNonNull(stakedAccountId).accountNumOrThrow() == 0;
        } else if (stakedIdKind.equals("STAKED_NODE_ID")) {
            return requireNonNull(stakedNodeId) == -1;
        } else {
            return false;
        }
    }

    private static boolean isValidStakingIdForCreation(final String stakedIdKind, final AccountID stakedAccountId, final Long stakedNodeId) {
        if (stakedIdKind.equals("STAKED_ACCOUNT_ID")) {
            // current checking only account num since shard and realm are 0.0
            return requireNonNull(stakedAccountId).accountNumOrThrow() > 0;
        } else if (stakedIdKind.equals("STAKED_NODE_ID")) {
            return requireNonNull(stakedNodeId) >= 0;
        } else {
            return false;
        }
    }
}
