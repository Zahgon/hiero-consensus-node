// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.fees.usage.crypto;

import static com.hedera.node.app.hapi.fees.usage.TxnUsage.keySizeIfPresent;
import static com.hedera.node.app.hapi.utils.fee.FeeBuilder.BASIC_ENTITY_ID_SIZE;
import com.google.common.base.MoreObjects;
import com.hederahashgraph.api.proto.java.CryptoCreateTransactionBody;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;

public class CryptoCreateMeta {

    private final long baseSize;

    private final long lifeTime;

    private final int maxAutomaticAssociations;

    private final long numHooks;

    public CryptoCreateMeta(final CryptoCreateTransactionBody cryptoCreateTxnBody) {
        baseSize = getCryptoCreateTxnBaseSize(cryptoCreateTxnBody);
        lifeTime = cryptoCreateTxnBody.getAutoRenewPeriod().getSeconds();
        maxAutomaticAssociations = cryptoCreateTxnBody.getMaxAutomaticTokenAssociations();
        numHooks = cryptoCreateTxnBody.getHookCreationDetailsCount();
    }

    public CryptoCreateMeta(final Builder builder) {
        this.baseSize = builder.baseSize;
        this.lifeTime = builder.lifeTime;
        this.maxAutomaticAssociations = builder.maxAutomaticAssociations;
        this.numHooks = builder.numHooks;
    }

    private long getCryptoCreateTxnBaseSize(final CryptoCreateTransactionBody op) {
        long variableBytes = op.getMemoBytes().size();
        variableBytes += keySizeIfPresent(op, CryptoCreateTransactionBody::hasKey, CryptoCreateTransactionBody::getKey);
        if (op.hasProxyAccountID()) {
            variableBytes += BASIC_ENTITY_ID_SIZE;
        }
        return variableBytes;
    }

    public long getBaseSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getLifeTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMaxAutomaticAssociations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getNumHooks() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Builder {

        private long baseSize;

        private long lifeTime;

        private int maxAutomaticAssociations;

        private long numHooks;

        public Builder() {
            // empty here on purpose.
        }

        public CryptoCreateMeta.Builder baseSize(final int baseSize) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public CryptoCreateMeta.Builder lifeTime(final long lifeTime) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public CryptoCreateMeta.Builder maxAutomaticAssociations(final int maxAutomaticAssociations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public CryptoCreateMeta.Builder numHooks(final long numHooks) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public CryptoCreateMeta build() {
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
