// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.fees.usage.crypto;

import static com.hedera.node.app.hapi.utils.fee.FeeBuilder.BASIC_ENTITY_ID_SIZE;
import static com.hedera.node.app.hapi.utils.fee.FeeBuilder.INT_SIZE;
import static com.hedera.node.app.hapi.utils.fee.FeeBuilder.LONG_SIZE;
import static com.hedera.node.app.hapi.utils.fee.FeeBuilder.getAccountKeyStorageSize;
import com.google.common.base.MoreObjects;
import com.hederahashgraph.api.proto.java.CryptoUpdateTransactionBody;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;

public class CryptoUpdateMeta {

    private final long keyBytesUsed;

    private final long msgBytesUsed;

    private final long memoSize;

    private final long effectiveNow;

    private final long expiry;

    private final boolean hasProxy;

    private final int maxAutomaticAssociations;

    private final boolean hasMaxAutomaticAssociations;

    private final int numHookCreations;

    private final int numHookDeletions;

    public CryptoUpdateMeta(Builder builder) {
        keyBytesUsed = builder.keyBytesUsed;
        msgBytesUsed = builder.msgBytesUsed;
        memoSize = builder.memoSize;
        effectiveNow = builder.effectiveNow;
        expiry = builder.expiry;
        hasProxy = builder.hasProxy;
        maxAutomaticAssociations = builder.maxAutomaticAssociations;
        hasMaxAutomaticAssociations = builder.hasMaxAutomaticAssociations;
        numHookCreations = builder.numHookCreations;
        numHookDeletions = builder.numHookDeletions;
    }

    public CryptoUpdateMeta(CryptoUpdateTransactionBody cryptoUpdateTxnBody, long transactionValidStartSecs) {
        keyBytesUsed = cryptoUpdateTxnBody.hasKey() ? getAccountKeyStorageSize(cryptoUpdateTxnBody.getKey()) : 0;
        msgBytesUsed = bytesUsedInTxn(cryptoUpdateTxnBody) + keyBytesUsed;
        memoSize = cryptoUpdateTxnBody.hasMemo() ? cryptoUpdateTxnBody.getMemo().getValueBytes().size() : 0;
        effectiveNow = transactionValidStartSecs;
        expiry = cryptoUpdateTxnBody.getExpirationTime().getSeconds();
        hasProxy = cryptoUpdateTxnBody.hasProxyAccountID();
        hasMaxAutomaticAssociations = cryptoUpdateTxnBody.hasMaxAutomaticTokenAssociations();
        maxAutomaticAssociations = cryptoUpdateTxnBody.getMaxAutomaticTokenAssociations().getValue();
        numHookCreations = cryptoUpdateTxnBody.getHookCreationDetailsCount();
        numHookDeletions = cryptoUpdateTxnBody.getHookIdsToDeleteCount();
    }

    public long getMsgBytesUsed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getKeyBytesUsed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getMemoSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getEffectiveNow() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getExpiry() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasProxy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMaxAutomaticAssociations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasMaxAutomaticAssociations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getNumHookCreations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getNumHookDeletions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private int bytesUsedInTxn(CryptoUpdateTransactionBody op) {
        return BASIC_ENTITY_ID_SIZE + op.getMemo().getValueBytes().size() + (op.hasExpirationTime() ? LONG_SIZE : 0) + (op.hasAutoRenewPeriod() ? LONG_SIZE : 0) + (op.hasProxyAccountID() ? BASIC_ENTITY_ID_SIZE : 0) + (op.hasMaxAutomaticTokenAssociations() ? INT_SIZE : 0);
    }

    public static class Builder {

        private long keyBytesUsed;

        private long msgBytesUsed;

        private long memoSize;

        private long effectiveNow;

        private long expiry;

        private boolean hasProxy;

        private int maxAutomaticAssociations;

        private boolean hasMaxAutomaticAssociations;

        private int numHookCreations;

        private int numHookDeletions;

        public Builder() {
            // empty here on purpose.
        }

        public CryptoUpdateMeta.Builder keyBytesUsed(long keyBytesUsed) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public CryptoUpdateMeta.Builder msgBytesUsed(long msgBytesUsed) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public CryptoUpdateMeta.Builder memoSize(long memoSize) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public CryptoUpdateMeta.Builder effectiveNow(long effectiveNow) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public CryptoUpdateMeta.Builder expiry(long expiry) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public CryptoUpdateMeta.Builder hasProxy(boolean hasProxy) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public CryptoUpdateMeta.Builder maxAutomaticAssociations(int maxAutomaticAssociations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public CryptoUpdateMeta.Builder hasMaxAutomaticAssociations(boolean hasMaxAutomaticAssociations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public CryptoUpdateMeta.Builder numHookCreations(int numHookCreations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public CryptoUpdateMeta.Builder numHookDeletions(int numHookDeletions) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public CryptoUpdateMeta build() {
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
