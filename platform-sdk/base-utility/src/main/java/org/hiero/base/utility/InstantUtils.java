// SPDX-License-Identifier: Apache-2.0
package org.hiero.base.utility;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.time.Instant;

public class InstantUtils {

    public static final long MICROS_IN_SECOND = 1_000_000L;

    public static final long NANOS_IN_MICRO = 1_000L;

    private InstantUtils() {
        // Utility class
    }

    public static long instantToMicros(@NonNull final Instant instant) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static Instant microsToInstant(final long micros) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
