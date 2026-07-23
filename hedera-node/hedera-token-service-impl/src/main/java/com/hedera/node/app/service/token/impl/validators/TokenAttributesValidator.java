// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.token.impl.validators;

import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_ADMIN_KEY;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_CUSTOM_FEE_SCHEDULE_KEY;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_FREEZE_KEY;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_KYC_KEY;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_METADATA_KEY;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_PAUSE_KEY;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_SUPPLY_KEY;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_WIPE_KEY;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_ZERO_BYTE_IN_STRING;
import static com.hedera.hapi.node.base.ResponseCodeEnum.METADATA_TOO_LONG;
import static com.hedera.hapi.node.base.ResponseCodeEnum.MISSING_TOKEN_NAME;
import static com.hedera.hapi.node.base.ResponseCodeEnum.MISSING_TOKEN_SYMBOL;
import static com.hedera.hapi.node.base.ResponseCodeEnum.TOKEN_NAME_TOO_LONG;
import static com.hedera.hapi.node.base.ResponseCodeEnum.TOKEN_SYMBOL_TOO_LONG;
import static com.hedera.node.app.hapi.utils.keys.KeyUtils.isValid;
import static com.hedera.node.app.spi.validation.AttributeValidator.isKeyRemoval;
import static com.hedera.node.app.spi.workflows.HandleException.validateTrue;
import com.hedera.hapi.node.base.Key;
import com.hedera.hapi.node.base.KeyList;
import com.hedera.hapi.node.base.ResponseCodeEnum;
import com.hedera.node.config.data.TokensConfig;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.nio.charset.StandardCharsets;
import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * Provides validation for token fields like token type,  token supply type, token symbol etc.,.
 * It is used in pureChecks for token creation.
 */
@Singleton
public class TokenAttributesValidator {

    /**
     * Default constructor for injection.
     */
    @Inject
    public TokenAttributesValidator() {
        // Dagger
    }

    public void validateTokenSymbol(@Nullable final String symbol, @NonNull final TokensConfig tokensConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void validateTokenName(@Nullable final String name, @NonNull final TokensConfig tokensConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void validateTokenMetadata(@NonNull final Bytes metadata, @NonNull final TokensConfig tokensConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Given a token name or token symbol, validates that it is not null, not empty, not too long, and does not contain
     * a zero byte.
     * @param s the token name or symbol to validate
     * @param maxLen the maximum number of UTF-8 bytes allowed in the token name or symbol
     * @param onMissing the response code to use if the token name or symbol is null or empty
     * @param onTooLong the response code to use if the token name or symbol is too long
     */
    private void tokenStringCheck(@Nullable final String s, final int maxLen, @NonNull final ResponseCodeEnum onMissing, @NonNull final ResponseCodeEnum onTooLong) {
        validateTrue(s != null, onMissing);
        final int numUtf8Bytes = s.getBytes(StandardCharsets.UTF_8).length;
        validateTrue(numUtf8Bytes != 0, onMissing);
        validateTrue(numUtf8Bytes <= maxLen, onTooLong);
        validateTrue(!s.contains("\u0000"), INVALID_ZERO_BYTE_IN_STRING);
    }

    public void validateTokenKeys(final boolean hasAdminKey, @Nullable final Key adminKey, final boolean hasKycKey, @Nullable final Key kycKey, final boolean hasWipeKey, @Nullable final Key wipeKey, final boolean hasSupplyKey, @Nullable final Key supplyKey, final boolean hasFreezeKey, @Nullable final Key freezeKey, final boolean hasFeeScheduleKey, @Nullable final Key feeScheduleKey, final boolean hasPauseKey, @Nullable final Key pauseKey, final boolean hasMetadataKey, @Nullable final Key metadataKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
