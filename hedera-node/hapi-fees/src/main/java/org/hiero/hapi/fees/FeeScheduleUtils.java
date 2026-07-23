// SPDX-License-Identifier: Apache-2.0
package org.hiero.hapi.fees;

import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.HederaFunctionality;
import java.util.HashSet;
import java.util.Set;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.hapi.support.fees.Extra;
import org.hiero.hapi.support.fees.ExtraFeeDefinition;
import org.hiero.hapi.support.fees.ExtraFeeReference;
import org.hiero.hapi.support.fees.FeeSchedule;
import org.hiero.hapi.support.fees.ServiceFeeDefinition;
import org.hiero.hapi.support.fees.ServiceFeeSchedule;

/**
 * Static utility functions to make it easier to create and access
 * the Fee Schedule protobuf objects.
 */
public class FeeScheduleUtils {

    private static final Logger logger = LogManager.getLogger(FeeScheduleUtils.class);

    public static ExtraFeeDefinition makeExtraDef(Extra extra, long fee) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ExtraFeeReference makeExtraIncluded(Extra extra, int included) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ServiceFeeDefinition makeServiceFee(HederaFunctionality name, long baseFee, ExtraFeeReference... reference) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ServiceFeeSchedule makeService(String name, ServiceFeeDefinition... services) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // TODO: Probably store all these in a map once when feeSchedule is updated. So, we don't need to iterate everytime
    public static ExtraFeeDefinition lookupExtraFee(FeeSchedule feeSchedule, Extra ref) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Lookup a service fee
     */
    // TODO: Probably store all these in a map once when feeSchedule is updated. So, we don't need to iterate everytime
    public static ServiceFeeDefinition lookupServiceFee(FeeSchedule feeSchedule, HederaFunctionality api) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isValid(FeeSchedule feeSchedule) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
