// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.concurrent.framework.config;

import static com.swirlds.base.units.UnitConstants.NANOSECONDS_TO_MILLISECONDS;
import static com.swirlds.logging.legacy.LogMarker.EXCEPTION;
import static com.swirlds.logging.legacy.LogMarker.THREADS;
import static java.util.concurrent.TimeUnit.MILLISECONDS;
import static java.util.concurrent.TimeUnit.NANOSECONDS;
import static org.hiero.base.CompareTo.isGreaterThan;
import static org.hiero.base.StackTrace.getStackTrace;
import static org.hiero.base.concurrent.interrupt.Uninterruptable.retryIfInterrupted;
import com.swirlds.base.utility.ToStringBuilder;
import java.time.Duration;
import java.time.Instant;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.base.StackTrace;
import org.hiero.base.concurrent.interrupt.InterruptableRunnable;
import org.hiero.base.utility.DurationUtils;
import org.hiero.consensus.concurrent.framework.Stoppable;
import org.hiero.consensus.concurrent.framework.ThreadSeed;
import org.hiero.consensus.concurrent.framework.TypedStoppableThread;

/**
 * Implements the concept of a thread that can be gracefully stopped. Once stopped this instance can no longer be used
 * and must be recreated.
 *
 * @param <T> the type of instance that will do work
 */
class StoppableThreadImpl<T extends InterruptableRunnable> implements TypedStoppableThread<T> {

    private static final Logger logger = LogManager.getLogger(StoppableThreadImpl.class);

    /**
     * the minimum await time when waiting for a thread to pause
     */
    private static final Duration MINIMUM_PAUSE_AWAIT = Duration.ofMillis(1);

    /**
     * The current status of this thread.
     */
    private final AtomicReference<Status> status = new AtomicReference<>(Status.NOT_STARTED);

    /**
     * Determines the default behavior of the thread when closed
     */
    private final Stoppable.StopBehavior stopBehavior;

    /**
     * The amount of time in milliseconds to wait after setting the thread status to {@link Status#DYING} before
     * interrupting the thread if {@link #stopBehavior} is
     * {@link org.hiero.consensus.threading.framework.Stoppable.StopBehavior#INTERRUPTABLE INTERRUPTABLE}.
     */
    private final int joinWaitMs;

    /**
     * If the {@link #pause()} operation takes longer than this, log a stack trace to help us understand where the
     * thread is stuck
     */
    private final Duration logStackTracePauseDuration;

    /**
     * Used to wait until the work thread has started its pause.
     */
    private final AtomicReference<CountDownLatch> pauseStartedLatch = new AtomicReference<>(new CountDownLatch(1));

    /**
     * Used by the work thread to wait until a pause has completed.
     */
    private final AtomicReference<CountDownLatch> pauseCompletedLatch = new AtomicReference<>(new CountDownLatch(1));

    /**
     * The minimum amount of time that a cycle is permitted to take. If a cycle completes in less time, then sleep until
     * the minimum period has been met.
     */
    private final Duration minimumPeriod;

    /**
     * Used to enforce the minimum period.
     */
    private Instant previousCycleStart;

    /**
     * The work to perform on the thread. Called over and over.
     */
    private final T work;

    /**
     * The work that is done after the thread is closed. Ignored if this thread is interruptable.
     */
    private final InterruptableRunnable finalCycleWork;

    /**
     * The thread on which to do work.
     */
    private final AtomicReference<Thread> thread = new AtomicReference<>();

    /**
     * True if this thread was injected.
     */
    private volatile boolean injected;

    /**
     * Used by join, necessary in case join is called before the thread is started.
     */
    private final CountDownLatch started = new CountDownLatch(1);

    /**
     * This latch is when joining a thread that was injected as a seed. When a seed is injected, the thread may live
     * after the stoppable thread finishes, and so join shouldn't wait for the thread to actually die. Ignored if this
     * thread was not injected.
     */
    private final CountDownLatch finished = new CountDownLatch(1);

    /**
     * If a thread is requested to stop but does not it is considered to be hanging after this period. If 0 then thread
     * is never considered to be hanging.
     */
    private final Duration hangingThreadDuration;

    /**
     * True if the thread is in a hanging state.
     */
    private volatile boolean hanging;

    /**
     * The configuration used to create this stoppable thread.
     */
    private final AbstractStoppableThreadConfiguration<?, T> configuration;

    /**
     * Create a new stoppable thread.
     */
    public StoppableThreadImpl(final AbstractStoppableThreadConfiguration<?, T> configuration) {
        this.configuration = configuration;
        stopBehavior = configuration.getStopBehavior();
        joinWaitMs = configuration.getJoinWaitMs();
        hangingThreadDuration = configuration.getHangingThreadPeriod();
        work = configuration.getWork();
        finalCycleWork = configuration.getFinalCycleWork();
        minimumPeriod = configuration.getMinimumPeriod();
        logStackTracePauseDuration = configuration.getLogAfterPauseDuration();
        configuration.setRunnable(this::run);
    }

    @Override
    public synchronized ThreadSeed buildSeed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void setInjected() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean hasBeenStartedOrInjected() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The method to execute on the {@link #thread} object.
     */
    private void run() {
        final Thread currentThread = Thread.currentThread();
        try {
            for (Status currentStatus = status.get(); currentStatus != Status.DYING && !currentThread.isInterrupted(); currentStatus = status.get()) {
                if (currentStatus == Status.PAUSED) {
                    waitUntilUnpaused();
                } else {
                    enforceMinimumPeriod();
                    doWork();
                }
            }
        } catch (final InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            status.set(Status.DEAD);
            finished.countDown();
        }
    }

    /**
     * If a minimum period is configured then enforce it.
     */
    private void enforceMinimumPeriod() throws InterruptedException {
        if (minimumPeriod == null) {
            return;
        }
        final Instant now = Instant.now();
        if (previousCycleStart == null) {
            previousCycleStart = now;
            return;
        }
        final Duration previousDuration = Duration.between(previousCycleStart, now);
        final Duration remainingCycleTime = minimumPeriod.minus(previousDuration);
        if (isGreaterThan(remainingCycleTime, Duration.ZERO)) {
            NANOSECONDS.sleep(remainingCycleTime.toNanos());
            previousCycleStart = now.plus(remainingCycleTime);
        } else {
            previousCycleStart = now;
        }
    }

    @Override
    public synchronized void start() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the current thread. Blocks until the thread has been started. This method is not interruptable, so calling
     * this method before the thread is started is a big commitment.
     *
     * @return the thread
     */
    private Thread uninterruptableGetThread() {
        Thread t = thread.get();
        while (t == null) {
            retryIfInterrupted(() -> MILLISECONDS.sleep(1));
            t = thread.get();
        }
        return t;
    }

    /**
     * Get the current thread. Blocks until the thread has been started. This method is not interruptable, so calling
     * this method before the thread is started is a big commitment.
     *
     * @return the thread
     */
    private Thread getThread() throws InterruptedException {
        Thread t = thread.get();
        while (t == null) {
            MILLISECONDS.sleep(1);
            t = thread.get();
        }
        return t;
    }

    /**
     * Called when a pause has been requested. Waits until the pause has been lifted.
     */
    private void waitUntilUnpaused() throws InterruptedException {
        final CountDownLatch pauseCompleted = pauseCompletedLatch.get();
        // Alert pausing thread that the pause has started.
        pauseStartedLatch.get().countDown();
        // Wait until the pause has completed.
        pauseCompleted.await();
    }

    @Override
    public synchronized boolean pause() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Blocks waiting for a thread to pause
     *
     * @return true if the thread has paused
     * @throws InterruptedException if this thread is interrupted waiting for the pause started latch
     */
    private boolean waitForThreadToPause() throws InterruptedException {
        return pauseStartedLatch.get().await(DurationUtils.max(logStackTracePauseDuration, MINIMUM_PAUSE_AWAIT).toMillis(), MILLISECONDS);
    }

    /**
     * @return true if we should log a stack trace when the wait time for a pause is exceeded
     */
    private boolean pauseLogStackTrace() {
        return DurationUtils.isLonger(logStackTracePauseDuration, Duration.ZERO);
    }

    @Override
    public synchronized boolean resume() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Calling this method unblocks the thread if it is in a paused state.
     */
    private void unblockPausedThread() {
        pauseCompletedLatch.get().countDown();
        pauseStartedLatch.set(new CountDownLatch(1));
        pauseCompletedLatch.set(new CountDownLatch(1));
    }

    @Override
    public void join() throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("ResultOfMethodCallIgnored")
    @Override
    public void join(final long millis) throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("ResultOfMethodCallIgnored")
    @Override
    public void join(final long millis, final int nanos) throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean stop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public synchronized boolean stop(final StopBehavior behavior) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean interrupt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isAlive() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Status getStatus() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void markAsStarted(final Thread thread) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Closes the thread with a certain behavior
     *
     * @param stopBehavior the type of behavior to use when closing the thread
     */
    private void close(final StopBehavior stopBehavior) throws InterruptedException {
        if (stopBehavior == StopBehavior.BLOCKING) {
            blockingClose();
        } else if (stopBehavior == StopBehavior.INTERRUPTABLE) {
            interruptClose();
        } else {
            throw new IllegalArgumentException();
        }
    }

    /**
     * An implementation of close that will interrupt the work thread if it doesn't terminate quickly enough.
     */
    private void interruptClose() throws InterruptedException {
        join(joinWaitMs);
        if (isAlive()) {
            interrupt();
            joinInternal();
        }
        doFinalCycleWork();
    }

    /**
     * An implementation of close that will block until the work thread terminates.
     */
    private void blockingClose() throws InterruptedException {
        joinInternal();
        doFinalCycleWork();
    }

    /**
     * Perform a join with hanging thread detection (if configured).
     */
    private void joinInternal() throws InterruptedException {
        if (!hangingThreadDuration.isZero()) {
            join(hangingThreadDuration.toMillis());
            if (isAlive()) {
                logHangingThread();
                join();
            }
        } else {
            join();
        }
    }

    /**
     * Attempt to do some work.
     *
     * @throws InterruptedException if the thread running the work is interrupted
     */
    private void doWork() throws InterruptedException {
        work.run();
    }

    /**
     * Perform the last cycle of work. Only called if {@link #stopBehavior} is
     * {@link org.hiero.consensus.threading.framework.Stoppable.StopBehavior#BLOCKING BLOCKING}.
     *
     * @throws InterruptedException if the thread running the work is interrupted
     */
    private void doFinalCycleWork() throws InterruptedException {
        if (finalCycleWork != null) {
            finalCycleWork.run();
        }
    }

    /**
     * Write a log message if this thread becomes a hanging thread.
     */
    private void logHangingThread() {
        hanging = true;
        StringBuilder sb = new StringBuilder();
        sb.append("hanging thread detected: ").append(getName()).append(" was requested to stop but is still alive after ").append(hangingThreadDuration).append("ms. Stop behavior = ").append(stopBehavior.toString());
        logger.error(EXCEPTION.getMarker(), sb);
        sb = new StringBuilder("stack trace for hanging thread ").append(getName()).append(":\n").append(getStackTrace(uninterruptableGetThread()));
        logger.error(EXCEPTION.getMarker(), sb);
    }

    @Override
    public boolean isHanging() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T getWork() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
