// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.fees.usage.crypto;

import static com.hedera.node.app.hapi.fees.usage.crypto.CryptoContextUtils.convertToCryptoMap;
import static com.hedera.node.app.hapi.fees.usage.crypto.CryptoContextUtils.convertToNftMap;
import static com.hedera.node.app.hapi.fees.usage.crypto.CryptoContextUtils.convertToTokenMap;
import static com.hedera.node.app.hapi.fees.usage.crypto.CryptoContextUtils.countSerials;
import static com.hedera.node.app.hapi.utils.fee.FeeBuilder.CRYPTO_ALLOWANCE_SIZE;
import static com.hedera.node.app.hapi.utils.fee.FeeBuilder.LONG_SIZE;
import static com.hedera.node.app.hapi.utils.fee.FeeBuilder.NFT_ALLOWANCE_SIZE;
import static com.hedera.node.app.hapi.utils.fee.FeeBuilder.TOKEN_ALLOWANCE_SIZE;
import com.google.common.base.MoreObjects;
import com.hederahashgraph.api.proto.java.CryptoApproveAllowanceTransactionBody;
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;

/**
 * Metadata for CryptoApproveAllowance
 */
public class CryptoApproveAllowanceMeta {

    private final long effectiveNow;

    private final long msgBytesUsed;

    private final Map<Long, Long> cryptoAllowances;

    private final int cryptoAllowancesCount;

    private final Map<AllowanceId, Long> tokenAllowances;

    private final Set<AllowanceId> nftAllowances;

    public CryptoApproveAllowanceMeta(final Builder builder) {
        effectiveNow = builder.effectiveNow;
        msgBytesUsed = builder.msgBytesUsed;
        cryptoAllowances = builder.cryptoAllowances;
        cryptoAllowancesCount = cryptoAllowances.size();
        tokenAllowances = builder.tokenAllowances;
        nftAllowances = builder.nftAllowances;
    }

    public CryptoApproveAllowanceMeta(final CryptoApproveAllowanceTransactionBody cryptoApproveTxnBody, final long transactionValidStartSecs) {
        effectiveNow = transactionValidStartSecs;
        msgBytesUsed = bytesUsedInTxn(cryptoApproveTxnBody);
        cryptoAllowances = convertToCryptoMap(cryptoApproveTxnBody.getCryptoAllowancesList());
        cryptoAllowancesCount = cryptoApproveTxnBody.getCryptoAllowancesCount();
        tokenAllowances = convertToTokenMap(cryptoApproveTxnBody.getTokenAllowancesList());
        nftAllowances = convertToNftMap(cryptoApproveTxnBody.getNftAllowancesList());
    }

    public int getCryptoAllowancesCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private int bytesUsedInTxn(final CryptoApproveAllowanceTransactionBody op) {
        return op.getCryptoAllowancesCount() * CRYPTO_ALLOWANCE_SIZE + op.getTokenAllowancesCount() * TOKEN_ALLOWANCE_SIZE + op.getNftAllowancesCount() * NFT_ALLOWANCE_SIZE + countSerials(op.getNftAllowancesList()) * LONG_SIZE;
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

    public Map<Long, Long> getCryptoAllowances() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<AllowanceId, Long> getTokenAllowances() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<AllowanceId> getNftAllowances() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Builder {

        private long effectiveNow;

        private long msgBytesUsed;

        private Map<Long, Long> cryptoAllowances;

        private Map<AllowanceId, Long> tokenAllowances;

        private Set<AllowanceId> nftAllowances;

        public CryptoApproveAllowanceMeta.Builder cryptoAllowances(final Map<Long, Long> cryptoAllowances) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public CryptoApproveAllowanceMeta.Builder tokenAllowances(final Map<AllowanceId, Long> tokenAllowances) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public CryptoApproveAllowanceMeta.Builder nftAllowances(final Set<AllowanceId> nftAllowances) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public CryptoApproveAllowanceMeta.Builder effectiveNow(final long now) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public CryptoApproveAllowanceMeta.Builder msgBytesUsed(final long msgBytesUsed) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder() {
            // empty here on purpose.
        }

        public CryptoApproveAllowanceMeta build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @Override
    public boolean equals(final Object obj) {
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
