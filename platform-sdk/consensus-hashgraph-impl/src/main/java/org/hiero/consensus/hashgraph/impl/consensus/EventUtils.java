// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.hashgraph.impl.consensus;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.time.Instant;
import org.hiero.consensus.model.event.PlatformEvent;

/**
 * Utility methods for events.
 */
public final class EventUtils {

    /**
     * Hidden constructor.
     */
    private EventUtils() {
    }

    @NonNull
    public static Instant getLastTransTime(@NonNull final PlatformEvent event, final long transactionOffsetNanos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
