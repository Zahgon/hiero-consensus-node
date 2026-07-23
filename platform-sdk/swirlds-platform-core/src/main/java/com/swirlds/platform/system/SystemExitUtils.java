// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.system;

import static com.swirlds.logging.legacy.LogMarker.EXCEPTION;
import static com.swirlds.logging.legacy.LogMarker.STARTUP;
import com.swirlds.logging.legacy.payload.FatalErrorPayload;
import com.swirlds.logging.legacy.payload.SystemExitPayload;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.base.StackTrace;

/**
 *  Utility methods for shutting down the JVM.
 */
public final class SystemExitUtils {

    private static final Logger logger = LogManager.getLogger(SystemExitUtils.class);

    private SystemExitUtils() {
    }

    public static void exitSystem(@Nullable final SystemExitCode suppliedExitCode, @Nullable final String message, final boolean haltRuntime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void exitSystem(@NonNull final SystemExitCode exitCode, @Nullable final String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void exitSystem(@NonNull final SystemExitCode exitCode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void handleFatalError(@Nullable final String msg, @Nullable final Throwable throwable, @NonNull final SystemExitCode exitCode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
