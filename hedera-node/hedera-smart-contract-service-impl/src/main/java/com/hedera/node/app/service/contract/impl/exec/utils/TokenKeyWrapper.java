// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.utils;

public record TokenKeyWrapper(int keyType, KeyValueWrapper key) {

    public boolean isUsedForAdminKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isUsedForKycKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isUsedForFreezeKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isUsedForWipeKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isUsedForSupplyKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isUsedForFeeScheduleKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isUsedForPauseKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isUsedForMetadataKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
