// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.token.api;

import static com.hedera.hapi.node.base.TokenFreezeStatus.FREEZE_NOT_APPLICABLE;
import static com.hedera.hapi.node.base.TokenFreezeStatus.FROZEN;
import static com.hedera.hapi.node.base.TokenFreezeStatus.UNFROZEN;
import static com.hedera.hapi.node.base.TokenKycStatus.GRANTED;
import static com.hedera.hapi.node.base.TokenKycStatus.KYC_NOT_APPLICABLE;
import static com.hedera.hapi.node.base.TokenKycStatus.REVOKED;
import static com.hedera.node.app.hapi.utils.CommonUtils.asEvmAddress;
import static com.hedera.node.app.service.token.AliasUtils.extractEvmAddress;
import static com.hedera.node.app.service.token.api.StakingRewardsApi.epochSecondAtStartOfPeriod;
import static com.hedera.node.app.service.token.api.StakingRewardsApi.estimatePendingReward;
import static java.util.Objects.requireNonNull;
import static org.hiero.base.utility.CommonUtils.hex;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.StakingInfo;
import com.hedera.hapi.node.base.Timestamp;
import com.hedera.hapi.node.base.TokenFreezeStatus;
import com.hedera.hapi.node.base.TokenID;
import com.hedera.hapi.node.base.TokenKycStatus;
import com.hedera.hapi.node.base.TokenRelationship;
import com.hedera.hapi.node.state.token.Account;
import com.hedera.hapi.node.state.token.Token;
import com.hedera.hapi.node.state.token.TokenRelation;
import com.hedera.node.app.service.token.ReadableStakingInfoStore;
import com.hedera.node.app.service.token.ReadableTokenRelationStore;
import com.hedera.node.app.service.token.ReadableTokenStore;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

/**
 * Methods for summarizing an account's relationships and attributes to HAPI clients.
 */
public interface AccountSummariesApi {

    /**
     * The size of an EVM address.
     */
    int EVM_ADDRESS_SIZE = 20;

    /**
     * The sentinel node id to represent stakingNodeId is absent on account.
     * It is -1 because nodeId 0 is allowed for network.
     */
    long SENTINEL_NODE_ID = -1L;

    /**
     * The sentinel account id to represent stakedAccountId is absent on account.
     */
    AccountID SENTINEL_ACCOUNT_ID = AccountID.newBuilder().accountNum(0).build();

    static String hexedEvmAddressOf(@NonNull final Account account) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static List<TokenRelationship> tokenRelationshipsOf(@NonNull final Account account, @NonNull final ReadableTokenStore readableTokenStore, @NonNull final ReadableTokenRelationStore tokenRelationStore, final long limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void addTokenRelation(List<TokenRelationship> ret, Token token, TokenRelation tokenRelation, TokenID tokenId) {
        TokenFreezeStatus freezeStatus = FREEZE_NOT_APPLICABLE;
        if (token.hasFreezeKey()) {
            freezeStatus = tokenRelation.frozen() ? FROZEN : UNFROZEN;
        }
        TokenKycStatus kycStatus = KYC_NOT_APPLICABLE;
        if (token.hasKycKey()) {
            kycStatus = tokenRelation.kycGranted() ? GRANTED : REVOKED;
        }
        final var tokenRelationship = TokenRelationship.newBuilder().tokenId(tokenId).symbol(token.symbol()).balance(tokenRelation.balance()).decimals(token.decimals()).kycStatus(kycStatus).freezeStatus(freezeStatus).automaticAssociation(tokenRelation.automaticAssociation()).build();
        ret.add(tokenRelationship);
    }

    static StakingInfo summarizeStakingInfo(final int numStoredPeriods, final long stakePeriodMins, final boolean areRewardsActive, @NonNull final Account account, @NonNull final ReadableStakingInfoStore stakingInfoStore, @NonNull final Instant estimatedConsensusNow) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void addNodeStakeMeta(final int numStoredPeriods, final long stakePeriodMins, final boolean areRewardsActive, @NonNull final Account account, @NonNull final ReadableStakingInfoStore readableStakingInfoStore, @NonNull final StakingInfo.Builder stakingInfo, @NonNull final Instant estimatedConsensusNow) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
