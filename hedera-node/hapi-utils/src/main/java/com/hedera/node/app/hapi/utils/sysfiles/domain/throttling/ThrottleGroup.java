// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.utils.sysfiles.domain.throttling;

import java.util.ArrayList;
import java.util.List;

public class ThrottleGroup<E extends Enum<E>> {

    private int opsPerSec;

    private long milliOpsPerSec;

    private List<E> operations = new ArrayList<>();

    public ThrottleGroup() {
        // Needed by Jackson
    }

    public ThrottleGroup(final long milliOpsPerSec, final List<E> operations) {
        this.milliOpsPerSec = milliOpsPerSec;
        this.operations = operations;
    }

    public void setMilliOpsPerSec(long milliOpsPerSec) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getOpsPerSec() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOpsPerSec(int opsPerSec) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<E> getOperations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOperations(List<E> operations) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getMilliOpsPerSec() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long impliedMilliOpsPerSec() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
