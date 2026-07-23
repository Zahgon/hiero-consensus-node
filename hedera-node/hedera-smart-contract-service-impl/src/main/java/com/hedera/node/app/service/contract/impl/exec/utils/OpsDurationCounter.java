// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.utils;

import com.hedera.node.app.service.contract.impl.hevm.OpsDurationSchedule;
import java.util.Objects;

/**
 * A helper utility that keeps track of the ops duration throttle
 * throughout the execution of a single EVM transaction.
 */
public final class OpsDurationCounter {

    private final OpsDurationSchedule schedule;

    private long opsDurationUnitsConsumed;

    public static OpsDurationCounter disabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static OpsDurationCounter withSchedule(final OpsDurationSchedule schedule) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private OpsDurationCounter(final OpsDurationSchedule schedule) {
        this.schedule = schedule;
        this.opsDurationUnitsConsumed = 0L;
    }

    public void recordOpsDurationUnitsConsumed(final long opsDurationUnitsToConsume) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public OpsDurationSchedule schedule() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long opsDurationUnitsConsumed() {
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
}
