// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.spi.fees.util;

import static com.hedera.node.app.hapi.utils.CommonUtils.productWouldOverflow;
import com.hedera.node.app.hapi.utils.fee.FeeBuilder;
import com.hedera.node.app.spi.fees.Fees;
import com.hederahashgraph.api.proto.java.ExchangeRate;
import org.hiero.hapi.fees.FeeResult;

/**
 * Utility class for converting between different fee representations.
 * Provides methods to convert fees between `FeeResult` and `Fees` objects,
 * as well as utility methods for handling tinycents to tinybars conversions.
 */
public class FeeUtils {

    private FeeUtils() {
        // util class
    }

    public static Fees feeResultToFees(FeeResult feeResult, ExchangeRate rate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long tinycentsToTinybars(final long amount, final ExchangeRate rate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
