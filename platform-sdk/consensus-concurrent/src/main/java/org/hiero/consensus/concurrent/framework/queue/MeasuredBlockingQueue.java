// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.concurrent.framework.queue;

import com.swirlds.metrics.api.IntegerAccumulator;
import com.swirlds.metrics.api.Metrics;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Collection;
import java.util.Objects;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;

/**
 * A {@link BlockingQueue blocking queue} that can be monitored using the given metrics configuration
 * whenever the queue is updated.
 *
 * <p>
 * Internally a new metric will be created and applied to the queue when it is enabled by configuration.
 */
public class MeasuredBlockingQueue<T> extends AbstractBlockingQueue<T> {

    public static final String QUEUE_MAX_SIZE_SUFFIX = "_queueMaxSize";

    public static final String QUEUE_MIN_SIZE_SUFFIX = "_queueMinSize";

    private final IntegerAccumulator maxSizeMetric;

    private final IntegerAccumulator minSizeMetric;

    /**
     * Creates a {@code MeasuredBlockingQueue} with the given {@code queue} and the {@code config}.
     *
     * @param queue
     *         the queue to be handled by this wrapper
     * @param config
     *         the configuration for queue metrics to apply
     * @throws IllegalArgumentException
     *         if {@code queue} or {@code handler} is null
     * @throws IllegalStateException
     *         if no metrics are enabled in the configuration
     */
    public MeasuredBlockingQueue(@NonNull final BlockingQueue<T> queue, @NonNull final Config config) {
        super(queue);
        Objects.requireNonNull(queue, "queue must not be null");
        Objects.requireNonNull(config, "config must not be null");
        if (!config.isMetricEnabled()) {
            throw new IllegalStateException("No metrics have been enabled for the queue '" + config.queueName + "'");
        }
        if (config.maxSizeMetricEnabled) {
            final String name = config.queueName + QUEUE_MAX_SIZE_SUFFIX;
            final String description = String.format("the maximum size during a sampling period of the queue %s", config.queueName);
            maxSizeMetric = config.metrics.getOrCreate(new IntegerAccumulator.Config(config.category, name).withDescription(description).withFormat("%d").withAccumulator(Math::max).withInitializer(queue::size));
        } else {
            maxSizeMetric = null;
        }
        if (config.minSizeMetricEnabled) {
            final String name = config.queueName + QUEUE_MIN_SIZE_SUFFIX;
            final String description = String.format("the minimum size during a sampling period of the queue %s", config.queueName);
            minSizeMetric = config.metrics.getOrCreate(new IntegerAccumulator.Config(config.category, name).withDescription(description).withFormat("%d").withAccumulator(Math::min).withInitializer(queue::size));
        } else {
            minSizeMetric = null;
        }
    }

    private void updateMetrics() {
        if (maxSizeMetric != null) {
            maxSizeMetric.update(super.size());
        }
        if (minSizeMetric != null) {
            minSizeMetric.update(super.size());
        }
    }

    @Override
    public boolean add(final T t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean addAll(final Collection<? extends T> c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean offer(final T t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean offer(final T t, final long timeout, final TimeUnit unit) throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void put(final T t) throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T poll() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T poll(final long timeout, final TimeUnit unit) throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T remove() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean remove(final Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean removeAll(final Collection<?> c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T take() throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int drainTo(final Collection<? super T> c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int drainTo(final Collection<? super T> c, final int maxElements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean retainAll(final Collection<?> c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Configuration for {@link MeasuredBlockingQueue}
     */
    public static final class Config {

        private final Metrics metrics;

        private final String category;

        private final String queueName;

        private final boolean maxSizeMetricEnabled;

        private final boolean minSizeMetricEnabled;

        /**
         * Creates {@code MeasuredBlockingQueue.Config}.
         *
         * @param metrics
         *         the metrics-system
         * @param category
         *         the category of metric
         * @param queueName
         *         the name of the queue to monitor
         * @throws IllegalArgumentException
         *         if {@code metrics}, {@code category} or {@code queueName} is {@code null} or empty
         */
        public Config(final Metrics metrics, final String category, final String queueName) {
            this(metrics, category, queueName, false, false);
        }

        private Config(@NonNull final Metrics metrics, @NonNull final String category, @NonNull final String queueName, final boolean maxSizeMetricEnabled, final boolean minSizeMetricEnabled) {
            Objects.requireNonNull(metrics, "metrics must not be null");
            Objects.requireNonNull(category, "category must not be null");
            Objects.requireNonNull(queueName, "queueName must not be null");
            this.metrics = metrics;
            this.category = category;
            this.queueName = queueName;
            this.maxSizeMetricEnabled = maxSizeMetricEnabled;
            this.minSizeMetricEnabled = minSizeMetricEnabled;
        }

        public Config withMaxSizeMetricEnabled(final boolean enabled) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Config withMinSizeMetricEnabled(final boolean enabled) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Metrics getMetrics() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getCategory() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getQueueName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isMaxSizeMetricEnabled() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isMinSizeMetricEnabled() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isMetricEnabled() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
