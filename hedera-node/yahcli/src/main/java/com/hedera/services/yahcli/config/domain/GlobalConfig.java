// SPDX-License-Identifier: Apache-2.0
package com.hedera.services.yahcli.config.domain;

import java.util.Map;

public class GlobalConfig {

    private String defaultNetwork;

    private Map<String, NetConfig> networks;

    public Map<String, NetConfig> getNetworks() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNetworks(Map<String, NetConfig> networks) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDefaultNetwork() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDefaultNetwork(String defaultNetwork) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
