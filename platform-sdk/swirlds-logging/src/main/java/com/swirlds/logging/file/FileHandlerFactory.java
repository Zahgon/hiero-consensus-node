// SPDX-License-Identifier: Apache-2.0
package com.swirlds.logging.file;

import com.swirlds.config.api.Configuration;
import com.swirlds.logging.api.extensions.handler.LogHandler;
import com.swirlds.logging.api.extensions.handler.LogHandlerFactory;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.IOException;
import java.util.ServiceLoader;

/**
 * A factory for creating new {@link FileHandler} instances.
 * <p>
 * This is a {@link LogHandlerFactory} and is discovered by the {@link ServiceLoader} at runtime. The factory creates
 * new {@link FileHandler} instances with the specified {@link Configuration}.
 *
 * @see LogHandlerFactory
 * @see FileHandler
 * @see ServiceLoader
 * @see Configuration
 */
public class FileHandlerFactory implements LogHandlerFactory {

    /**
     * The type name of the {@link FileHandler} used for {@code logging.handler.NAME.type} property.
     */
    public static final String FILE_HANDLER_TYPE = "file";

    @NonNull
    @Override
    public LogHandler create(@NonNull final String handlerName, @NonNull final Configuration configuration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public String getTypeName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
