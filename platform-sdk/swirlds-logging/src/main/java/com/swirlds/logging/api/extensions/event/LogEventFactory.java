// SPDX-License-Identifier: Apache-2.0
package com.swirlds.logging.api.extensions.event;

import com.swirlds.logging.api.Level;
import com.swirlds.logging.api.Marker;
import com.swirlds.logging.api.internal.event.SimpleLogMessage;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.Map;

/**
 * A factory that creates {@link LogEvent}s.
 */
public interface LogEventFactory {

    /**
     * Creates a new log event.
     *
     * @param level      the log level
     * @param loggerName the name of the logger
     * @param threadName the name of the thread
     * @param timestamp  the timestamp
     * @param message    the log message
     * @param throwable  the throwable
     * @param marker     the marker
     * @param context    the context
     * @return the new log event
     */
    @NonNull
    LogEvent createLogEvent(@NonNull Level level, @NonNull String loggerName, @NonNull String threadName, long timestamp, @NonNull LogMessage message, @Nullable Throwable throwable, @Nullable Marker marker, @Nullable Map<String, String> context);

    @NonNull
    default LogEvent createLogEvent(@NonNull Level level, @NonNull String loggerName, @NonNull LogMessage message, @Nullable Throwable throwable, @Nullable Marker marker, @NonNull Map<String, String> context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    default LogEvent createLogEvent(@NonNull Level level, @NonNull String loggerName, @NonNull String threadName, long timestamp, @NonNull String message, @Nullable Throwable throwable, @Nullable Marker marker, @NonNull Map<String, String> context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    default LogEvent createLogEvent(@NonNull Level level, @NonNull String loggerName, @NonNull String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    default LogEvent createLogEvent(@NonNull Level level, @NonNull String loggerName, @NonNull String message, @Nullable Throwable throwable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
