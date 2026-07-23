// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.utils.sysfiles.domain.throttling;

import com.google.common.base.MoreObjects;
import com.hedera.node.app.hapi.utils.sysfiles.ParsingUtils;

public record ScaleFactor(int numerator, int denominator) implements Comparable<ScaleFactor> {

    public static final ScaleFactor ONE_TO_ONE = new ScaleFactor(1, 1);

    public static ScaleFactor from(String literal) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int scaling(int nominalOps) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int asApproxCapacitySplit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int compareTo(final ScaleFactor that) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
