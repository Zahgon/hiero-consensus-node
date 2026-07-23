// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.token.impl.util;

import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_ADMIN_KEY;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_CUSTOM_FEE_SCHEDULE_KEY;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_FREEZE_KEY;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_KYC_KEY;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_METADATA_KEY;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_PAUSE_KEY;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_SUPPLY_KEY;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_WIPE_KEY;
import static com.hedera.hapi.node.base.ResponseCodeEnum.TOKEN_HAS_NO_ADMIN_KEY;
import static com.hedera.hapi.node.base.ResponseCodeEnum.TOKEN_HAS_NO_FEE_SCHEDULE_KEY;
import static com.hedera.hapi.node.base.ResponseCodeEnum.TOKEN_HAS_NO_FREEZE_KEY;
import static com.hedera.hapi.node.base.ResponseCodeEnum.TOKEN_HAS_NO_KYC_KEY;
import static com.hedera.hapi.node.base.ResponseCodeEnum.TOKEN_HAS_NO_METADATA_KEY;
import static com.hedera.hapi.node.base.ResponseCodeEnum.TOKEN_HAS_NO_PAUSE_KEY;
import static com.hedera.hapi.node.base.ResponseCodeEnum.TOKEN_HAS_NO_SUPPLY_KEY;
import static com.hedera.hapi.node.base.ResponseCodeEnum.TOKEN_HAS_NO_WIPE_KEY;
import static com.hedera.node.app.spi.validation.AttributeValidator.isKeyRemoval;
import static com.hedera.node.app.spi.workflows.HandleException.validateTrue;
import com.hedera.hapi.node.base.Key;
import com.hedera.hapi.node.base.ResponseCodeEnum;
import com.hedera.hapi.node.state.token.Token;
import com.hedera.hapi.node.token.TokenUpdateTransactionBody;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;

/**
 * All the keys that can be updated on a Token. This provides a way to update token keys.
 */
public enum TokenKey {

    /**
     * The admin key.
     */
    ADMIN_KEY {

        @Override
        public boolean isPresentInUpdate(TokenUpdateTransactionBody update) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isPresentInitially(Token originalToken) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setOn(Token.Builder builder, TokenUpdateTransactionBody update) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Key getFromUpdate(TokenUpdateTransactionBody update) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Key getFromToken(Token originalToken) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ResponseCodeEnum tokenHasNoKeyStatus() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ResponseCodeEnum invalidKeyStatus() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    /**
     * The fee schedule key.
     */
    FEE_SCHEDULE_KEY {

        @Override
        public boolean isPresentInUpdate(TokenUpdateTransactionBody update) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isPresentInitially(Token originalToken) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setOn(final Token.Builder builder, TokenUpdateTransactionBody update) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Key getFromUpdate(TokenUpdateTransactionBody update) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Key getFromToken(Token originalToken) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ResponseCodeEnum tokenHasNoKeyStatus() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ResponseCodeEnum invalidKeyStatus() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    /**
     * The supply key.
     */
    SUPPLY_KEY {

        @Override
        public boolean isPresentInUpdate(TokenUpdateTransactionBody update) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isPresentInitially(Token originalToken) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setOn(final Token.Builder builder, TokenUpdateTransactionBody update) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Key getFromUpdate(TokenUpdateTransactionBody update) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Key getFromToken(Token originalToken) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ResponseCodeEnum tokenHasNoKeyStatus() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ResponseCodeEnum invalidKeyStatus() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    /**
     * The wipe key.
     */
    WIPE_KEY {

        @Override
        public boolean isPresentInUpdate(TokenUpdateTransactionBody update) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isPresentInitially(Token originalToken) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setOn(final Token.Builder builder, TokenUpdateTransactionBody update) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Key getFromUpdate(TokenUpdateTransactionBody update) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Key getFromToken(Token originalToken) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ResponseCodeEnum tokenHasNoKeyStatus() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ResponseCodeEnum invalidKeyStatus() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    /**
     * The pause key.
     */
    PAUSE_KEY {

        @Override
        public boolean isPresentInUpdate(TokenUpdateTransactionBody update) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isPresentInitially(Token originalToken) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setOn(final Token.Builder builder, TokenUpdateTransactionBody update) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Key getFromUpdate(TokenUpdateTransactionBody update) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Key getFromToken(Token originalToken) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ResponseCodeEnum tokenHasNoKeyStatus() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ResponseCodeEnum invalidKeyStatus() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    /**
     * The freeze key.
     */
    FREEZE_KEY {

        @Override
        public boolean isPresentInUpdate(TokenUpdateTransactionBody update) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isPresentInitially(Token originalToken) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setOn(final Token.Builder builder, TokenUpdateTransactionBody update) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Key getFromUpdate(TokenUpdateTransactionBody update) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Key getFromToken(Token originalToken) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ResponseCodeEnum tokenHasNoKeyStatus() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ResponseCodeEnum invalidKeyStatus() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    /**
     * The KYC key.
     */
    KYC_KEY {

        @Override
        public boolean isPresentInUpdate(TokenUpdateTransactionBody update) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isPresentInitially(Token originalToken) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setOn(final Token.Builder builder, TokenUpdateTransactionBody update) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Key getFromUpdate(TokenUpdateTransactionBody update) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Key getFromToken(Token originalToken) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ResponseCodeEnum tokenHasNoKeyStatus() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ResponseCodeEnum invalidKeyStatus() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    /**
     * The metadata key.
     */
    METADATA_KEY {

        @Override
        public ResponseCodeEnum invalidKeyStatus() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isPresentInUpdate(TokenUpdateTransactionBody update) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isPresentInitially(Token originalToken) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setOn(final Token.Builder builder, TokenUpdateTransactionBody update) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Key getFromUpdate(TokenUpdateTransactionBody update) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Key getFromToken(Token originalToken) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ResponseCodeEnum tokenHasNoKeyStatus() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ;

    /**
     * Check if the key is present in the update transaction body.
     * @param update the update transaction body
     * @return true if the key is present in the update transaction body
     */
    public abstract boolean isPresentInUpdate(TokenUpdateTransactionBody update);

    /**
     * Check if the key is present in the original token.
     * @param originalToken the original token
     * @return true if the key is present in the original token and false otherwise
     */
    public abstract boolean isPresentInitially(Token originalToken);

    /**
     * Set the key on the token builder.
     * @param builder the token builder
     * @param update the update transaction body
     */
    public abstract void setOn(Token.Builder builder, TokenUpdateTransactionBody update);

    /**
     * Get the key from the update transaction body.
     * @param update the update transaction body
     * @return the key or null if the key is not present
     */
    public abstract Key getFromUpdate(TokenUpdateTransactionBody update);

    /**
     * Get the key from the original token.
     * @param originalToken the original token
     * @return the key or null if the key is not present
     */
    @Nullable
    public abstract Key getFromToken(Token originalToken);

    /**
     * Get the status code to be returned when the token has no key, based on the key type.
     * @return the status code
     */
    public abstract ResponseCodeEnum tokenHasNoKeyStatus();

    /**
     * Get the status code to be returned when the key is invalid, based on the key type.
     * @return the status code
     */
    public abstract ResponseCodeEnum invalidKeyStatus();

    public boolean containsKeyRemoval(@NonNull final TokenUpdateTransactionBody update) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void updateKey(@NonNull final TokenUpdateTransactionBody update, @NonNull final Token originalToken, @NonNull final Token.Builder builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the new key value. If the key is a sentinel key used for key removals, return null. Otherwise,
     * return the key.
     * @param newKey the new key
     * @return the new key value
     */
    private static Key getNewKeyValue(Key newKey) {
        return isKeyRemoval(newKey) ? null : newKey;
    }
}
