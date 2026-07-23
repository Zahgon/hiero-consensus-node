// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.workflows.handle.validation;

import static com.hedera.hapi.node.base.ResponseCodeEnum.AUTORENEW_DURATION_NOT_IN_RANGE;
import static com.hedera.hapi.node.base.ResponseCodeEnum.BAD_ENCODING;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_EXPIRATION_TIME;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_RENEWAL_PERIOD;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_ZERO_BYTE_IN_STRING;
import static com.hedera.hapi.node.base.ResponseCodeEnum.MEMO_TOO_LONG;
import static com.hedera.node.app.hapi.utils.keys.KeyUtils.isValid;
import static com.hedera.node.app.spi.validation.ExpiryMeta.NA;
import static com.hedera.node.app.spi.workflows.HandleException.validateTrue;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.Key;
import com.hedera.hapi.node.base.ResponseCodeEnum;
import com.hedera.node.app.spi.validation.AttributeValidator;
import com.hedera.node.app.spi.workflows.HandleContext;
import com.hedera.node.app.spi.workflows.HandleException;
import com.hedera.node.config.data.EntitiesConfig;
import com.hedera.node.config.data.HederaConfig;
import com.hedera.node.config.data.LedgerConfig;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.nio.charset.StandardCharsets;

/**
 * Implementation of {@link AttributeValidator}.
 *
 * <p>The implementation is incomplete, and is a placeholder for future work.
 * GitHub Issue <a href="https://github.com/hashgraph/hedera-services/issues/6701">(#6701)</a>
 */
public class AttributeValidatorImpl implements AttributeValidator {

    private final HandleContext context;

    public AttributeValidatorImpl(@NonNull final HandleContext context) {
        this.context = requireNonNull(context, "context must not be null");
    }

    @Override
    public void validateKey(@NonNull final Key key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void validateKey(@NonNull final Key key, @NonNull final ResponseCodeEnum responseCodeEnum) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void validateMemo(@Nullable final String memo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void validateExpiry(long expiry) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void validateAutoRenewPeriod(long autoRenewPeriod) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void validateKeyAtLevel(@NonNull final Key key, final int level) {
        if (level > MAX_NESTED_KEY_LEVELS) {
            throw new HandleException(BAD_ENCODING);
        }
        if (!key.hasThresholdKey() && !key.hasKeyList()) {
            validateSimple(key);
        } else if (key.hasThresholdKey() && key.thresholdKeyOrThrow().hasKeys()) {
            key.thresholdKeyOrThrow().keysOrThrow().keys().forEach(k -> validateKeyAtLevel(k, level + 1));
        } else {
            key.keyListOrThrow().keys().forEach(k -> validateKeyAtLevel(k, level + 1));
        }
    }

    /**
     * Current behavior is to only invalidate a simple key structure if it has no explicit type. Other validations,
     * like on the number of bytes in the public key; or on the size of the threshold key; are done elsewhere.
     *
     * @param key the key to validate
     */
    private void validateSimple(@NonNull final Key key) {
        if (key.key().kind() == Key.KeyOneOfType.UNSET) {
            throw new HandleException(BAD_ENCODING);
        }
    }

    private static boolean containsZeroByte(@NonNull final byte[] bytes) {
        for (final byte b : bytes) {
            if (b == 0) {
                return true;
            }
        }
        return false;
    }
}
