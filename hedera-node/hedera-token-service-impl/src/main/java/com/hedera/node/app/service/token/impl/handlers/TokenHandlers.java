// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.token.impl.handlers;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Objects;
import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * Wrapper class for all handlers of the token service. This should be a {@code record} but it looks like Dagger does
 * not support Java records
 */
@Singleton
// Suppressing the warning that this class is too big
@SuppressWarnings("java:S6539")
public class TokenHandlers {

    private final CryptoCreateHandler cryptoCreateHandler;

    private final CryptoUpdateHandler cryptoUpdateHandler;

    private final CryptoTransferHandler cryptoTransferHandler;

    private final CryptoDeleteHandler cryptoDeleteHandler;

    private final CryptoApproveAllowanceHandler cryptoApproveAllowanceHandler;

    private final CryptoDeleteAllowanceHandler cryptoDeleteAllowanceHandler;

    private final CryptoAddLiveHashHandler cryptoAddLiveHashHandler;

    private final CryptoDeleteLiveHashHandler cryptoDeleteLiveHashHandler;

    private final TokenCreateHandler tokenCreateHandler;

    private final TokenUpdateHandler tokenUpdateHandler;

    private final TokenMintHandler tokenMintHandler;

    private final TokenBurnHandler tokenBurnHandler;

    private final TokenDeleteHandler tokenDeleteHandler;

    private final TokenAccountWipeHandler tokenAccountWipeHandler;

    private final TokenFreezeAccountHandler tokenFreezeAccountHandler;

    private final TokenUnfreezeAccountHandler tokenUnfreezeAccountHandler;

    private final TokenGrantKycToAccountHandler tokenGrantKycToAccountHandler;

    private final TokenRevokeKycFromAccountHandler tokenRevokeKycFromAccountHandler;

    private final TokenAssociateToAccountHandler tokenAssociateToAccountHandler;

    private final TokenDissociateFromAccountHandler tokenDissociateFromAccountHandler;

    private final TokenFeeScheduleUpdateHandler tokenFeeScheduleUpdateHandler;

    private final TokenPauseHandler tokenPauseHandler;

    private final TokenUnpauseHandler tokenUnpauseHandler;

    private final CryptoGetAccountBalanceHandler cryptoGetAccountBalanceHandler;

    private final CryptoGetAccountInfoHandler cryptoGetAccountInfoHandler;

    private final CryptoGetAccountRecordsHandler cryptoGetAccountRecordsHandler;

    private final CryptoGetLiveHashHandler cryptoGetLiveHashHandler;

    private final CryptoGetStakersHandler cryptoGetStakersHandler;

    private final TokenGetInfoHandler tokenGetInfoHandler;

    private final TokenGetAccountNftInfosHandler tokenGetAccountNftInfosHandler;

    private final TokenGetNftInfoHandler tokenGetNftInfoHandler;

    private final TokenGetNftInfosHandler tokenGetNftInfosHandler;

    private final TokenUpdateNftsHandler tokenUpdateNftsHandler;

    private final TokenAirdropHandler tokenAirdropHandler;

    private final TokenRejectHandler tokenRejectHandler;

    private final TokenCancelAirdropHandler tokenCancelAirdropHandler;

    private final TokenClaimAirdropHandler tokenClaimAirdropHandler;

    /**
     * Constructor for the TokenHandlers.
     * @param cryptoCreateHandler crypto create handler
     * @param cryptoUpdateHandler crypto update handler
     * @param cryptoTransferHandler crypto transfer handler
     * @param cryptoDeleteHandler crypto delete handler
     * @param cryptoApproveAllowanceHandler crypto approve allowance handler
     * @param cryptoDeleteAllowanceHandler crypto delete allowance handler
     * @param cryptoAddLiveHashHandler crypto add live hash handler
     * @param cryptoDeleteLiveHashHandler crypto delete live hash handler
     * @param tokenCreateHandler token create handler
     * @param tokenUpdateHandler token update handler
     * @param tokenMintHandler token mint handler
     * @param tokenBurnHandler token burn handler
     * @param tokenDeleteHandler token delete handler
     * @param tokenAccountWipeHandler token account wipe handler
     * @param tokenFreezeAccountHandler token freeze account handler
     * @param tokenUnfreezeAccountHandler token unfreeze account handler
     * @param tokenGrantKycToAccountHandler token grant kyc to account handler
     * @param tokenRevokeKycFromAccountHandler token revoke kyc from account handler
     * @param tokenAssociateToAccountHandler token associate to account handler
     * @param tokenDissociateFromAccountHandler token dissociate from account handler
     * @param tokenFeeScheduleUpdateHandler token fee schedule update handler
     * @param tokenPauseHandler token pause handler
     * @param tokenUnpauseHandler token unpause handler
     * @param cryptoGetAccountBalanceHandler crypto get account balance handler
     * @param cryptoGetAccountInfoHandler crypto get account info handler
     * @param cryptoGetAccountRecordsHandler crypto get account records handler
     * @param cryptoGetLiveHashHandler crypto get live hash handler
     * @param cryptoGetStakersHandler crypto get stakers handler
     * @param tokenGetInfoHandler token get info handler
     * @param tokenGetAccountNftInfosHandler token get account nft infos handler
     * @param tokenGetNftInfoHandler token get nft info handler
     * @param tokenGetNftInfosHandler token get nft infos handler
     * @param tokenUpdateNftsHandler token update nfts handler
     * @param tokenRejectHandler token reject handler
     * @param tokenCancelAirdropHandler token cancel airdrop handler
     * @param tokenClaimAirdropHandler token claim airdrop handler
     */
    @Inject
    public TokenHandlers(@NonNull final CryptoCreateHandler cryptoCreateHandler, @NonNull final CryptoUpdateHandler cryptoUpdateHandler, @NonNull final CryptoTransferHandler cryptoTransferHandler, @NonNull final CryptoDeleteHandler cryptoDeleteHandler, @NonNull final CryptoApproveAllowanceHandler cryptoApproveAllowanceHandler, @NonNull final CryptoDeleteAllowanceHandler cryptoDeleteAllowanceHandler, @NonNull final CryptoAddLiveHashHandler cryptoAddLiveHashHandler, @NonNull final CryptoDeleteLiveHashHandler cryptoDeleteLiveHashHandler, @NonNull final TokenCreateHandler tokenCreateHandler, @NonNull final TokenUpdateHandler tokenUpdateHandler, @NonNull final TokenMintHandler tokenMintHandler, @NonNull final TokenBurnHandler tokenBurnHandler, @NonNull final TokenDeleteHandler tokenDeleteHandler, @NonNull final TokenAccountWipeHandler tokenAccountWipeHandler, @NonNull final TokenFreezeAccountHandler tokenFreezeAccountHandler, @NonNull final TokenUnfreezeAccountHandler tokenUnfreezeAccountHandler, @NonNull final TokenGrantKycToAccountHandler tokenGrantKycToAccountHandler, @NonNull final TokenRevokeKycFromAccountHandler tokenRevokeKycFromAccountHandler, @NonNull final TokenAssociateToAccountHandler tokenAssociateToAccountHandler, @NonNull final TokenDissociateFromAccountHandler tokenDissociateFromAccountHandler, @NonNull final TokenFeeScheduleUpdateHandler tokenFeeScheduleUpdateHandler, @NonNull final TokenPauseHandler tokenPauseHandler, @NonNull final TokenUnpauseHandler tokenUnpauseHandler, @NonNull final CryptoGetAccountBalanceHandler cryptoGetAccountBalanceHandler, @NonNull final CryptoGetAccountInfoHandler cryptoGetAccountInfoHandler, @NonNull final CryptoGetAccountRecordsHandler cryptoGetAccountRecordsHandler, @NonNull final CryptoGetLiveHashHandler cryptoGetLiveHashHandler, @NonNull final CryptoGetStakersHandler cryptoGetStakersHandler, @NonNull final TokenGetInfoHandler tokenGetInfoHandler, @NonNull final TokenGetAccountNftInfosHandler tokenGetAccountNftInfosHandler, @NonNull final TokenGetNftInfoHandler tokenGetNftInfoHandler, @NonNull final TokenGetNftInfosHandler tokenGetNftInfosHandler, @NonNull final TokenRejectHandler tokenRejectHandler, @NonNull final TokenUpdateNftsHandler tokenUpdateNftsHandler, @NonNull final TokenCancelAirdropHandler tokenCancelAirdropHandler, @NonNull final TokenClaimAirdropHandler tokenClaimAirdropHandler, @NonNull final TokenAirdropHandler tokenAirdropHandler) {
        this.cryptoCreateHandler = Objects.requireNonNull(cryptoCreateHandler, "cryptoCreateHandler must not be null");
        this.cryptoUpdateHandler = Objects.requireNonNull(cryptoUpdateHandler, "cryptoUpdateHandler must not be null");
        this.cryptoTransferHandler = Objects.requireNonNull(cryptoTransferHandler, "cryptoTransferHandler must not be null");
        this.cryptoDeleteHandler = Objects.requireNonNull(cryptoDeleteHandler, "cryptoDeleteHandler must not be null");
        this.cryptoApproveAllowanceHandler = Objects.requireNonNull(cryptoApproveAllowanceHandler, "cryptoApproveAllowanceHandler must not be null");
        this.cryptoDeleteAllowanceHandler = Objects.requireNonNull(cryptoDeleteAllowanceHandler, "cryptoDeleteAllowanceHandler must not be null");
        this.cryptoAddLiveHashHandler = Objects.requireNonNull(cryptoAddLiveHashHandler, "cryptoAddLiveHashHandler must not be null");
        this.cryptoDeleteLiveHashHandler = Objects.requireNonNull(cryptoDeleteLiveHashHandler, "cryptoDeleteLiveHashHandler must not be null");
        this.tokenCreateHandler = Objects.requireNonNull(tokenCreateHandler, "tokenCreateHandler must not be null");
        this.tokenUpdateHandler = Objects.requireNonNull(tokenUpdateHandler, "tokenUpdateHandler must not be null");
        this.tokenMintHandler = Objects.requireNonNull(tokenMintHandler, "tokenMintHandler must not be null");
        this.tokenBurnHandler = Objects.requireNonNull(tokenBurnHandler, "tokenBurnHandler must not be null");
        this.tokenDeleteHandler = Objects.requireNonNull(tokenDeleteHandler, "tokenDeleteHandler must not be null");
        this.tokenAccountWipeHandler = Objects.requireNonNull(tokenAccountWipeHandler, "tokenAccountWipeHandler must not be null");
        this.tokenFreezeAccountHandler = Objects.requireNonNull(tokenFreezeAccountHandler, "tokenFreezeAccountHandler must not be null");
        this.tokenUnfreezeAccountHandler = Objects.requireNonNull(tokenUnfreezeAccountHandler, "tokenUnfreezeAccountHandler must not be null");
        this.tokenGrantKycToAccountHandler = Objects.requireNonNull(tokenGrantKycToAccountHandler, "tokenGrantKycToAccountHandler must not be null");
        this.tokenRevokeKycFromAccountHandler = Objects.requireNonNull(tokenRevokeKycFromAccountHandler, "tokenRevokeKycFromAccountHandler must not be null");
        this.tokenAssociateToAccountHandler = Objects.requireNonNull(tokenAssociateToAccountHandler, "tokenAssociateToAccountHandler must not be null");
        this.tokenDissociateFromAccountHandler = Objects.requireNonNull(tokenDissociateFromAccountHandler, "tokenDissociateFromAccountHandler must not be null");
        this.tokenFeeScheduleUpdateHandler = Objects.requireNonNull(tokenFeeScheduleUpdateHandler, "tokenFeeScheduleUpdateHandler must not be null");
        this.tokenPauseHandler = Objects.requireNonNull(tokenPauseHandler, "tokenPauseHandler must not be null");
        this.tokenUnpauseHandler = Objects.requireNonNull(tokenUnpauseHandler, "tokenUnpauseHandler must not be null");
        this.cryptoGetAccountBalanceHandler = Objects.requireNonNull(cryptoGetAccountBalanceHandler, "cryptoGetAccountBalanceHandler must not be null");
        this.cryptoGetAccountInfoHandler = Objects.requireNonNull(cryptoGetAccountInfoHandler, "cryptoGetAccountInfoHandler must not be null");
        this.cryptoGetAccountRecordsHandler = Objects.requireNonNull(cryptoGetAccountRecordsHandler, "cryptoGetAccountRecordsHandler must not be null");
        this.cryptoGetLiveHashHandler = Objects.requireNonNull(cryptoGetLiveHashHandler, "cryptoGetLiveHashHandler must not be null");
        this.cryptoGetStakersHandler = Objects.requireNonNull(cryptoGetStakersHandler, "cryptoGetStakersHandler must not be null");
        this.tokenGetInfoHandler = Objects.requireNonNull(tokenGetInfoHandler, "tokenGetInfoHandler must not be null");
        this.tokenGetAccountNftInfosHandler = Objects.requireNonNull(tokenGetAccountNftInfosHandler, "tokenGetAccountNftInfosHandler must not be null");
        this.tokenGetNftInfoHandler = Objects.requireNonNull(tokenGetNftInfoHandler, "tokenGetNftInfoHandler must not be null");
        this.tokenGetNftInfosHandler = Objects.requireNonNull(tokenGetNftInfosHandler, "tokenGetNftInfosHandler must not be null");
        this.tokenUpdateNftsHandler = Objects.requireNonNull(tokenUpdateNftsHandler, "tokenUpdateNftsHandler must not be null");
        this.tokenRejectHandler = Objects.requireNonNull(tokenRejectHandler, "tokenRejectHandler must not be null");
        this.tokenAirdropHandler = Objects.requireNonNull(tokenAirdropHandler, "tokenAirdropsHandler must not be null");
        this.tokenCancelAirdropHandler = Objects.requireNonNull(tokenCancelAirdropHandler, "tokenCancelAirdropHandler must not be null");
        this.tokenClaimAirdropHandler = Objects.requireNonNull(tokenClaimAirdropHandler, "tokenClaimAirdropHandler must not be null");
    }

    public CryptoCreateHandler cryptoCreateHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CryptoUpdateHandler cryptoUpdateHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CryptoTransferHandler cryptoTransferHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CryptoDeleteHandler cryptoDeleteHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CryptoApproveAllowanceHandler cryptoApproveAllowanceHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CryptoDeleteAllowanceHandler cryptoDeleteAllowanceHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CryptoAddLiveHashHandler cryptoAddLiveHashHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CryptoDeleteLiveHashHandler cryptoDeleteLiveHashHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenCreateHandler tokenCreateHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenUpdateHandler tokenUpdateHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenMintHandler tokenMintHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenBurnHandler tokenBurnHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenDeleteHandler tokenDeleteHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenAccountWipeHandler tokenAccountWipeHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenFreezeAccountHandler tokenFreezeAccountHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenUnfreezeAccountHandler tokenUnfreezeAccountHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenGrantKycToAccountHandler tokenGrantKycToAccountHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenRevokeKycFromAccountHandler tokenRevokeKycFromAccountHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenAssociateToAccountHandler tokenAssociateToAccountHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenDissociateFromAccountHandler tokenDissociateFromAccountHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenFeeScheduleUpdateHandler tokenFeeScheduleUpdateHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenPauseHandler tokenPauseHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenUnpauseHandler tokenUnpauseHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CryptoGetAccountBalanceHandler cryptoGetAccountBalanceHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CryptoGetAccountInfoHandler cryptoGetAccountInfoHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CryptoGetAccountRecordsHandler cryptoGetAccountRecordsHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CryptoGetLiveHashHandler cryptoGetLiveHashHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CryptoGetStakersHandler cryptoGetStakersHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenGetInfoHandler tokenGetInfoHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenGetAccountNftInfosHandler tokenGetAccountNftInfosHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenGetNftInfoHandler tokenGetNftInfoHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenGetNftInfosHandler tokenGetNftInfosHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenUpdateNftsHandler tokenUpdateNftsHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenRejectHandler tokenRejectHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenCancelAirdropHandler tokenCancelAirdropHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenClaimAirdropHandler tokenClaimAirdropHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenAirdropHandler tokenAirdropsHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
