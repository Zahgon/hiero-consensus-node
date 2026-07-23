// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.concurrent.framework.config;

import static com.swirlds.base.units.UnitConstants.NANOSECONDS_TO_SECONDS;
import static com.swirlds.base.units.UnitConstants.SECONDS_TO_NANOSECONDS;
import java.time.Duration;
import org.hiero.base.concurrent.interrupt.InterruptableRunnable;
import org.hiero.consensus.concurrent.framework.Stoppable;
import org.hiero.consensus.concurrent.framework.ThreadSeed;
import org.hiero.consensus.concurrent.framework.TypedStoppableThread;
import org.hiero.consensus.concurrent.manager.ThreadManager;

/**
 * Boilerplate getters, setters, and configuration for stoppable configuration.
 *
 * @param <C> the type of the class extending this class
 * @param <T> the type of the object that provides a run method
 */
public abstract class AbstractStoppableThreadConfiguration<C extends AbstractStoppableThreadConfiguration<C, T>, T extends InterruptableRunnable> extends AbstractThreadConfiguration<C> {

    public static final Stoppable.StopBehavior DEFAULT_STOP_BEHAVIOR = Stoppable.StopBehavior.INTERRUPTABLE;

    public static final int DEFAULT_JOIN_WAIT_MS = 50;

    public static final Duration DEFAULT_HANGING_PERIOD = Duration.ofMinutes(1);

    public static final Duration DEFAULT_LOG_AFTER_PAUSE_DURATION = Duration.ZERO;

    /**
     * The stop behavior of threads created by this object
     */
    private Stoppable.StopBehavior stopBehavior = DEFAULT_STOP_BEHAVIOR;

    /**
     * If this thread can be interrupted, how long should be waited after a close request before interrupting?
     */
    private int joinWaitMs = DEFAULT_JOIN_WAIT_MS;

    /**
     * The amount of time to wait for the thread to pause before logging a stack trace. A value of {@link Duration#ZERO}
     * means never log.
     */
    private Duration logAfterPauseDuration = DEFAULT_LOG_AFTER_PAUSE_DURATION;

    /**
     * If not null, then this is the minimum amount of time that a cycle is allowed to take.
     */
    private Duration minimumPeriod;

    /**
     * The work to be performed on the thread. Called over and over until the thread is stopped.
     */
    private T work;

    /**
     * A method that is called right before stopping the thread. Ignored if thread is interruptable.
     */
    private InterruptableRunnable finalCycleWork;

    /**
     * If a thread is requested to stop but does not it is considered to be a hanging thread after this period. If 0
     * then thread is never considered to be a hanging thread.
     */
    private Duration hangingThreadPeriod = DEFAULT_HANGING_PERIOD;

    protected AbstractStoppableThreadConfiguration(final ThreadManager threadManager) {
        super(threadManager);
    }

    /**
     * Copy constructor.
     *
     * @param that the configuration to copy.
     */
    protected AbstractStoppableThreadConfiguration(final AbstractStoppableThreadConfiguration<C, T> that) {
        super(that);
        this.stopBehavior = that.stopBehavior;
        this.joinWaitMs = that.joinWaitMs;
        this.work = that.work;
        this.finalCycleWork = that.finalCycleWork;
        this.hangingThreadPeriod = that.hangingThreadPeriod;
        this.minimumPeriod = that.minimumPeriod;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public abstract AbstractStoppableThreadConfiguration<C, T> copy();

    protected TypedStoppableThread<T> buildStoppableThread(final boolean start) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ThreadSeed buildStoppableThreadSeed(final StoppableThreadImpl<T> stoppableThread) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected InterruptableRunnable getFinalCycleWork() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    protected C setFinalCycleWork(final InterruptableRunnable finalCycleWork) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected T getWork() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    protected C setWork(final T work) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Stoppable.StopBehavior getStopBehavior() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public C setStopBehavior(final Stoppable.StopBehavior stopBehavior) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Duration getMinimumPeriod() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public C setMinimumPeriod(final Duration minimumPeriod) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getMaximumRate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public C setMaximumRate(final double hz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getJoinWaitMs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public C setJoinWaitMs(final int joinWaitMs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Duration getHangingThreadPeriod() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public C setHangingThreadPeriod(final Duration hangingThreadPeriod) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Duration getLogAfterPauseDuration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public C setLogAfterPauseDuration(final Duration logAfterPauseDuration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
