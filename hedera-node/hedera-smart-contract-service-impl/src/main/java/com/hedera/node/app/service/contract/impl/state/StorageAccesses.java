// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.state;

import com.hedera.hapi.node.base.ContractID;
import java.util.List;

public record StorageAccesses(ContractID contractID, List<StorageAccess> accesses) {

    public StorageSizeChange summarizeSizeEffects() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
