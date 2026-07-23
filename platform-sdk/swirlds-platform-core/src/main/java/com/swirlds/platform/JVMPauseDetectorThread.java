// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform;

import static com.swirlds.base.units.UnitConstants.MILLISECONDS_TO_NANOSECONDS;
import java.util.concurrent.TimeUnit;

/**
 * For detecting JVM pause
 * Originally written by Gil Tene of Azul Systems
 * source: https://github.com/clojure-goes-fast/jvm-hiccup-meter/blob/master/src/jvm_hiccup_meter/MeterThread.java
 */
public class JVMPauseDetectorThread extends Thread {

    private static final boolean ALLOCATE_OBJECTS = true;

    // public volatile to make sure allocs are not optimized away
    public volatile Long lastSleepTimeObj;

    private final JvmPauseCallback callback;

    private final int sleepMs;

    private volatile boolean doRun = true;

    public JVMPauseDetectorThread(final JvmPauseCallback callback, final int sleepMs) {
        super("jvm-pause-detector-thread");
        this.callback = callback;
        this.sleepMs = sleepMs;
        setDaemon(true);
    }

    public void run() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void terminate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @FunctionalInterface
    public interface JvmPauseCallback {

        /**
         * A callback to report pause information
         *
         * @param totalPauseMs
         * 		the total pause time in milliseconds
         * @param allocationPauseMs
         * 		the allocation pause time in milliseconds
         */
        void pauseInfo(long totalPauseMs, long allocationPauseMs);
    }
}
