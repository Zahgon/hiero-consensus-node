// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.health;

import static com.swirlds.base.formatting.StringFormattingUtils.addLine;
import static com.swirlds.logging.legacy.LogMarker.STARTUP;
import java.util.concurrent.TimeUnit;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Utility methods for performing OS health checks
 */
public final class OSHealthChecker {

    private static final Logger logger = LogManager.getLogger(OSHealthChecker.class);

    private OSHealthChecker() {
    }

    public static void performOSHealthChecks(final OSHealthCheckConfig osHealthConfig, final Iterable<OSHealthCheck> healthChecks) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
