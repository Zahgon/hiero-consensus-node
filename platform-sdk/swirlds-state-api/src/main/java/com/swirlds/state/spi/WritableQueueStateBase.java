// SPDX-License-Identifier: Apache-2.0
package com.swirlds.state.spi;

import static java.util.Objects.requireNonNull;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;

/**
 * A base implementation of {@link WritableQueueState} that buffers all modifications and reads.
 * @param <E> The type of element in the queue.
 */
public abstract class WritableQueueStateBase<E> implements WritableQueueState<E> {

    /**
     * Each element that has been read. At the moment these are not exposed, but could be.
     */
    private final List<E> readElements = new ArrayList<>();

    /**
     * Each element that has been added to the queue, but not yet committed.
     */
    private final List<E> addedElements = new ArrayList<>();

    /**
     * Listeners to be notified when the queue changes.
     */
    private final List<QueueChangeListener<E>> listeners = new ArrayList<>();

    /**
     * The current index into {@link #addedElements} that we have read from.
     *
     * <p>When a client reads from the queue (either with peek, poll, remove, or iterator) we will first read from
     * the backing data source, but after we have read everything from there, we also need to read from the
     * {@link #addedElements} list. This index keeps track of where we have read from it.
     */
    private int currentAddedElementIndex = 0;

    /**
     * An iterator from the backing datasource for reading data
     */
    private Iterator<E> dsIterator = null;

    /**
     * The cached most recent peeked element
     */
    private E peekedElement = null;

    /**
     * State label used in logs, typically serviceName.stateKey
     */
    protected final String label;

    /**
     * The state key.
     */
    protected final int stateId;

    /**
     * Create a new instance
     */
    protected WritableQueueStateBase(final int stateId, final String label) {
        this.stateId = stateId;
        this.label = label;
    }

    public boolean isModified() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void registerListener(@NonNull final QueueChangeListener<E> listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void commit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void reset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getStateId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    @Override
    // Suppressing the warning about the nested ternary operations
    @SuppressWarnings("java:S3358")
    public E peek() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void add(@NonNull final E element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    @Override
    public E removeIf(@NonNull final Predicate<E> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public Iterator<E> iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Adds the given element to the end of the data source.
     * @param element The element to add
     */
    protected abstract void addToDataSource(@NonNull final E element);

    /**
     * Removes the current item at the head of the data source queue.
     */
    protected abstract void removeFromDataSource();

    /**
     * Creates and returns an iterator over all data in the data source.
     * @return An iterator
     */
    @NonNull
    protected abstract Iterator<E> iterateOnDataSource();
}
