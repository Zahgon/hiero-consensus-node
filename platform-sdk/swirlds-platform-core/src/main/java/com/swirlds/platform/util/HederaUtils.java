// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.util;

import com.swirlds.base.time.Time;
import com.swirlds.common.context.PlatformContext;
import com.swirlds.config.api.Configuration;
import com.swirlds.metrics.api.Metrics;
import com.swirlds.platform.state.snapshot.DeserializedSignedState;
import com.swirlds.platform.system.SwirldMain;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.hiero.base.crypto.Hash;
import org.hiero.consensus.metrics.noop.NoOpMetrics;

/**
 * A set of utility methods to work with Hedera application specifics dependencies
 */
public class HederaUtils {

    /**
     * The application name from the platform's perspective. This is currently locked in at the old main class name and
     * requires data migration to change.
     */
    public static final String HEDERA_MAIN_CLASS = "com.hedera.node.app.ServicesMain";

    /**
     * The swirld name. Currently, there is only one swirld.
     */
    public static final String SWIRLD_NAME = "123";

    public static SwirldMain createHederaAppMain(@NonNull final PlatformContext platformContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void updateStateHash(@NonNull final SwirldMain hederaApp, @NonNull final DeserializedSignedState deserializedSignedState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
