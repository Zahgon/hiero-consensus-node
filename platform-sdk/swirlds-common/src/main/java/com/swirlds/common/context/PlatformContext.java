// SPDX-License-Identifier: Apache-2.0
package com.swirlds.common.context;

import com.swirlds.base.time.Time;
import com.swirlds.common.context.internal.PlatformUncaughtExceptionHandler;
import com.swirlds.config.api.Configuration;
import com.swirlds.metrics.api.Metrics;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.lang.Thread.UncaughtExceptionHandler;
import org.hiero.base.concurrent.ExecutorFactory;
import org.hiero.base.file.FileSystemManager;
import org.hiero.consensus.config.PathsConfig;
import org.hiero.consensus.io.NoOpRecycleBin;
import org.hiero.consensus.io.RecycleBin;
import org.hiero.consensus.metrics.noop.NoOpMetrics;

/**
 * Public interface of the platform context that provides access to all basic services and resources. By using the
 * {@link PlatformContext} a developer does not need to take care of the lifecycle of any basic service or resource.
 * <p>
 * The basic architecture approach of the {@link PlatformContext} defines the context as a single instance per Platform.
 * When a platform is created the context will be passed to the platform and can be used internally in the platform to
 * access all basic services.
 */
public interface PlatformContext {

    @NonNull
    static PlatformContext create(@NonNull final Configuration configuration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    static PlatformContext create(@NonNull final Configuration configuration, @NonNull final Time time, @NonNull final Metrics metrics, @NonNull final FileSystemManager fileSystemManager, @NonNull final RecycleBin recycleBin) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the {@link Configuration} instance for the platform
     *
     * @return the {@link Configuration} instance
     */
    @NonNull
    Configuration getConfiguration();

    /**
     * Returns the {@link Metrics} instance for the platform
     *
     * @return the {@link Metrics} instance
     */
    @NonNull
    Metrics getMetrics();

    /**
     * Returns the {@link Time} instance for the platform
     *
     * @return the {@link Time} instance
     */
    @NonNull
    Time getTime();

    /**
     * Returns the {@link FileSystemManager} for this node
     *
     * @return the {@link FileSystemManager} for this node
     */
    @NonNull
    FileSystemManager getFileSystemManager();

    /**
     * Returns the {@link ExecutorFactory} for this node
     *
     * @return the {@link ExecutorFactory} for this node
     */
    @NonNull
    ExecutorFactory getExecutorFactory();

    /**
     * Returns the {@link RecycleBin} for this node
     *
     * @return the {@link RecycleBin} for this node
     */
    @NonNull
    RecycleBin getRecycleBin();
}
