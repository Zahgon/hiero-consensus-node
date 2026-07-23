// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.utils.sysfiles.domain.throttling;

import com.hederahashgraph.api.proto.java.HederaFunctionality;
import java.util.ArrayList;
import java.util.List;

public class ThrottleDefinitions {

    private List<ThrottleBucket<HederaFunctionality>> buckets = new ArrayList<>();

    public List<ThrottleBucket<HederaFunctionality>> getBuckets() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBuckets(List<ThrottleBucket<HederaFunctionality>> buckets) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ThrottleDefinitions fromProto(com.hederahashgraph.api.proto.java.ThrottleDefinitions defs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public com.hederahashgraph.api.proto.java.ThrottleDefinitions toProto() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
