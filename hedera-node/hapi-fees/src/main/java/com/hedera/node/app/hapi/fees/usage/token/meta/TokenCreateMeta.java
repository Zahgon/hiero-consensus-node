// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.fees.usage.token.meta;

import com.google.common.base.MoreObjects;
import com.hederahashgraph.api.proto.java.SubType;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;

public class TokenCreateMeta {

    private final int baseSize;

    private final long lifeTime;

    private final int customFeeScheduleSize;

    private final int fungibleNumTransfers;

    private final int nftsTransfers;

    private final int numTokens;

    private final long networkRecordRb;

    private final SubType subType;

    private TokenCreateMeta(final Builder builder) {
        this.lifeTime = builder.lifeTime;
        this.subType = builder.subType;
        this.baseSize = builder.baseSize;
        this.customFeeScheduleSize = builder.customFeeScheduleSize;
        this.fungibleNumTransfers = builder.fungibleNumTransfers;
        this.numTokens = builder.numTokens;
        this.networkRecordRb = builder.networkRecordRb;
        this.nftsTransfers = builder.nftsTransfers;
    }

    public int getBaseSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getCustomFeeScheduleSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getLifeTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getNftsTransfers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getFungibleNumTransfers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getNumTokens() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getNetworkRecordRb() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SubType getSubType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Builder {

        private int baseSize;

        private long lifeTime;

        private int customFeeScheduleSize;

        private int fungibleNumTransfers;

        private int nftsTransfers;

        private int numTokens;

        private long networkRecordRb;

        private SubType subType;

        public Builder() {
            // empty here on purpose.
        }

        public Builder baseSize(final int baseSize) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder lifeTime(final long lifeTime) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder customFeeScheleSize(final int feeScheduleSize) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder fungibleNumTransfers(final int fungibleNumTransfers) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder nftsTranfers(final int nftsTransfers) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder numTokens(final int numTokens) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder networkRecordRb(final int networkRecordRb) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder subType(final SubType subType) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public TokenCreateMeta build() {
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
