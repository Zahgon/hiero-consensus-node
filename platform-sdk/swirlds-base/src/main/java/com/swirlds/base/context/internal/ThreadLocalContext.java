// SPDX-License-Identifier: Apache-2.0
package com.swirlds.base.context.internal;

import com.swirlds.base.context.Context;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * The ThreadLocalContext is a {@link Context} implementation that defined as a singleton and is used to store
 * information that is local to the current thread.
 *
 * @see GlobalContext
 * @see Context
 */
public final class ThreadLocalContext implements Context {

    private static final class InstanceHolder {

        private static final ThreadLocalContext INSTANCE = new ThreadLocalContext();
    }

    private final ThreadLocal<Map<String, String>> contextThreadLocal;

    /**
     * private constructor to prevent instantiation.
     */
    private ThreadLocalContext() {
        this.contextThreadLocal = new ThreadLocal<>();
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
    public static ThreadLocalContext getInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static Map<String, String> getContextMap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
