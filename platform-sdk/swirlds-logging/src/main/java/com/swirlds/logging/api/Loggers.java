// SPDX-License-Identifier: Apache-2.0
package com.swirlds.logging.api;

import com.swirlds.logging.api.extensions.emergency.EmergencyLogger;
import com.swirlds.logging.api.extensions.emergency.EmergencyLoggerProvider;
import com.swirlds.logging.api.internal.DefaultLoggingSystem;
import edu.umd.cs.findbugs.annotations.NonNull;

/**
 * This class provides access to the {@link Logger} instances. The class is the entry point to the logging system. It is
 * a factory for {@link Logger} instances. To not mix it up with other logger factories we decided to use Loggers as a
 * name that is not used in any other logging framework.
 */
public final class Loggers {

    /**
     * The emergency logger is used to log errors that occur in the logging system.
     */
    private static final EmergencyLogger EMERGENCY_LOGGER = EmergencyLoggerProvider.getEmergencyLogger();

    @NonNull
    public static Logger getLogger(@NonNull final String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static Logger getLogger(@NonNull final Class<?> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean init() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
