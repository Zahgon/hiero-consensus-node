// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.metrics.platform;

import static com.swirlds.logging.legacy.LogMarker.EXCEPTION;
import static org.hiero.consensus.metrics.platform.DefaultPlatformMetrics.EXCEPTION_RATE_THRESHOLD;
import com.swirlds.base.state.Startable;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.base.utility.ThresholdLimitingHandler;

/**
 * Maintains a list of updaters, that will be updated in regular intervals. The length of the interval is configurable.
 */
class MetricsUpdateService implements Startable {

    private static final Logger logger = LogManager.getLogger(MetricsUpdateService.class);

    private enum State {

        INIT, RUNNING, SHUTDOWN
    }

    private static final long NO_DELAY = 0L;

    private final ScheduledExecutorService executor;

    private final long period;

    private final TimeUnit unit;

    private final Queue<Runnable> updaters = new ConcurrentLinkedQueue<>();

    private final ThresholdLimitingHandler<Throwable> exceptionRateLimiter = new ThresholdLimitingHandler<>(EXCEPTION_RATE_THRESHOLD);

    private final AtomicReference<State> state;

    private ScheduledFuture<?> future;

    /**
     * @throws NullPointerException in case {@code executor} parameter is {@code null}
     */
    MetricsUpdateService(final ScheduledExecutorService executor, final long period, final TimeUnit unit) {
        this.executor = Objects.requireNonNull(executor, "executor must not be null");
        this.period = period;
        this.unit = unit;
        this.state = new AtomicReference<>(State.INIT);
    }

    public void addUpdater(final Runnable updater) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeUpdater(final Runnable updater) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void start() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean shutdown() throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void runUpdaters() {
        for (final Runnable updater : updaters) {
            try {
                updater.run();
            } catch (final RuntimeException e) {
                exceptionRateLimiter.handle(e, error -> logger.error(EXCEPTION.getMarker(), "Exception while updating metrics.", error));
            }
        }
    }
}
