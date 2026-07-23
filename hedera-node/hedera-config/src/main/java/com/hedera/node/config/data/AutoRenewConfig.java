// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.config.data;

import com.hedera.node.config.NetworkProperty;
import com.swirlds.config.api.ConfigData;
import com.swirlds.config.api.ConfigProperty;
import java.util.Set;

@ConfigData("autoRenew")
public record AutoRenewConfig(@ConfigProperty(defaultValue = "") @NetworkProperty Set<String> targetTypes) {

    public boolean expireContracts() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean expireAccounts() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isAutoRenewEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
