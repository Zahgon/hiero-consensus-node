// SPDX-License-Identifier: Apache-2.0
package com.swirlds.base.time;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/**
 * A simple stop watch that can be used to measure elapsed time.
 */
public class StopWatch {

    private final Time time;

    private long startTime;

    private long endTime;

    private boolean running;

    private boolean suspended;

    /**
     * Creates a new StopWatch.
     */
    public StopWatch() {
        this(Time.getCurrent());
    }

    /**
     * Creates a new StopWatch.
     *
     * @param time the time to use to be able to mock time
     */
    public StopWatch(@NonNull final Time time) {
        this.time = Objects.requireNonNull(time);
        this.running = false;
        this.suspended = false;
    }

    public void start() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void stop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void suspend() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void resume() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getElapsedTimeNano() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isRunning() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSuspended() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isStopped() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void reset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getTime(@NonNull final TimeUnit unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
