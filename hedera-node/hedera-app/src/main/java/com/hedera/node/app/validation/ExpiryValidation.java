// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.validation;

import static com.hedera.hapi.node.base.ResponseCodeEnum.ACCOUNT_EXPIRED_AND_PENDING_REMOVAL;
import static com.hedera.hapi.node.base.ResponseCodeEnum.CONTRACT_EXPIRED_AND_PENDING_REMOVAL;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.state.token.Account;
import com.hedera.node.app.spi.workflows.PreCheckException;
import com.hedera.node.config.ConfigProvider;
import com.hedera.node.config.data.AutoRenewConfig;
import edu.umd.cs.findbugs.annotations.NonNull;
import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * Validations related to entity expiry
 */
@Singleton
public class ExpiryValidation {

    private final ConfigProvider configProvider;

    @Inject
    public ExpiryValidation(ConfigProvider configProvider) {
        this.configProvider = requireNonNull(configProvider, "configProvider must not be null");
    }

    public void checkAccountExpiry(@NonNull final Account account) throws PreCheckException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
