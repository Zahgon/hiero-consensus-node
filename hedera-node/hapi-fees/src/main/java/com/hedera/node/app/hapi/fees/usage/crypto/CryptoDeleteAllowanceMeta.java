// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.fees.usage.crypto;

import static com.hedera.node.app.hapi.utils.fee.FeeBuilder.LONG_SIZE;
import static com.hedera.node.app.hapi.utils.fee.FeeBuilder.NFT_DELETE_ALLOWANCE_SIZE;
import com.google.common.base.MoreObjects;
import com.hederahashgraph.api.proto.java.CryptoDeleteAllowanceTransactionBody;
import com.hederahashgraph.api.proto.java.NftRemoveAllowance;
import java.util.List;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;

/**
 * Metadata for CryptoDeleteAllowance
 */
public class CryptoDeleteAllowanceMeta {

    private final long effectiveNow;

    private final long msgBytesUsed;

    public CryptoDeleteAllowanceMeta(Builder builder) {
        effectiveNow = builder.effectiveNow;
        msgBytesUsed = builder.msgBytesUsed;
    }

    public CryptoDeleteAllowanceMeta(CryptoDeleteAllowanceTransactionBody cryptoDeleteTxnBody, long transactionValidStartSecs) {
        effectiveNow = transactionValidStartSecs;
        msgBytesUsed = bytesUsedInTxn(cryptoDeleteTxnBody);
    }

    private int bytesUsedInTxn(CryptoDeleteAllowanceTransactionBody op) {
        return op.getNftAllowancesCount() * NFT_DELETE_ALLOWANCE_SIZE + countNftDeleteSerials(op.getNftAllowancesList()) * LONG_SIZE;
    }

    public static int countNftDeleteSerials(final List<NftRemoveAllowance> nftAllowancesList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder newBuilder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getEffectiveNow() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getMsgBytesUsed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Builder {

        private long effectiveNow;

        private long msgBytesUsed;

        public CryptoDeleteAllowanceMeta.Builder effectiveNow(long now) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public CryptoDeleteAllowanceMeta.Builder msgBytesUsed(long msgBytesUsed) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder() {
            // empty here on purpose.
        }

        public CryptoDeleteAllowanceMeta build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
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
