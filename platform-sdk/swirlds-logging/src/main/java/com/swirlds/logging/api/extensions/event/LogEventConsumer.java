// SPDX-License-Identifier: Apache-2.0
package com.swirlds.logging.api.extensions.event;

import com.swirlds.logging.api.Level;
import com.swirlds.logging.api.Marker;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;

/**
 * A consumer that consumes log events.
 */
public interface LogEventConsumer {

    default boolean isEnabled(@NonNull String name, @NonNull Level level, @Nullable Marker marker) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void accept(@NonNull LogEvent event);
}
