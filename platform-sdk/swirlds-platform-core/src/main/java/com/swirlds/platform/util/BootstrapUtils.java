// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.util;

import static com.swirlds.logging.legacy.LogMarker.EXCEPTION;
import static com.swirlds.logging.legacy.LogMarker.STARTUP;
import static java.util.Objects.requireNonNull;
import com.swirlds.config.api.Configuration;
import com.swirlds.config.api.ConfigurationBuilder;
import com.swirlds.config.api.source.ConfigSource;
import com.swirlds.config.extensions.export.ConfigExport;
import com.swirlds.config.extensions.sources.LegacyFileConfigSource;
import com.swirlds.config.extensions.sources.YamlConfigSource;
import com.swirlds.platform.JVMPauseDetectorThread;
import com.swirlds.platform.config.internal.ConfigMappings;
import com.swirlds.platform.config.internal.PlatformConfigUtils;
import com.swirlds.platform.health.OSHealthCheckConfig;
import com.swirlds.platform.health.OSHealthChecker;
import com.swirlds.platform.health.clock.OSClockSpeedSourceChecker;
import com.swirlds.platform.health.entropy.OSEntropyChecker;
import com.swirlds.platform.health.filesystem.OSFileSystemChecker;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.base.constructable.ConstructableRegistryException;
import org.hiero.consensus.config.BasicConfig;
import org.hiero.consensus.config.PathsConfig;
import org.hiero.consensus.constructable.ConstructableRegistration;

/**
 * Utility methods that are helpful when starting up a JVM.
 */
public final class BootstrapUtils {

    /**
     * The logger for this class
     */
    private static final Logger logger = LogManager.getLogger(BootstrapUtils.class);

    private BootstrapUtils() {
    }

    public static void setupConfigBuilder(@NonNull final ConfigurationBuilder configurationBuilder, @NonNull final Path settingsPath) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setupConfigBuilder(@NonNull final ConfigurationBuilder configurationBuilder, @NonNull final Path settingsPath, @Nullable final Path nodeOverridesPath) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void performHealthChecks(@NonNull final Path settingsPath, @NonNull final Configuration configuration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setupConstructableRegistry() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void startJVMPauseDetectorThread(@NonNull final Configuration configuration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeSettingsUsed(@NonNull final Configuration configuration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
