// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.utils.sysfiles.domain.throttling;

import static com.hedera.node.app.hapi.utils.CommonUtils.productWouldOverflow;
import com.hederahashgraph.api.proto.java.HederaFunctionality;

public class HapiThrottleUtils {

    public static ThrottleBucket<HederaFunctionality> hapiBucketFromProto(final com.hederahashgraph.api.proto.java.ThrottleBucket bucket) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static com.hederahashgraph.api.proto.java.ThrottleBucket hapiBucketToProto(final ThrottleBucket<HederaFunctionality> bucket) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ThrottleGroup<HederaFunctionality> hapiGroupFromProto(final com.hederahashgraph.api.proto.java.ThrottleGroup group) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static com.hederahashgraph.api.proto.java.ThrottleGroup hapiGroupToProto(final ThrottleGroup<HederaFunctionality> group) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long lcm(final long lhs, final long rhs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static long gcd(final long lhs, final long rhs) {
        return (lhs == 0) ? rhs : gcd(rhs % lhs, lhs);
    }

    private HapiThrottleUtils() {
        throw new UnsupportedOperationException("Utility Class");
    }
}
