// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.fees.usage;

import static com.hedera.node.app.hapi.utils.fee.FeeBuilder.BASIC_ENTITY_ID_SIZE;
import static com.hedera.node.app.hapi.utils.fee.FeeBuilder.LONG_SIZE;

public enum SingletonUsageProperties implements UsageProperties {

    USAGE_PROPERTIES;

    @Override
    public int accountAmountBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int nftTransferBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long legacyReceiptStorageSecs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
