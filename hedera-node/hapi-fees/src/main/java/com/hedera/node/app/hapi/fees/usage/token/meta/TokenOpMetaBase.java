// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.fees.usage.token.meta;

import com.google.common.base.MoreObjects;
import com.hederahashgraph.api.proto.java.SubType;

public abstract class TokenOpMetaBase {

    private final int bpt;

    private final SubType subType;

    private final long transferRecordRb;

    protected TokenOpMetaBase(final int bpt, final SubType subType, final long transferRecordRb) {
        this.bpt = bpt;
        this.subType = subType;
        this.transferRecordRb = transferRecordRb;
    }

    public SubType getSubType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getBpt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getTransferRecordDb() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected MoreObjects.ToStringHelper toStringHelper() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
