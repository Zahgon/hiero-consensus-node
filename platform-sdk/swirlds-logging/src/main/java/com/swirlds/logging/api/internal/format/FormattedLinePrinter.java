// SPDX-License-Identifier: Apache-2.0
package com.swirlds.logging.api.internal.format;

import com.swirlds.config.api.Configuration;
import com.swirlds.logging.api.Level;
import com.swirlds.logging.api.Marker;
import com.swirlds.logging.api.extensions.emergency.EmergencyLogger;
import com.swirlds.logging.api.extensions.emergency.EmergencyLoggerProvider;
import com.swirlds.logging.api.extensions.event.LogEvent;
import com.swirlds.logging.api.extensions.event.LogMessage;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Map;
import java.util.Objects;

/**
 * Formats a {@link LogEvent} as a {@link String} and prints it to a given {@link Appendable}
 */
public class FormattedLinePrinter {

    private static final String THREAD_SUFFIX = "UNDEFINED-THREAD";

    private static final String LOGGER_SUFFIX = "UNDEFINED-LOGGER";

    private static final String UNDEFINED_MESSAGE = "UNDEFINED-MESSAGE";

    /**
     * The emergency logger.
     */
    private static final EmergencyLogger EMERGENCY_LOGGER = EmergencyLoggerProvider.getEmergencyLogger();

    private static final String LINE_SEPARATOR = System.lineSeparator();

    /**
     * Defines whether timestamps should be formatted as string or raw epoc values.
     */
    private final boolean formatTimestamp;

    /**
     * Creates a format
     *
     * @param formatTimestamp if true, timestamps will be converted to a human-readable format defined by
     *                        {@link TimestampPrinter}
     */
    public FormattedLinePrinter(boolean formatTimestamp) {
        this.formatTimestamp = formatTimestamp;
    }

    public void print(@NonNull final StringBuilder appendable, @NonNull final LogEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static FormattedLinePrinter createForHandler(@NonNull final String handlerName, @NonNull final Configuration configuration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
