// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.config.types;

import com.hedera.node.app.hapi.utils.sysfiles.domain.throttling.ScaleFactor;
import java.util.Arrays;

public record UtilizationScaleFactors(int[] usagePercentTriggers, ScaleFactor[] scaleFactors) {

    public static UtilizationScaleFactors from(final String csv) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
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
