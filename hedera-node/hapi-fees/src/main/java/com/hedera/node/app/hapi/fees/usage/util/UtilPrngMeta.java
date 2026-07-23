// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.fees.usage.util;

import static com.hedera.node.app.hapi.utils.fee.FeeBuilder.INT_SIZE;
import com.google.common.base.MoreObjects;
import com.hederahashgraph.api.proto.java.UtilPrngTransactionBody;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;

public class UtilPrngMeta {

    private final long msgBytesUsed;

    public UtilPrngMeta(UtilPrngTransactionBody txn) {
        msgBytesUsed = txn.getRange() > 0 ? INT_SIZE : 0;
    }

    public UtilPrngMeta(UtilPrngMeta.Builder builder) {
        msgBytesUsed = builder.msgBytes;
    }

    public long getMsgBytesUsed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Builder {

        private long msgBytes;

        public UtilPrngMeta.Builder msgBytesUsed(long msgBytes) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder() {
            // empty here on purpose.
        }

        public UtilPrngMeta build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static UtilPrngMeta.Builder newBuilder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
