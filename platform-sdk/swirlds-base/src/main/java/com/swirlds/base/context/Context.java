// SPDX-License-Identifier: Apache-2.0
package com.swirlds.base.context;

import com.swirlds.base.context.internal.GlobalContext;
import com.swirlds.base.context.internal.ThreadLocalContext;
import edu.umd.cs.findbugs.annotations.NonNull;

/**
 * A context is a key-value holder that can be used to store information of different parts of the code.
 * <p>
 * The context MUST NOT be used a collection to access data from different parts of the code. Based on that the
 * interface does not provide any methods to access the data. Instead, the context is used to add information to the
 * context that can be used by base systems like logging and metrics to enrich events of the base system "with a
 * context".
 */
public interface Context {

    /**
     * Adds a key-value pair to the context.
     *
     * @param key   the key
     * @param value the value
     * @return an {@link AutoCloseable} that can be used to remove the key-value pair from the context
     * @throws NullPointerException if the key or value is null
     */
    AutoCloseable add(@NonNull String key, @NonNull String value);

    default AutoCloseable add(@NonNull String key, int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default AutoCloseable add(@NonNull String key, long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default AutoCloseable add(@NonNull String key, float value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default AutoCloseable add(@NonNull String key, double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default AutoCloseable add(@NonNull String key, boolean value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * remove a key-value pair from the context if available.
     *
     * @param key the key to remove
     */
    void remove(@NonNull String key);

    @NonNull
    static Context getGlobalContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    static Context getThreadLocalContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
