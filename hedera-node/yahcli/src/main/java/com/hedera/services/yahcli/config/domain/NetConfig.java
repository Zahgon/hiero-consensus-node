// SPDX-License-Identifier: Apache-2.0
package com.hedera.services.yahcli.config.domain;

import static com.hedera.services.bdd.spec.HapiPropertySource.asEntityString;
import com.google.common.base.MoreObjects;
import com.hedera.services.bdd.spec.props.NodeConnectInfo;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

// Methods used by reflection to load java beans
@SuppressWarnings("unused")
public class NetConfig {

    private static final Integer TRADITIONAL_DEFAULT_NODE_ACCOUNT = 3;

    private String defaultPayer;

    private Integer defaultNodeAccount = TRADITIONAL_DEFAULT_NODE_ACCOUNT;

    private List<Long> allowedReceiverAccountIds;

    private List<NodeConfig> nodes;

    private Long shard;

    private Long realm;

    public String getDefaultPayer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDefaultPayer(String defaultPayer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getDefaultNodeAccount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDefaultNodeAccount(Integer defaultNodeAccount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<NodeConfig> getNodes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNodes(List<NodeConfig> nodes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Long> getAllowedReceiverAccountIds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAllowedReceiverAccountIds(List<Long> allowedReceiverAccountIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Long getShard() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setShard(Long shard) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Long getRealm() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRealm(Long realm) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, String> toSpecProperties() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<NodeConnectInfo> toNodeInfos() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
