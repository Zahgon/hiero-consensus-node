// SPDX-License-Identifier: Apache-2.0
package com.swirlds.common.utility;

/**
 * A wrapper around an arbitrary object that is auto closeable.
 *
 * @param <T>
 * 		the type of the wrapped object
 */
public class AutoCloseableWrapper<T> implements AutoCloseable {

    private static final AutoCloseableWrapper<?> EMPTY = new AutoCloseableWrapper<>(null, () -> {
    });

    private final T object;

    private final Runnable closeCallback;

    /**
     * Create a new AutoCloseable wrapper.
     *
     * @param object
     * 		The object that is being wrapped.
     * @param closeCallback
     * 		The function that is called when the wrapper is closed.
     */
    public AutoCloseableWrapper(T object, Runnable closeCallback) {
        this.object = object;
        this.closeCallback = closeCallback;
    }

    public T get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public static <T> AutoCloseableWrapper<T> empty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
