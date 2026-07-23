// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.spi.fees;

import static java.util.Objects.requireNonNull;
import static org.hiero.hapi.fees.HighVolumePricingCalculator.DEFAULT_HIGH_VOLUME_MULTIPLIER;
import com.hederahashgraph.api.proto.java.FeeComponents;
import com.hederahashgraph.api.proto.java.FeeData;
import edu.umd.cs.findbugs.annotations.NonNull;

/**
 * Represents the combination of node, network, and service fees.
 *
 * <p>NOTE: This is functionality equivalent to the "FeeObject" object defined in the hapi-utils module. That object
 * should be deprecated and removed as part of the rewrite of fees, post the modularized release. At that time, this
 * object will be used instead of "FeeObject".
 *
 * @param nodeFee The fee to be paid to the node that submitted the transaction to the network, or that handled the
 *                query. This must be non-negative. The sum of node, network, and service fees must be less than
 *                {@link Long#MAX_VALUE}.
 * @param networkFee The portion of the fee paid to all nodes for having handled consensus and gossiping of the
 *                   transaction. This must be non-negative. The sum of node, network, and service fees must be less
 *                   than {@link Long#MAX_VALUE}.
 * @param serviceFee The portion of the fee covering storage and other costs related to execution of the transaction.
 *                   This must be non-negative. The sum of node, network, and service fees must be less than
 *                   {@link Long#MAX_VALUE}.
 */
public record Fees(long nodeFee, long networkFee, long serviceFee, long highVolumeMultiplier) {

    /**
     * A constant representing zero fees.
     */
    public static final Fees FREE = new Fees(0, 0, 0, DEFAULT_HIGH_VOLUME_MULTIPLIER);

    /**
     * A constant representing fees of 1 constant resource usage for each of the node, network, and service components.
     * This is useful when a fee is required, but the entity is not present in state to determine the actual fee.
     */
    public static final FeeData CONSTANT_FEE_DATA = FeeData.newBuilder().setNodedata(FeeComponents.newBuilder().setConstant(1).build()).setNetworkdata(FeeComponents.newBuilder().setConstant(1).build()).setServicedata(FeeComponents.newBuilder().setConstant(1).build()).build();

    public Fees {
        // Validate the fee components are never negative.
        if (nodeFee < 0)
            throw new IllegalArgumentException("Node fees must be non-negative");
        if (networkFee < 0)
            throw new IllegalArgumentException("Network fees must be non-negative");
        if (serviceFee < 0)
            throw new IllegalArgumentException("Service fees must be non-negative");
    }

    /**
     * Creates fees with a default high-volume multiplier of {@code HIGH_VOLUME_MULTIPLIER_SCALE}.
     *
     * @param nodeFee the node fee in tinybars
     * @param networkFee the network fee in tinybars
     * @param serviceFee the service fee in tinybars
     */
    public Fees(final long nodeFee, final long networkFee, final long serviceFee) {
        this(nodeFee, networkFee, serviceFee, DEFAULT_HIGH_VOLUME_MULTIPLIER);
    }

    public boolean nothingToCharge() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Fees withoutServiceComponent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Fees withChargedNodeComponent(final long fee) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Fees onlyServiceComponent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long totalFee() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long totalWithoutServiceFee() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long totalWithoutNodeFee() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Builder copyBuilder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Fees plus(@NonNull final Fees fees) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long highVolumeMultiplier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A builder for {@link Fees} objects.
     */
    public static final class Builder {

        private long nodeFee;

        private long networkFee;

        private long serviceFee;

        private long highVolumeMultiplier = DEFAULT_HIGH_VOLUME_MULTIPLIER;

        public Builder nodeFee(long nodeFee) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder networkFee(long networkFee) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder serviceFee(long serviceFee) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addServiceFee(final long fees) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder highVolumeMultiplier(long highVolumeMultiplier) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Fees build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
