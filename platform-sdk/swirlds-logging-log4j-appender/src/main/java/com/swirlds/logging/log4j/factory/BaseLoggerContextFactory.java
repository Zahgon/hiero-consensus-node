// SPDX-License-Identifier: Apache-2.0
package com.swirlds.logging.log4j.factory;

import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.net.URI;
import org.apache.logging.log4j.spi.LoggerContext;
import org.apache.logging.log4j.spi.LoggerContextFactory;

/**
 * Implementation of Log4j {@link LoggerContextFactory} SPI.
 * This is a factory to produce the (one and only) {@link BaseLoggerContext} instance.
 * <p>
 * This implementation is inspired by {@code org.apache.logging.log4j.tojul.JULLoggerContextFactory}.
 */
public class BaseLoggerContextFactory implements LoggerContextFactory {

    private static final LoggerContext context = new BaseLoggerContext();

    @Override
    @NonNull
    public LoggerContext getContext(@Nullable final String fqcn, @Nullable final ClassLoader loader, @Nullable final Object externalContext, final boolean currentContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public LoggerContext getContext(@Nullable final String fqcn, @Nullable final ClassLoader loader, @Nullable final Object externalContext, final boolean currentContext, @Nullable final URI configLocation, @Nullable final String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void removeContext(@Nullable final LoggerContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isClassLoaderDependent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
