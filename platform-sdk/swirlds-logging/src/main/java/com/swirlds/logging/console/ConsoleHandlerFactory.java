// SPDX-License-Identifier: Apache-2.0
package com.swirlds.logging.console;

import com.swirlds.config.api.Configuration;
import com.swirlds.logging.api.extensions.handler.LogHandler;
import com.swirlds.logging.api.extensions.handler.LogHandlerFactory;
import edu.umd.cs.findbugs.annotations.NonNull;

/**
 * A factory for creating {@link ConsoleHandler} instances.
 * <p>
 * This class implements the {@link LogHandlerFactory} interface and is responsible for creating instances of the
 * {@link ConsoleHandler} class with the provided {@link Configuration}.
 *
 * @see LogHandlerFactory
 * @see ConsoleHandler
 * @see Configuration
 */
public class ConsoleHandlerFactory implements LogHandlerFactory {

    public static final String CONSOLE_HANDLER_TYPE = "console";

    @Override
    @NonNull
    public LogHandler create(@NonNull final String handlerName, @NonNull final Configuration configuration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public String getTypeName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
