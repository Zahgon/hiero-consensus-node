// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.health.clock;

import java.time.Instant;

/**
 * Checks the speed of the operating system's clock source
 */
public final class OSClockSourceSpeedCheck {

    private OSClockSourceSpeedCheck() {
    }

    public static Report execute() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Contains data about the speed of the OS clock source
     *
     * @param callsPerSec
     * 		the calls per second achieved
     */
    public record Report(long callsPerSec) {

        private static final String NAME = "Clock Source Speed Check";

        public static String name() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
