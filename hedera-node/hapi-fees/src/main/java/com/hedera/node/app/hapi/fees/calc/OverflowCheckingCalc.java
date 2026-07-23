// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.fees.calc;

import static com.hedera.node.app.hapi.fees.usage.SingletonEstimatorUtils.ESTIMATOR_UTILS;
import static com.hedera.node.app.hapi.utils.CommonUtils.productWouldOverflow;
import static com.hedera.node.app.hapi.utils.fee.FeeBuilder.FEE_DIVISOR_FACTOR;
import com.hedera.node.app.hapi.fees.usage.state.UsageAccumulator;
import com.hedera.node.app.hapi.utils.fee.FeeBuilder;
import com.hedera.node.app.hapi.utils.fee.FeeObject;
import com.hederahashgraph.api.proto.java.ExchangeRate;
import com.hederahashgraph.api.proto.java.FeeComponents;
import com.hederahashgraph.api.proto.java.FeeData;
import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * A specialized fee calculator that throws an exception if any step of the fee calculation
 * overflows.
 *
 * <p>(Because all prices and usage estimates are known to be non-negative, checking for an overflow
 * means just checking for a number less than zero.)
 */
@Singleton
public final class OverflowCheckingCalc {

    private static final String OVERFLOW_ERROR = "A fee calculation step overflowed; " + "the operation cannot be priced, and therefore cannot be performed";

    @Inject
    public OverflowCheckingCalc() {
        /* No-op */
    }

    public FeeObject fees(final UsageAccumulator usage, final FeeData prices, final ExchangeRate rate, final long multiplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long tinycentsToTinybars(final long amount, final ExchangeRate rate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private long networkFeeInTinycents(final UsageAccumulator usage, final FeeComponents networkPrices) {
        final var nominal = safeAccumulateThree(networkPrices.getConstant(), usage.getUniversalBpt() * networkPrices.getBpt(), usage.getNetworkVpt() * networkPrices.getVpt(), usage.getNetworkRbh() * networkPrices.getRbh());
        return constrainedTinycentFee(nominal, networkPrices.getMin(), networkPrices.getMax());
    }

    private long nodeFeeInTinycents(final UsageAccumulator usage, final FeeComponents nodePrices) {
        final var nominal = safeAccumulateFour(nodePrices.getConstant(), usage.getUniversalBpt() * nodePrices.getBpt(), usage.getNodeBpr() * nodePrices.getBpr(), usage.getNodeSbpr() * nodePrices.getSbpr(), usage.getNodeVpt() * nodePrices.getVpt());
        return constrainedTinycentFee(nominal, nodePrices.getMin(), nodePrices.getMax());
    }

    private long serviceFeeInTinycents(final UsageAccumulator usage, final FeeComponents servicePrices) {
        final long nominal = safeAccumulateThree(servicePrices.getConstant(), usage.getServiceRbh() * servicePrices.getRbh(), usage.getServiceSbh() * servicePrices.getSbh(), usage.getServiceGas() * servicePrices.getGas());
        return constrainedTinycentFee(nominal, servicePrices.getMin(), servicePrices.getMax());
    }

    /* Prices in file 0.0.111 are actually set in units of 1/1000th of a tinycent,
     * so here we constrain the nominal price by the max/min and then divide by
     * 1000 (the value of FEE_DIVISOR_FACTOR). */
    private long constrainedTinycentFee(long nominal, final long min, final long max) {
        if (nominal < min) {
            nominal = min;
        } else if (nominal > max) {
            nominal = max;
        }
        return ESTIMATOR_UTILS.nonDegenerateDiv(nominal, FEE_DIVISOR_FACTOR);
    }

    /* These verbose accumulators signatures are to avoid any performance hit from varargs */
    long safeAccumulateFour(final long base, final long a, final long b, final long c, final long d) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    long safeAccumulateThree(final long base, final long a, final long b, final long c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    long safeAccumulateTwo(long base, final long a, final long b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
