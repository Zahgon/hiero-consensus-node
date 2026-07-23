// SPDX-License-Identifier: Apache-2.0
package com.hedera.statevalidation.util;

import com.swirlds.base.time.Time;
import com.swirlds.common.context.PlatformContext;
import com.swirlds.config.api.Configuration;
import com.swirlds.metrics.api.Metrics;
import org.hiero.base.concurrent.ExecutorFactory;
import org.hiero.base.file.FileSystemManager;
import org.hiero.consensus.config.PathsConfig;
import org.hiero.consensus.io.NoOpRecycleBin;
import org.hiero.consensus.io.RecycleBin;
import org.hiero.consensus.metrics.noop.NoOpMetrics;

/**
 * Provides singleton access to a configured {@link PlatformContext} instance.
 */
public final class PlatformContextHelper {

    private static PlatformContext platformContext;

    private static PlatformContext createPlatformContext() {
        return new PlatformContext() {

            private FileSystemManager fileSystemManager;

            @Override
            public Configuration getConfiguration() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public Metrics getMetrics() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public Time getTime() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public ExecutorFactory getExecutorFactory() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public RecycleBin getRecycleBin() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public FileSystemManager getFileSystemManager() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        };
    }

    public static void resetPlatformContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PlatformContext getPlatformContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
