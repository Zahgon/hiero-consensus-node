// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.token.impl.validators;

import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_ADMIN_KEY;
import static com.hedera.hapi.node.base.ResponseCodeEnum.KEY_REQUIRED;
import static com.hedera.node.app.hapi.utils.keys.KeyUtils.IMMUTABILITY_SENTINEL_KEY;
import static com.hedera.node.app.hapi.utils.keys.KeyUtils.isValid;
import static com.hedera.node.app.service.token.impl.handlers.BaseTokenHandler.UNLIMITED_AUTOMATIC_ASSOCIATIONS;
import com.hedera.hapi.node.base.Key;
import com.hedera.hapi.node.base.ResponseCodeEnum;
import com.hedera.node.app.hapi.utils.keys.KeyUtils;
import com.hedera.node.app.spi.validation.AttributeValidator;
import com.hedera.node.app.spi.workflows.HandleException;
import com.hedera.node.config.data.EntitiesConfig;
import com.hedera.node.config.data.LedgerConfig;
import com.hedera.node.config.data.TokensConfig;
import edu.umd.cs.findbugs.annotations.NonNull;
import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * Provides validation for token fields like token type,  token supply type, token symbol etc.,
 * It is used in pureChecks for token creation.
 */
@Singleton
public class CryptoCreateValidator {

    /**
     * Default constructor for injection.
     */
    @Inject
    public CryptoCreateValidator() {
        // Exists for injection
    }

    public void validateKey(@NonNull final Key key, @NonNull final AttributeValidator attributeValidator, final boolean isInternalDispatch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean tooManyAutoAssociations(final int numAssociations, @NonNull final LedgerConfig ledgerConfig, @NonNull final EntitiesConfig entitiesConfig, @NonNull final TokensConfig tokensConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
