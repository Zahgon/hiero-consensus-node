// SPDX-License-Identifier: Apache-2.0
package com.swirlds.logging.api.internal;

import com.swirlds.logging.api.Level;
import com.swirlds.logging.api.Logger;
import com.swirlds.logging.api.Marker;
import com.swirlds.logging.api.extensions.emergency.EmergencyLogger;
import com.swirlds.logging.api.extensions.emergency.EmergencyLoggerProvider;
import com.swirlds.logging.api.extensions.event.LogEvent;
import com.swirlds.logging.api.extensions.event.LogEventConsumer;
import com.swirlds.logging.api.extensions.event.LogEventFactory;
import com.swirlds.logging.api.extensions.event.LogMessage;
import com.swirlds.logging.api.internal.event.ParameterizedLogMessage;
import com.swirlds.logging.api.internal.event.SimpleLogMessage;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * The implementation of the logger.
 */
public class LoggerImpl implements Logger {

    /**
     * The emergency logger that is used to log errors that occur during the logging process.
     */
    private static final EmergencyLogger EMERGENCY_LOGGER = EmergencyLoggerProvider.getEmergencyLogger();

    /**
     * The name of the logger.
     */
    private final String name;

    /**
     * The marker of the logger.
     */
    private final Marker marker;

    /**
     * The context of the logger.
     */
    private final Map<String, String> context;

    /**
     * The consumer that is used to consume the log events.
     */
    private final LogEventConsumer logEventConsumer;

    /**
     * The factory that is used to create the log events.
     */
    private final LogEventFactory logEventFactory;

    /**
     * Creates a new instance of the logger.
     *
     * @param name             the name of the logger
     * @param marker           the initial marker of the logger (if present)
     * @param context          the initial context of the logger
     * @param logEventConsumer the consumer that is used to consume the log events
     * @throws NullPointerException if the logEventFactory logEventConsumer or name is null.
     */
    protected LoggerImpl(@NonNull final String name, @Nullable final Marker marker, @Nullable final Map<String, String> context, @NonNull final LogEventFactory logEventFactory, @NonNull final LogEventConsumer logEventConsumer) {
        this.name = Objects.requireNonNull(name, // Callers of this method need to make sure this is never possible
        "name must not be null");
        this.marker = marker;
        this.context = (context == null) ? Collections.emptyMap() : Collections.unmodifiableMap(context);
        this.logEventFactory = Objects.requireNonNull(logEventFactory, "logEventFactory must not be null");
        this.logEventConsumer = Objects.requireNonNull(logEventConsumer, "logEventConsumer must not be null");
    }

    /**
     * Creates a new instance of the logger.
     *
     * @param name             the name of the logger
     * @param logEventConsumer the consumer that is used to consume the log events
     * @throws NullPointerException if the logEventConsumer is null. For all other use cases fallbacks are implemented
     */
    public LoggerImpl(@NonNull final String name, @NonNull final LogEventFactory logEventFactory, @NonNull final LogEventConsumer logEventConsumer) {
        this(name, null, Map.of(), logEventFactory, logEventConsumer);
    }

    @NonNull
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void log(@NonNull final Level level, @NonNull final String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void log(@NonNull final Level level, @NonNull final String message, @Nullable final Throwable throwable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void log(@NonNull final Level level, @NonNull final String message, @Nullable final Object... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void log(@NonNull final Level level, @NonNull final String message, @Nullable final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void log(@NonNull final Level level, @NonNull final String message, @Nullable final Object arg1, @Nullable final Object arg2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void log(@NonNull final Level level, @NonNull final String message, @Nullable final Throwable throwable, @Nullable final Object... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void log(@NonNull final Level level, @NonNull final String message, @Nullable final Throwable throwable, @Nullable final Object arg1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void log(@NonNull final Level level, @NonNull final String message, @Nullable final Throwable throwable, @Nullable final Object arg1, @Nullable final Object arg2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public Logger withMarker(@NonNull final String markerName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public Logger withContext(@NonNull final String key, @Nullable final String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public Logger withContext(@NonNull final String key, @Nullable final String... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isEnabled(@NonNull final Level level) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    protected Logger withMarkerAndContext(@Nullable final Marker marker, @NonNull final Map<String, String> context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void logImpl(@NonNull final Level level, @NonNull final LogMessage message, @Nullable final Throwable throwable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
