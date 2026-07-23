// SPDX-License-Identifier: Apache-2.0
package org.hiero.base.concurrent;

import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import org.hiero.base.concurrent.locks.internal.AcquiredResource;
import org.hiero.base.concurrent.locks.locked.LockedResource;

/**
 * Allows a blocking ceremony between multiple provider threads and a single consumer thread.
 *
 * <p>This class implements the interactions of a continuous cycle of deliver-consume steps. In each cycle the consumer blocks
 * waiting for a resource, providers attempt to acquire a single permit, and the provider that acquires
 * it delivers a resource. The provider then blocks until the consumer is done with it. Once the consumer
 * closes the resource, both sides are released and the next cycle can begin.
 *
 * <h2>Provider usage</h2>
 * <ol>
 *     <li>{@link #acquireProvidePermit()} — returns {@code true} if this provider acquired the permit</li>
 *     <li>If the provider decides it cannot deliver, call {@link #releaseProvidePermit()} to release the
 *         permit so others can attempt to acquire it</li>
 *     <li>Otherwise call {@link #provide(Object)} — this blocks until the consumer finishes with the resource</li>
 * </ol>
 *
 * <h2>Consumer usage</h2>
 * <ol>
 *     <li>{@link #waitForResource()} — blocks until a provider delivers; returns a {@link LockedResource}</li>
 *     <li>Use the resource</li>
 *     <li>Close the {@link LockedResource} — this unblocks the provider and allows the next cycle to begin</li>
 * </ol>
 *
 * <h2>Interruption</h2>
 * <p>If the consumer is interrupted while waiting, any provider that already delivered a resource is
 * unblocked so it can complete gracefully. The consumer re-throws {@link InterruptedException} discarding any provided resource.
 *
 * @implNote Part of the necessary lifecycle for multiple instances of this class to work correctly is located outside this class.
 *   Once a resource is obtained it is very important that the client code diligently closes it in all cases (even errors) after using it,
 *   not doing so can leave to situations where providers could block indefinitely.
 * @param <T> the type of resource provided
 */
public class BlockingResourceProvider<T> {

    /**
     * ensures only one provider acquires the permit per cycle
     */
    private final Semaphore providePermit = new Semaphore(1);

    /**
     * guards the resource handoff between provider and consumer
     */
    private final ReentrantLock lock = new ReentrantLock();

    /**
     * signaled by the provider when a resource has been delivered
     */
    private final Condition resourceProvided = lock.newCondition();

    /**
     * signaled by the consumer when it is done with the resource
     */
    private final Condition resourceReleased = lock.newCondition();

    /**
     * {@code true} while the consumer is blocked in {@link #waitForResource()}
     */
    private final AtomicBoolean waitingForResource = new AtomicBoolean(false);

    public boolean acquireProvidePermit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean tryBlockProvidePermit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void releaseProvidePermit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void provide(final T resource) throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LockedResource<T> waitForResource() throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isWaitingForResource() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void consumerDone() {
        resource.setResource(null);
        resourceReleased.signalAll();
        lock.unlock();
    }

    /**
     * the shared resource slot; closing it triggers {@link #consumerDone()} to end the cycle
     */
    private final LockedResource<T> resource = new AcquiredResource<>(this::consumerDone, null);
}
