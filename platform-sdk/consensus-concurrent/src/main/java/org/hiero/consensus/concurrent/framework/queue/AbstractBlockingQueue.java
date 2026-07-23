// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.concurrent.framework.queue;

import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;

/**
 * Boilerplate for implementing a blocking queue using another queue.
 *
 * @param <T>
 * 		the type of the element in the queue
 */
@SuppressWarnings({ "NullableProblems", "SuspiciousToArrayCall" })
public abstract class AbstractBlockingQueue<T> implements BlockingQueue<T> {

    private final BlockingQueue<T> queue;

    protected AbstractBlockingQueue(final BlockingQueue<T> queue) {
        this.queue = queue;
    }

    @Override
    public boolean add(final T t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean offer(final T t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T remove() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T poll() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T element() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T peek() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void put(final T t) throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean offer(final T t, final long timeout, final TimeUnit unit) throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T take() throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T poll(final long timeout, final TimeUnit unit) throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int remainingCapacity() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean remove(final Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean containsAll(final Collection<?> c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean addAll(final Collection<? extends T> c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean removeAll(final Collection<?> c) {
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

    @Override
    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean contains(final Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterator<T> iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object[] toArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T1> T1[] toArray(final T1[] a) {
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
}
