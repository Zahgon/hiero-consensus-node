// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.builder.internal;

import static com.swirlds.logging.legacy.LogMarker.STARTUP;
import static com.swirlds.platform.builder.PlatformBuildConstants.LOG4J_FILE_NAME;
import static com.swirlds.platform.util.BootstrapUtils.startJVMPauseDetectorThread;
import static com.swirlds.platform.util.BootstrapUtils.writeSettingsUsed;
import static org.hiero.base.file.FileUtils.getAbsolutePath;
import com.swirlds.common.startup.Log4jSetup;
import com.swirlds.config.api.Configuration;
import com.swirlds.logging.legacy.payload.NodeStartPayload;
import com.swirlds.metrics.api.Metrics;
import com.swirlds.platform.CryptoMetrics;
import com.swirlds.platform.util.BootstrapUtils;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.nio.file.Path;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.consensus.metrics.platform.DefaultMetricsProvider;

/**
 * Static setup code for a platform. Logic in this class should gradually disappear as we move away from the use of
 * static stateful objects.
 */
public final class StaticPlatformBuilder {

    private static final Logger logger = LogManager.getLogger(StaticPlatformBuilder.class);

    // @formatter:off
    public static final String STARTUP_MESSAGE = """
          //////////////////////
         // Node is Starting //
        //////////////////////""";

    // @formatter:on
    /**
     * Static stateful variables are evil, but this one is required until we can refactor all the other places that use
     * them.
     */
    private static boolean staticSetupCompleted = false;

    private static DefaultMetricsProvider metricsProvider;

    private static Metrics globalMetrics;

    private StaticPlatformBuilder() {
    }

    public static void initLogging() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setupGlobalMetrics(@NonNull final Configuration configuration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean doStaticSetup(@NonNull final Configuration configuration, @NonNull final Path settingsPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static DefaultMetricsProvider getMetricsProvider() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static Metrics getGlobalMetrics() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
