// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.token.impl.util;

// SPDX-License-Identifier: Apache-2.0
import static com.hedera.hapi.node.base.ResponseCodeEnum.ACCOUNT_DELETED;
import static com.hedera.hapi.node.base.ResponseCodeEnum.ACCOUNT_FROZEN_FOR_TOKEN;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_AUTORENEW_ACCOUNT;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_NFT_ID;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_TOKEN_ID;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_TREASURY_ACCOUNT_FOR_TOKEN;
import static com.hedera.hapi.node.base.ResponseCodeEnum.OK;
import static com.hedera.hapi.node.base.ResponseCodeEnum.TOKEN_IS_PAUSED;
import static com.hedera.hapi.node.base.ResponseCodeEnum.TOKEN_NOT_ASSOCIATED_TO_ACCOUNT;
import static com.hedera.hapi.node.base.ResponseCodeEnum.TOKEN_WAS_DELETED;
import static com.hedera.hapi.util.HapiUtils.EMPTY_KEY_LIST;
import static com.hedera.node.app.service.token.impl.util.TokenHandlerHelper.TokenValidations.REQUIRE_NOT_PAUSED;
import static com.hedera.node.app.spi.workflows.HandleException.validateFalse;
import static com.hedera.node.app.spi.workflows.HandleException.validateTrue;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.Key;
import com.hedera.hapi.node.base.NftID;
import com.hedera.hapi.node.base.ResponseCodeEnum;
import com.hedera.hapi.node.base.TokenID;
import com.hedera.hapi.node.state.token.Account;
import com.hedera.hapi.node.state.token.Nft;
import com.hedera.hapi.node.state.token.Token;
import com.hedera.hapi.node.state.token.TokenRelation;
import com.hedera.node.app.hapi.utils.EntityType;
import com.hedera.node.app.service.token.ReadableAccountStore;
import com.hedera.node.app.service.token.ReadableNftStore;
import com.hedera.node.app.service.token.ReadableTokenRelationStore;
import com.hedera.node.app.service.token.ReadableTokenStore;
import com.hedera.node.app.spi.validation.ExpiryValidator;
import com.hedera.node.app.spi.workflows.HandleException;
import com.hedera.node.app.spi.workflows.PreCheckException;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;

/**
 * Class for retrieving objects in a certain context. For example, during a {@code handler.handle(...)} call.
 * This allows compartmentalizing common validation logic without requiring store implementations to
 * throw inappropriately-contextual exceptions, and also abstracts duplicated business logic out of
 * multiple handlers.
 */
public class TokenHandlerHelper {

    private TokenHandlerHelper() {
        throw new UnsupportedOperationException("Utility class only");
    }

    /**
     * Enum to determine the type of account ID, aliased or not aliased.
     */
    public enum AccountIDType {

        /**
         * Account ID is aliased.
         */
        ALIASED_ID,
        /**
         * Account ID is not aliased.
         */
        NOT_ALIASED_ID
    }

    @NonNull
    public static Account getIfUsable(@NonNull final AccountID accountId, @NonNull final ReadableAccountStore accountStore, @NonNull final ExpiryValidator expiryValidator, @NonNull final ResponseCodeEnum errorIfNotUsable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static Account getIfUsable(@NonNull final AccountID accountId, @NonNull final ReadableAccountStore accountStore, @NonNull final ExpiryValidator expiryValidator, @NonNull final ResponseCodeEnum errorIfNotUsable, @NonNull final ResponseCodeEnum errorOnAccountDeleted, @NonNull final AccountIDType accountIDType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Token getIfUsable(@NonNull final TokenID tokenId, @NonNull final ReadableTokenStore tokenStore) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static Token getIfUsable(@NonNull final TokenID tokenId, @NonNull final ReadableTokenStore tokenStore, @NonNull final TokenValidations tokenValidations) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static Token getIfUsable(@NonNull final TokenID tokenId, @NonNull final ReadableTokenStore tokenStore, @NonNull final TokenValidations tokenValidations, @Nullable final ResponseCodeEnum errorIfNotUsable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static TokenRelation getIfUsable(@NonNull final AccountID accountId, @NonNull final TokenID tokenId, @NonNull final ReadableTokenRelationStore tokenRelStore) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Nft getIfUsable(@NonNull final NftID nftId, @NonNull final ReadableNftStore nftStore) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static Account getIfUsableForAliasedId(@NonNull final AccountID accountId, @NonNull final ReadableAccountStore accountStore, @NonNull final ExpiryValidator expiryValidator, @NonNull final ResponseCodeEnum errorIfNotUsable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static Account getIfUsableForAutoRenew(@NonNull final AccountID accountId, @NonNull final ReadableAccountStore accountStore, @NonNull final ExpiryValidator expiryValidator, @NonNull final ResponseCodeEnum errorIfNotUsable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static Account getIfUsableWithTreasury(@NonNull final AccountID accountId, @NonNull final ReadableAccountStore accountStore, @NonNull final ExpiryValidator expiryValidator, @NonNull final ResponseCodeEnum errorIfNotUsable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Enum to determine the type of validations to be performed on the token. If the token is allowed to be paused
     * or not
     */
    public enum TokenValidations {

        /**
         * Token should not be paused.
         */
        REQUIRE_NOT_PAUSED,
        /**
         * Token can be paused.
         */
        PERMIT_PAUSED
    }

    public static void verifyNotEmptyKey(@Nullable final Key key, @NonNull final ResponseCodeEnum responseCode) throws PreCheckException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
