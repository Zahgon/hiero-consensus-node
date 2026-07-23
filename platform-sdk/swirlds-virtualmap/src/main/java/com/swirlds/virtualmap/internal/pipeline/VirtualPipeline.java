// SPDX-License-Identifier: Apache-2.0
package com.swirlds.virtualmap.internal.pipeline;

import static com.swirlds.logging.legacy.LogMarker.EXCEPTION;
import static com.swirlds.logging.legacy.LogMarker.VIRTUAL_MERKLE_STATS;
import static java.util.concurrent.TimeUnit.MILLISECONDS;
import static org.hiero.consensus.concurrent.manager.AdHocThreadManager.getStaticThreadManager;
import com.swirlds.base.function.CheckedSupplier;
import com.swirlds.metrics.api.Metrics;
import com.swirlds.virtualmap.config.VirtualMapConfig;
import com.swirlds.virtualmap.internal.VirtualRoot;
import com.swirlds.virtualmap.internal.merkle.VirtualMapStatistics;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Objects;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.consensus.concurrent.framework.config.ThreadConfiguration;

/**
 * <p>
 * Manages the lifecycle of an object that implements {@link VirtualRoot}.
 * </p>
 *
 * <p>
 * This pipeline is responsible for enforcing the following invariants and constraints:
 * </p>
 *
 * <hr>
 * <p><strong>General</strong></p>
 *
 * <ul>
 * 	<li>all copies must be <strong>flushed</strong> or <strong>merged</strong> prior to eviction from memory</li>
 * 	<li>a copy can only be <strong>flushed</strong> or <strong>merged</strong>, not both</li>
 * 	<li>no <strong>flushes</strong> or <strong>merges</strong> are processed during copy detachment</li>
 * 	<li>pipelines can be terminated even when not all copies are destroyed or detached (e.g. during node shutdown).
 * 	    A terminated pipeline is not required to <strong>flush</strong> or <strong>merge</strong>
 * 		copies before those copies are collected by the java garbage collector.</li>
 * </ul>
 *
 * <hr>
 * <p><strong>Flushing</strong></p>
 * <ul>
 *  <li>only immutable copies can be <strong>flushed</strong></li>
 *  <li>only the oldest released copy can be <strong>flushed</strong></li>
 *  <li>copies with {@link VirtualRoot#shouldBeFlushed()} returning true are guaranteed to be flushed;
 * other copies may be flushed, too</li>
 * 	<li>a copy can be either flushed or merged, but not both</li>
 * </ul>
 *
 * <hr>
 * <p><strong>Merging</strong></p>
 * <ul>
 * 	<li>only destroyed or detached copies can be <strong>merged</strong>
 * 	<li>copies can ony be <strong>merged</strong> into immutable copies</li>
 * 	<li>a copy can be either merged or flushed, but not both</li>
 * </ul>
 *
 * <hr>
 * <p><strong>Hashing</strong></p>
 * <ul>
 * <li>
 * hashes must happen in order, that is the copy from round N must be hashed before the copy from round N+1 is hashed
 * </li>
 * <li>
 * copies must be hashed before they are <strong>flushed</strong>
 * </li>
 * <li>
 * copies must be hashed before they are <strong>merged</strong>
 * </li>
 * <li>
 * the copy that is being <strong>merged</strong> into must be hashed before the merge
 * </li>
 * </ul>
 *
 * <hr>
 * <p><strong>Thread Safety</strong></p>
 * <ul>
 * 	<li><strong>merging</strong> and <strong>flushing</strong> are not thread safe with respect to other
 * 		<strong>merge</strong>/<strong>flush</strong> operations in the general case.</li>
 * 	<li><strong>merged</strong> and <strong>flushing</strong> are not thread safe with respect to hashing on the copies
 * 		being <strong>merged</strong> or <strong>flushed</strong></li>
 * 	<li>terminated pipelines will wait for any <strong>merges</strong> or <strong>flushes</strong> to complete
 * 		before shutting down the pipeline. This method can be called concurrently to all other methods. Any concurrent
 * 		calls that race with this one and come after will not execute.</li>
 * </ul>
 */
public class VirtualPipeline {

    private static final String PIPELINE_COMPONENT = "virtual-pipeline";

    private static final String PIPELINE_THREAD_NAME = "lifecycle";

    private static final Logger logger = LogManager.getLogger(VirtualPipeline.class);

    /**
     * Keeps copies of all {@link VirtualRoot}s that are still part of this pipeline.
     *
     * <p>Copies are removed from this list when destroyed and (flushed or merged).
     */
    private final PipelineList<VirtualRoot> copies;

    private final AtomicInteger undestroyedCopies = new AtomicInteger();

    /**
     * A list of copies that have not yet been hashed. We guarantee that each copy
     * is hashed in order from oldest to newest (relying on the order of
     * {@link #registerCopy(VirtualRoot)} to establish that order). Once hashed, the
     * copy is removed from this deque.
     */
    private final ConcurrentLinkedDeque<VirtualRoot> unhashedCopies;

    /**
     * A reference to the most recent copy. This is the copy that {@link VirtualRoot#onShutdown(boolean)}
     * will be called on.
     */
    private final AtomicReference<VirtualRoot> mostRecentCopy = new AtomicReference<>();

    /**
     * True if the pipeline is alive and running. When set to false, any already scheduled work
     * will still complete. A pipeline is either terminated because the last copy has been destroyed
     * or because of an explicit call to {@link #terminate()}.
     */
    private volatile boolean alive;

    /**
     * A single-threaded executor on which we perform all flush and merge tasks.
     */
    private final ExecutorService executorService;

    /**
     * A flag that indicates whether hash/flush/merge work is scheduled. It's set to true when
     * a new copy is added to the pipeline, and reset to false right before the work is started.
     */
    private final AtomicBoolean workScheduled = new AtomicBoolean(false);

    /**
     * The configuration for this pipeline. To prevent using static configuration calls, we pass it with the constructor.
     */
    private final VirtualMapConfig config;

    private final VirtualMapStatistics statistics;

    /**
     * Create a new pipeline for a family of fast copies on a virtual root.
     */
    public VirtualPipeline(@NonNull final VirtualMapConfig config, @NonNull final String label) {
        this.config = Objects.requireNonNull(config);
        copies = new PipelineList<>();
        unhashedCopies = new ConcurrentLinkedDeque<>();
        alive = true;
        executorService = Executors.newSingleThreadExecutor(new ThreadConfiguration(getStaticThreadManager()).setComponent(PIPELINE_COMPONENT).setThreadName(PIPELINE_THREAD_NAME).setExceptionHandler((t, ex) -> logger.error(EXCEPTION.getMarker(), "Uncaught exception ", ex)).buildFactory());
        statistics = new VirtualMapStatistics(label);
    }

    public void registerMetrics(final Metrics metrics) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Make sure that the given copy is properly registered with this pipeline.
     *
     * @param copy
     * 		the copy in question
     */
    private void validatePipelineRegistration(final VirtualRoot copy) {
        if (!copy.isRegisteredToPipeline(this)) {
            throw new IllegalStateException("copy is not registered with this pipeline");
        }
    }

    /**
     * Slow down the fast copy operation if total size of all (unreleased) virtual root copies
     * in this pipeline exceeds {@link VirtualMapConfig#getFamilyThrottleThreshold()}.
     */
    private void applyFamilySizeBackpressure() {
        final long sleepTimeMillis = calculateFamilySizeBackpressurePause();
        if (sleepTimeMillis <= 0) {
            return;
        }
        try {
            final long sleepStartTime = System.currentTimeMillis();
            long timeSleptSoFar;
            do {
                MILLISECONDS.sleep(1);
                timeSleptSoFar = System.currentTimeMillis() - sleepStartTime;
                // Virtual map copy may be flushing on the lifecycle thread, while this thread is
                // sleeping. After any flush, total family size is reduced, and the current thread
                // may not sleep any longer. Re-calculate backpressure duration as of now and
                // check it against the time this thread has slept so far
                final long currentSleepTimeMillis = calculateFamilySizeBackpressurePause();
                if ((currentSleepTimeMillis <= 0) || (timeSleptSoFar >= currentSleepTimeMillis)) {
                    break;
                }
            } while (timeSleptSoFar < sleepTimeMillis);
            // Record actual sleep time
            logger.warn(VIRTUAL_MERKLE_STATS.getMarker(), "Total size backpressure: {} ms", timeSleptSoFar);
            statistics.recordFamilySizeBackpressureMs((int) timeSleptSoFar);
        } catch (final InterruptedException ex) {
            Thread.currentThread().interrupt();
        }
    }

    long calculateFamilySizeBackpressurePause() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void registerCopy(final VirtualRoot copy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized void terminate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized void destroyCopy(final VirtualRoot copy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void hashCopy(final VirtualRoot copy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T, E extends Exception> T pausePipelineAndRun(final String label, final CheckedSupplier<T, E> action) throws E {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Posts a new hash/flush/merge job to the lifecycle thread executor, if no job has been
     * scheduled yet.
     */
    private void scheduleWork() {
        if (workScheduled.compareAndSet(false, true)) {
            executorService.submit(this::doWork);
        }
    }

    public boolean awaitTermination(final long timeout, final TimeUnit unit) throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Check if this copy should be flushed.
     */
    private boolean shouldBeFlushed(final VirtualRoot copy) {
        return // either explicitly marked to flush or based on its size
        copy.shouldBeFlushed() && copy.isDestroyed();
    }

    /**
     * Total estimated size of all copies currently registered in this pipeline.
     *
     * @return Total estimated size
     */
    private long currentTotalSize() {
        long totalEstimatedSize = 0;
        for (PipelineListNode<VirtualRoot> node = copies.getFirst(); node != null; node = node.getNext()) {
            final VirtualRoot copy = node.getValue();
            if (!copy.isImmutable()) {
                break;
            }
            final long estimatedSize = copy.estimatedSize();
            totalEstimatedSize += estimatedSize;
        }
        return totalEstimatedSize;
    }

    /**
     * Try to flush a copy. Hash it if necessary.
     *
     * @param copy the copy to flush
     */
    private void flush(final VirtualRoot copy) {
        if (copy.isFlushed()) {
            throw new IllegalStateException("copy is already flushed");
        }
        if (!copy.isHashed()) {
            hashCopy(copy);
        }
        copy.flush();
    }

    /**
     * Copies can only be merged into younger copies that are themselves immutable. Check if that is the case.
     */
    private boolean canBeMerged(final PipelineListNode<VirtualRoot> mergeCandidate) {
        final VirtualRoot copy = mergeCandidate.getValue();
        final PipelineListNode<VirtualRoot> mergeTarget = mergeCandidate.getNext();
        return // shouldn't be flushed
        !copy.shouldBeFlushed() && // copy must be destroyed
        copy.isDestroyed() && // target must exist
        mergeTarget != null && // target must be immutable
        mergeTarget.getValue().isImmutable();
    }

    /**
     * Merge a copy. Hash it if necessary. This method will not be called for any copy
     * that does not have a valid merge target (i.e. an immutable one).
     *
     * @param node
     * 		the node containing the copy to merge
     */
    private void merge(final PipelineListNode<VirtualRoot> node) {
        final VirtualRoot copy = node.getValue();
        if (copy.isMerged()) {
            throw new IllegalStateException("copy is already merged");
        }
        if (!copy.isHashed()) {
            hashCopy(copy);
        }
        final VirtualRoot next = node.getNext().getValue();
        if (!next.isHashed()) {
            hashCopy(next);
        }
        copy.merge();
    }

    /**
     * Hash, flush, and merge all copies currently capable of these operations.
     */
    private void hashFlushMerge() {
        PipelineListNode<VirtualRoot> next = copies.getFirst();
        // Iterate from the oldest copy to the newest
        while ((next != null) && !Thread.currentThread().isInterrupted()) {
            final VirtualRoot copy = next.getValue();
            // The newest copy. Nothing can be done to it
            if (!copy.isImmutable()) {
                break;
            }
            if ((next == copies.getFirst()) && shouldBeFlushed(copy)) {
                logger.debug(VIRTUAL_MERKLE_STATS.getMarker(), "Flush {}", copy.getFastCopyVersion());
                flush(copy);
                copies.remove(next);
            } else if (canBeMerged(next)) {
                assert !copy.isMerged();
                logger.debug(VIRTUAL_MERKLE_STATS.getMarker(), "Merge {}", copy.getFastCopyVersion());
                merge(next);
                copies.remove(next);
            }
            statistics.setPipelineSize(copies.getSize());
            logger.debug(VIRTUAL_MERKLE_STATS.getMarker(), "Pipeline size {}", copies.getSize());
            final long totalSize = currentTotalSize();
            logger.debug(VIRTUAL_MERKLE_STATS.getMarker(), "Total size {}", totalSize);
            statistics.setNodeCacheSize(totalSize);
            next = next.getNext();
        }
    }

    private void doWork() {
        workScheduled.set(false);
        try {
            hashFlushMerge();
        } catch (final Throwable e) {
            // NOSONAR: Must cleanup and log if an error occurred since this is on a thread.
            logger.error(EXCEPTION.getMarker(), "exception on virtual pipeline thread", e);
            shutdown(true);
        }
    }

    /**
     * Shutdown the executor service.
     *
     * @param immediately
     * 		If {@code true}, shuts down the service immediately. This will interrupt any threads currently
     * 		running. Useful for when there is an error, or for when the virtual map is no longer in use
     * 		(and therefore any/all pending work will never be used).
     */
    private synchronized void shutdown(final boolean immediately) {
        alive = false;
        if (!executorService.isShutdown()) {
            if (immediately) {
                executorService.shutdownNow();
                fireOnShutdown(immediately);
            } else {
                executorService.submit(() -> fireOnShutdown(false));
                executorService.shutdown();
            }
        }
    }

    /**
     * Run one final lifecycle pass and then gracefully shut down the pipeline.
     *
     * <p>This is needed when the final copy is destroyed. Destroying the final copy can make older
     * copies eligible for flush or merge, so shutting down immediately may abandon work that has just
     * become possible.
     */
    private synchronized void shutdownAfterFinalWork() {
        alive = false;
        if (!executorService.isShutdown()) {
            executorService.submit(() -> {
                try {
                    hashFlushMerge();
                } catch (final Throwable e) {
                    // NOSONAR: Must log since this is on the lifecycle thread.
                    logger.error(EXCEPTION.getMarker(), "exception during final virtual pipeline work", e);
                } finally {
                    fireOnShutdown(false);
                }
            });
            executorService.shutdown();
        }
    }

    <V, E extends Exception> V pausePipelineAndExecute(final String label, final CheckedSupplier<V, E> supplier) throws E {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isTerminated() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * If there is a most-recent copy, calls shutdown on it.
     *
     * @param immediately
     * 		if true then the shutdown is immediate
     */
    private void fireOnShutdown(final boolean immediately) {
        final var copy = mostRecentCopy.get();
        if (copy != null) {
            copy.onShutdown(immediately);
        }
    }

    private static String uppercaseBoolean(final boolean value) {
        return value ? "TRUE" : "FALSE";
    }

    public void logDebugInfo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
