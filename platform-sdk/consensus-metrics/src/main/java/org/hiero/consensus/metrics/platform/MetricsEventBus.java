// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.metrics.platform;

import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.stream.Stream;

/**
 * The {@code MetricsEventBus} is an intermediate solution to organize the communication and decouple components
 * until we have defined a more general, final solution.
 *
 * @param <T>
 * 		the event-class
 */
public class MetricsEventBus<T> {

    private final Executor executor;

    private final Queue<Consumer<? super T>> subscribers = new ConcurrentLinkedQueue<>();

    /**
     * Constructor of {@code MetricsEventBus}
     *
     * @param executor
     * 		An {@link Executor} that is used to notify subscribers
     * @throws NullPointerException in case {@code executor} parameter is {@code null}
     */
    public MetricsEventBus(final Executor executor) {
        this.executor = Objects.requireNonNull(executor, "executor must not be null");
    }

    public Runnable subscribe(final Consumer<? super T> subscriber, final Supplier<Stream<T>> previousEvents) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void submit(final T event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
