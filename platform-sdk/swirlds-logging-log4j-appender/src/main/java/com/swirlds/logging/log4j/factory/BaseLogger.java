// SPDX-License-Identifier: Apache-2.0
package com.swirlds.logging.log4j.factory;

import com.swirlds.logging.api.extensions.event.LogEvent;
import com.swirlds.logging.api.extensions.event.LogEventConsumer;
import com.swirlds.logging.api.extensions.event.LogEventFactory;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.io.Serial;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.LogBuilder;
import org.apache.logging.log4j.Marker;
import org.apache.logging.log4j.ThreadContext;
import org.apache.logging.log4j.message.Message;
import org.apache.logging.log4j.spi.AbstractLogger;

/**
 * Implementation of {@link org.apache.logging.log4j.Logger} that's backed by a {@link LogEventConsumer}.
 * <p>
 * This implementations translates Level and Marker to the base logging.
 * <p>
 * This implementation is inspired by {@code org.apache.logging.log4j.tojul.JULLogger}.
 */
public class BaseLogger extends AbstractLogger {

    /**
     * Serial version UID.
     */
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * The log event consumer to consume log events by the base logging.
     */
    private final LogEventConsumer logEventConsumer;

    /**
     * The log event factory to create log events for the base logging.
     */
    private final LogEventFactory logEventFactory;

    /**
     * Creates a new base logger.
     *
     * @param name the name of the logger
     * @param logEventConsumer the log event consumer
     * @param logEventFactory the log event factory
     */
    public BaseLogger(@Nullable final String name, @NonNull final LogEventConsumer logEventConsumer, @NonNull final LogEventFactory logEventFactory) {
        super(name);
        this.logEventConsumer = Objects.requireNonNull(logEventConsumer, "logEventConsumer is required");
        this.logEventFactory = Objects.requireNonNull(logEventFactory, "logEventFactory is required");
    }

    @Override
    @NonNull
    public Level getLevel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isEnabled(@NonNull final Level level, @Nullable final Marker marker, @Nullable final Message data, @Nullable final Throwable t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isEnabled(@NonNull final Level level, @Nullable final Marker marker, @Nullable final CharSequence data, @Nullable final Throwable t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isEnabled(@NonNull final Level level, @Nullable final Marker marker, @Nullable final Object data, @Nullable final Throwable t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isEnabled(@NonNull final Level level, @Nullable final Marker marker, @Nullable final String data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isEnabled(@NonNull final Level level, @Nullable final Marker marker, @Nullable final String data, @Nullable final Object... p1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isEnabled(@NonNull final Level level, @Nullable final Marker marker, @Nullable final String message, @Nullable final Object p0) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isEnabled(final Level level, @Nullable final Marker marker, @Nullable final String message, @Nullable final Object p0, @Nullable final Object p1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isEnabled(@NonNull final Level level, @Nullable final Marker marker, @Nullable final String message, @Nullable final Object p0, @Nullable final Object p1, @Nullable final Object p2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isEnabled(@NonNull final Level level, @Nullable final Marker marker, @Nullable final String message, @Nullable final Object p0, @Nullable final Object p1, @Nullable final Object p2, @Nullable final Object p3) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isEnabled(@NonNull final Level level, @Nullable final Marker marker, @Nullable final String message, @Nullable final Object p0, @Nullable final Object p1, @Nullable final Object p2, @Nullable final Object p3, @Nullable final Object p4) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isEnabled(@NonNull final Level level, @Nullable final Marker marker, @Nullable final String message, @Nullable final Object p0, @Nullable final Object p1, @Nullable final Object p2, @Nullable final Object p3, @Nullable final Object p4, @Nullable final Object p5) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isEnabled(@NonNull final Level level, @Nullable final Marker marker, @Nullable final String message, @Nullable final Object p0, @Nullable final Object p1, @Nullable final Object p2, @Nullable final Object p3, @Nullable final Object p4, @Nullable final Object p5, @Nullable final Object p6) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isEnabled(@NonNull final Level level, @Nullable final Marker marker, @Nullable final String message, @Nullable final Object p0, @Nullable final Object p1, @Nullable final Object p2, @Nullable final Object p3, @Nullable final Object p4, @Nullable final Object p5, @Nullable final Object p6, @Nullable final Object p7) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isEnabled(@NonNull final Level level, @Nullable final Marker marker, @Nullable final String message, @Nullable final Object p0, @Nullable final Object p1, @Nullable final Object p2, @Nullable final Object p3, @Nullable final Object p4, @Nullable final Object p5, @Nullable final Object p6, @Nullable final Object p7, @Nullable final Object p8) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isEnabled(@NonNull final Level level, @Nullable final Marker marker, @Nullable final String message, @Nullable final Object p0, @Nullable final Object p1, @Nullable final Object p2, @Nullable final Object p3, @Nullable final Object p4, @Nullable final Object p5, @Nullable final Object p6, @Nullable final Object p7, @Nullable final Object p8, @Nullable final Object p9) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isEnabled(@NonNull final Level level, @Nullable final Marker marker, final String data, final Throwable t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void logMessage(final String fqcn, final Level level, @Nullable final Marker marker, final Message message, final Throwable t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LogBuilder always() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LogBuilder atTrace() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LogBuilder atDebug() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LogBuilder atInfo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LogBuilder atWarn() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LogBuilder atError() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LogBuilder atFatal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LogBuilder atLevel(final Level level) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the logger is enabled for the given level and marker.
     *
     * @param level the level is required
     * @param marker the marker
     *
     * @return if the logger is enabled
     */
    private boolean isEnabledFor(@NonNull final Level level, @Nullable final Marker marker) {
        final com.swirlds.logging.api.Marker baseMarker = getMarker(marker);
        return logEventConsumer.isEnabled(getName(), convertLevel(level), baseMarker);
    }

    /**
     * Converts the log4j marker to the base logging marker.
     * If the marker is {@code null}, then {@code null} is returned. No marker is provided in the common case, small methods are optimized more effectively.
     *
     * @param marker the log4j marker
     *
     * @return the base logging marker
     */
    @Nullable
    private static com.swirlds.logging.api.Marker getMarker(@Nullable final Marker marker) {
        return marker == null ? null : convertMarker(marker);
    }

    /**
     * Converts the log4j marker to the base logging marker.
     *
     * @param marker the log4j marker
     *
     * @return the base logging marker
     */
    @NonNull
    private static com.swirlds.logging.api.Marker convertMarker(@NonNull final Marker marker) {
        if (marker.getParents() != null) {
            final List<Marker> parents = new ArrayList<>(List.of(marker.getParents()));
            final Marker parent = parents.getFirst();
            parents.removeFirst();
            return new com.swirlds.logging.api.Marker(marker.getName(), convertMarker(parent));
        }
        return new com.swirlds.logging.api.Marker(marker.getName(), null);
    }

    @NonNull
    public static com.swirlds.logging.api.Level convertLevel(@NonNull final Level level) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
