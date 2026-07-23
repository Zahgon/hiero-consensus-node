// SPDX-License-Identifier: Apache-2.0
package com.swirlds.logging.log4j.factory;

import com.swirlds.logging.api.Level;
import com.swirlds.logging.api.Loggers;
import com.swirlds.logging.api.extensions.emergency.EmergencyLogger;
import com.swirlds.logging.api.extensions.emergency.EmergencyLoggerProvider;
import com.swirlds.logging.api.extensions.event.LogEventConsumer;
import com.swirlds.logging.api.extensions.event.LogEventFactory;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.concurrent.atomic.AtomicBoolean;
import org.apache.logging.log4j.message.MessageFactory;
import org.apache.logging.log4j.spi.ExtendedLogger;
import org.apache.logging.log4j.spi.LoggerContext;
import org.apache.logging.log4j.spi.LoggerRegistry;

/**
 * Implementation of Log4j {@link LoggerContext} SPI.
 * This is a factory to produce {@link BaseLogger} instances.
 * <p>
 * This implementation is inspired by {@code org.apache.logging.log4j.tojul.JULLoggerContext}.
 */
public class BaseLoggerContext implements LoggerContext {

    /**
     * The log event factory to create log events.
     * This is set by the swirlds-logging API.
     */
    private static volatile LogEventFactory logEventFactory;

    /**
     * The log event consumer to consume log events.
     * This is set by the swirlds-logging API.
     */
    private static volatile LogEventConsumer logEventConsumer;

    /**
     * The swirlds emergency logger.
     */
    private static final EmergencyLogger EMERGENCY_LOGGER = EmergencyLoggerProvider.getEmergencyLogger();

    /**
     * A flag to ensure that the initialisation error is only printed once.
     */
    private final AtomicBoolean initialisationErrorPrinted = new AtomicBoolean(false);

    /**
     * The logger registry to store the loggers.
     */
    private static LoggerRegistry<BaseLogger> loggerRegistry = new LoggerRegistry<>();

    @Override
    @Nullable
    public Object getExternalContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public ExtendedLogger getLogger(@NonNull final String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public ExtendedLogger getLogger(@NonNull final String name, @Nullable final MessageFactory messageFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasLogger(@NonNull final String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasLogger(@NonNull final String name, final MessageFactory messageFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasLogger(@NonNull final String name, @Nullable final Class<? extends MessageFactory> messageFactoryClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void initBaseLogging(@NonNull final LogEventFactory logEventFactory, @NonNull final LogEventConsumer logEventConsumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
