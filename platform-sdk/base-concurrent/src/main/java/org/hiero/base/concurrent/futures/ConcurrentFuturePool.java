// SPDX-License-Identifier: Apache-2.0
package org.hiero.base.concurrent.futures;

import com.swirlds.logging.legacy.LogMarker;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.SortedSet;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.function.Consumer;
import org.hiero.base.exceptions.PlatformException;

public class ConcurrentFuturePool<V> extends ConcurrentLinkedQueue<Future<V>> {

    private final Consumer<Exception> exceptionHandler;

    private static volatile boolean shuttingDown = false;

    static {
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            shuttingDown = true;
        }));
    }

    /**
     * Constructs an empty list.
     */
    public ConcurrentFuturePool() {
        exceptionHandler = null;
    }

    /**
     * Constructs an empty list.
     *
     * @param exceptionHandler
     * 		an handler which handles exceptions thrown during the computation
     */
    public ConcurrentFuturePool(final Consumer<Exception> exceptionHandler) {
        this.exceptionHandler = exceptionHandler;
    }

    /**
     * Constructs a list containing the elements of the specified collection, in the order they are returned by the
     * collection's iterator.
     *
     * @param c
     * 		the collection whose elements are to be placed into this list
     * @throws NullPointerException
     * 		if the specified collection is null
     */
    public ConcurrentFuturePool(final Collection<? extends Future<V>> c) {
        super(c);
        this.exceptionHandler = null;
    }

    /**
     * Constructs a list containing the elements of the specified collection, in the order they are returned by the
     * collection's iterator.
     *
     * @param c
     * 		the collection whose elements are to be placed into this list
     * @param exceptionHandler
     * 		an handler which handles exceptions thrown during the computation
     * @throws NullPointerException
     * 		if the specified collection is null
     */
    public ConcurrentFuturePool(final Collection<? extends Future<V>> c, final Consumer<Exception> exceptionHandler) {
        super(c);
        this.exceptionHandler = exceptionHandler;
    }

    /**
     * Constructs a list containing the elements of the specified {@link SortedSet}, in the order they are returned by
     * the collection's iterator.
     *
     * @param s
     * 		the {@link SortedSet} whose elements are to be placed into this list
     * @throws NullPointerException
     * 		if the specified collection is null
     */
    public ConcurrentFuturePool(final SortedSet<Future<V>> s) {
        super(s);
        this.exceptionHandler = null;
    }

    /**
     * Constructs a list containing the elements of the specified {@link SortedSet}, in the order they are returned by
     * the collection's iterator.
     *
     * @param s
     * 		the {@link SortedSet} whose elements are to be placed into this list
     * @param exceptionHandler
     * 		an handler which handles exceptions thrown during the computation
     * @throws NullPointerException
     * 		if the specified collection is null
     */
    public ConcurrentFuturePool(final SortedSet<Future<V>> s, final Consumer<Exception> exceptionHandler) {
        super(s);
        this.exceptionHandler = exceptionHandler;
    }

    public boolean isComplete() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter that returns true if the shutdown hook has been called by the JVM.
     *
     * @return true if the JVM is shutting down; false otherwise
     */
    private static boolean isShuttingDown() {
        return shuttingDown;
    }

    public List<V> waitForCompletion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
