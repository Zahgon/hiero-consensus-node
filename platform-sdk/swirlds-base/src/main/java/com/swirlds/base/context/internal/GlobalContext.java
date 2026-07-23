// SPDX-License-Identifier: Apache-2.0
package com.swirlds.base.context.internal;

import com.swirlds.base.context.Context;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/**
 * The GlobalContext is a {@link Context} implementation that defined as a singleton and is used to store global
 * information.
 *
 * @see ThreadLocalContext
 * @see Context
 */
public final class GlobalContext implements Context {

    private static final class InstanceHolder {

        private static final GlobalContext INSTANCE = new GlobalContext();
    }

    private final Map<String, String> contextMap;

    /**
     * private constructor to prevent instantiation.
     */
    private GlobalContext() {
        contextMap = new ConcurrentHashMap<>();
    }

    @Override
    public AutoCloseable add(@NonNull String key, @NonNull String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void remove(@NonNull String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static GlobalContext getInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static Map<String, String> getContextMap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
