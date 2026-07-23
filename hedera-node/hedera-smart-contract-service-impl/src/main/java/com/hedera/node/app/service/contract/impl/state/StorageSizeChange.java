// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.state;

import com.hedera.hapi.node.base.ContractID;

public record StorageSizeChange(ContractID contractID, int numRemovals, int numInsertions) {

    public int numAdded() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int netChange() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
