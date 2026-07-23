// SPDX-License-Identifier: Apache-2.0
package com.swirlds.logging.api.extensions.handler;

import com.swirlds.config.api.Configuration;
import com.swirlds.logging.api.Level;
import com.swirlds.logging.api.Marker;
import com.swirlds.logging.api.extensions.event.LogEvent;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;

/**
 * A log handler that handles log events. A log handler can be used to write log events to a file, send them to a remote
 * server, or do any other kind of processing. A log handler is created by a {@link LogHandlerFactory} that use the Java
 * SPI.
 *
 * @see LogHandlerFactory
 */
public interface LogHandler {

    String PROPERTY_HANDLER = "logging.handler.%s";

    String PROPERTY_HANDLER_ENABLED = PROPERTY_HANDLER + ".enabled";

    @NonNull
    default String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean isActive() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void stopAndFinalize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void flush() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void update(@NonNull final Configuration configuration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the consumer is enabled for the given name and level.
     *
     * @param name  the name
     * @param level the level
     * @return true if the consumer is enabled, false otherwise
     */
    boolean isEnabled(@NonNull String name, @NonNull Level level, @Nullable Marker marker);

    /**
     * Makes this Handler process the Event.
     * @param event the event to handle
     */
    void handle(@NonNull LogEvent event);
}
