// SPDX-License-Identifier: Apache-2.0
package com.swirlds.logging.api.internal;

import com.swirlds.base.internal.BaseExecutorFactory;
import com.swirlds.config.api.Configuration;
import com.swirlds.config.extensions.ConfigUtils;
import com.swirlds.logging.api.Level;
import com.swirlds.logging.api.Marker;
import com.swirlds.logging.api.extensions.emergency.EmergencyLogger;
import com.swirlds.logging.api.extensions.emergency.EmergencyLoggerProvider;
import com.swirlds.logging.api.extensions.event.LogEvent;
import com.swirlds.logging.api.extensions.event.LogEventConsumer;
import com.swirlds.logging.api.extensions.event.LogEventFactory;
import com.swirlds.logging.api.extensions.handler.LogHandler;
import com.swirlds.logging.api.extensions.handler.LogHandlerFactory;
import com.swirlds.logging.api.extensions.provider.LogProvider;
import com.swirlds.logging.api.extensions.provider.LogProviderFactory;
import com.swirlds.logging.api.internal.event.SimpleLogEventFactory;
import com.swirlds.logging.api.internal.level.HandlerLoggingLevelConfig;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.ServiceLoader;
import java.util.ServiceLoader.Provider;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * The implementation of the logging system.
 */
public class LoggingSystem implements LogEventConsumer {

    private static final int FLUSH_FREQUENCY = 1000;

    private static final String LOGGING_HANDLER_PREFIX = "logging.handler.";

    private static final int LOGGING_HANDLER_PREFIX_LENGTH = LOGGING_HANDLER_PREFIX.length();

    private static final String LOGGING_HANDLER_TYPE = LOGGING_HANDLER_PREFIX + "%s.type";

    /**
     * The emergency logger that is used to log errors that occur during the logging process.
     */
    private static final EmergencyLogger EMERGENCY_LOGGER = EmergencyLoggerProvider.getEmergencyLogger();

    /**
     * The name of the root logger.
     */
    public static final String ROOT_LOGGER_NAME = "";

    /**
     * The Configuration object
     */
    private volatile Configuration configuration;

    /**
     * The handlers of the logging system.
     */
    private final List<LogHandler> handlers;

    /**
     * The already created loggers of the logging system.
     */
    private final Map<String, LoggerImpl> loggers;

    /**
     * The level configuration of the logging system that checks if a specific logger is enabled for a specific level.
     */
    private final AtomicReference<HandlerLoggingLevelConfig> levelConfig;

    /**
     * The factory that is used to create log events.
     */
    private final LogEventFactory logEventFactory = new SimpleLogEventFactory();

    /**
     * Creates a new logging system.
     *
     * @param configuration the configuration of the logging system
     */
    public LoggingSystem(@NonNull final Configuration configuration) {
        this.configuration = Objects.requireNonNull(configuration, "configuration must not be null");
        this.handlers = new CopyOnWriteArrayList<>();
        this.loggers = new ConcurrentHashMap<>();
        this.levelConfig = new AtomicReference<>(HandlerLoggingLevelConfig.create(configuration, null));
        // makes sure all things get to disk
        Runtime.getRuntime().addShutdownHook(new Thread(this::stopAndFinalize));
        // Add a forced flush for the handlers at regular cadence
        BaseExecutorFactory.getInstance().scheduleAtFixedRate(this::flushHandlers, FLUSH_FREQUENCY, FLUSH_FREQUENCY, TimeUnit.MILLISECONDS);
    }

    /**
     * Flush all active handlers.
     * Logs to the {@code EMERGENCY_LOGGER} in case of error
     */
    private void flushHandlers() {
        handlers.forEach(h -> {
            try {
                if (h.isActive()) {
                    h.flush();
                }
            } catch (Exception e) {
                EMERGENCY_LOGGER.log(Level.WARN, "Unexpected error flushing " + h.getName(), e);
            }
        });
    }

    public synchronized void update(@NonNull final Configuration configuration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addHandler(@NonNull final LogHandler handler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeHandler(@NonNull final LogHandler handler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public LoggerImpl getLogger(@NonNull final String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEnabled(@NonNull final String name, @NonNull final Level level, @Nullable final Marker marker) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void accept(@NonNull final LogEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void installProviders() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void installHandlers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void stopAndFinalize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public LogEventFactory getLogEventFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public List<LogHandler> getHandlers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
