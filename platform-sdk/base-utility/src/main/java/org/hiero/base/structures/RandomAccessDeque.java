// SPDX-License-Identifier: Apache-2.0
package org.hiero.base.structures;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * <p>
 * A queue of objects. Supports O(1) operations to add or remove elements from the front/back of the queue
 * (as long as there is capacity) and O(1) operations for random access/update.
 * </p>
 *
 * <p>
 * This data structure is not thread safe.
 * </p>
 *
 * @param <T>
 * 		the type of data stored in the queue
 */
public class RandomAccessDeque<T> implements Iterable<T> {

    private static final int DEFAULT_CAPACITY = 1024;

    /**
     * Stores all objects in the deque. Is replaced with a
     * new and larger array when deque runs out of capacity.
     */
    private Object[] data;

    /**
     * The total number of elements in the deque.
     */
    private int size;

    /**
     * The index into {@link #data} where the first element in the deque can be found if {@link #size} is nonzero.
     * If {@link #size} is zero then this will be equal to {@link #nextIndex}.
     */
    private int firstIndex;

    /**
     * The index into {@link #data} where the next element added to the end of the deque will be written.
     * If the {@link #size} is nonzero, then nextIndex-1 will be the index into {@link #data} where the last element
     * in the deque can be found.
     */
    private int nextIndex;

    /**
     * Create a new queue.
     */
    public RandomAccessDeque() {
        this(DEFAULT_CAPACITY);
    }

    /**
     * Create a new queue.
     *
     * @param capacity
     * 		the capacity of the queue
     */
    public RandomAccessDeque(final int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("capacity must be greater than 0, requested capacity is " + capacity);
        }
        data = new Object[capacity];
    }

    /**
     * Copy the buffer into a new larger buffer, expanding the current capacity.
     */
    private void expand() {
        final Object[] newData = new Object[data.length * 2];
        int firstSegmentLength = data.length - firstIndex;
        int secondSegmentLength = data.length - firstSegmentLength;
        System.arraycopy(data, firstIndex, newData, 0, firstSegmentLength);
        System.arraycopy(data, 0, newData, firstSegmentLength, secondSegmentLength);
        firstIndex = 0;
        nextIndex = data.length;
        data = newData;
    }

    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isFull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addFirst(final T element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addLast(final T value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T removeFirst() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T removeLast() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public T get(final int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T getFirst() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T getLast() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public T set(final int index, final T value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterator<T> iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Iterator<T> iterator(final int startingIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
