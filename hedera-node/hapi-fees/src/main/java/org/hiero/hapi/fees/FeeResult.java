// SPDX-License-Identifier: Apache-2.0
package org.hiero.hapi.fees;

import static com.hedera.node.app.hapi.utils.CommonUtils.clampedAdd;
import static com.hedera.node.app.hapi.utils.CommonUtils.clampedMultiply;
import static org.hiero.hapi.fees.HighVolumePricingCalculator.DEFAULT_HIGH_VOLUME_MULTIPLIER;
import java.util.ArrayList;
import java.util.List;

/**
 * The result of calculating a transaction fee. The fee
 * is composed of three sub-fees for the node, network, and service.
 * All values are in tinycents.
 */
public class FeeResult {

    private long serviceBase = 0;

    private final List<FeeDetail> serviceExtrasDetails = new ArrayList<>();

    private long serviceTotal = 0;

    private long nodeBase = 0;

    private final List<FeeDetail> nodeExtrasDetails = new ArrayList<>();

    private long nodeTotal = 0;

    private int networkMultiplier = 0;

    private long highVolumeMultiplier = DEFAULT_HIGH_VOLUME_MULTIPLIER;

    public FeeResult() {
    }

    public FeeResult(long serviceTotal, long nodeTotal, int networkMultiplier) {
        this.serviceTotal = serviceTotal;
        this.nodeTotal = nodeTotal;
        this.networkMultiplier = networkMultiplier;
        this.highVolumeMultiplier = DEFAULT_HIGH_VOLUME_MULTIPLIER;
    }

    public long getServiceTotalTinycents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setServiceBaseFeeTinycents(long cost) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getServiceBaseFeeTinycents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addServiceExtraFeeTinycents(String name, long unitCost, long used, long included) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void applyMultiplier(final long rawMultiplier, final long scale) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<FeeDetail> getServiceExtraDetails() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getNodeTotalTinycents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNodeBaseFeeTinycents(long cost) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getNodeBaseFeeTinycents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addNodeExtraFeeTinycents(String name, long unitCost, long used, long included) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<FeeDetail> getNodeExtraDetails() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNetworkMultiplier(int networkMultiplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getNetworkMultiplier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getNetworkTotalTinycents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getHighVolumeMultiplier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setHighVolumeMultiplier(final long highVolumeMultiplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void clearFees() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long totalTinycents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Scales the given amount by the given multiplier.
     */
    private static long scaleAmount(final long amount, final long rawMultiplier, final long scale) {
        return clampedMultiply(amount, rawMultiplier) / scale;
    }

    /**
     * Scales the per-unit cost of each fee detail by the given multiplier.
     */
    private static void scaleFeeDetails(final List<FeeDetail> details, final long rawMultiplier, final long scale) {
        if (details.isEmpty()) {
            return;
        }
        final var scaled = new ArrayList<FeeDetail>(details.size());
        for (final var detail : details) {
            scaled.add(new FeeDetail(detail.name(), scaleAmount(detail.perUnit(), rawMultiplier, scale), detail.used(), detail.included(), detail.charged()));
        }
        details.clear();
        details.addAll(scaled);
    }

    /**
     * Recomputes the totals based on the base fees and extra details.
     */
    private void recomputeTotals() {
        long serviceSum = serviceBase;
        for (final var detail : serviceExtrasDetails) {
            serviceSum = clampedAdd(serviceSum, clampedMultiply(detail.perUnit(), detail.charged()));
        }
        serviceTotal = serviceSum;
        long nodeSum = nodeBase;
        for (final var detail : nodeExtrasDetails) {
            nodeSum = clampedAdd(nodeSum, clampedMultiply(detail.perUnit(), detail.charged()));
        }
        nodeTotal = nodeSum;
    }

    /**
     * Details about a fee extra, including the name, per-unit cost, and how many were used and included.
     * @param charged how many of the extra were charged
     * @param included how many of the extra were included for free
     * @param name the name of this extra
     * @param perUnit the cost of a single extra in tiny cents.
     * @param used how many of the extra were used
     */
    public record FeeDetail(String name, long perUnit, long used, long included, long charged) {
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
