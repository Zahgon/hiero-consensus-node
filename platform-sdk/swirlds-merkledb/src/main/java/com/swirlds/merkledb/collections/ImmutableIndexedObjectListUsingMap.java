// SPDX-License-Identifier: Apache-2.0
package com.swirlds.merkledb.collections;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Collection;
import java.util.Collections;
import java.util.Objects;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.stream.Stream;

/**
 * An implementation of ImmutableIndexedObjectList that stores its objects in a {@link TreeMap}.
 *
 * Serves as a reference implementation to check correctness of {@link ImmutableIndexedObjectListUsingArray},
 * whose performance profile is better suited for production.
 *
 * @param <T>
 * 		the type of the IndexedObject in the list
 */
@SuppressWarnings("unused")
public class ImmutableIndexedObjectListUsingMap<T extends IndexedObject> implements ImmutableIndexedObjectList<T> {

    /**
     * Maps from self-reported index to list object.
     */
    private final SortedMap<Integer, T> dataMap;

    /**
     * Creates a new ImmutableIndexedObjectList from an existing array of objects.
     */
    public ImmutableIndexedObjectListUsingMap(final T[] objects) {
        Objects.requireNonNull(objects);
        final SortedMap<Integer, T> map = new TreeMap<>();
        for (final T object : objects) {
            if (object != null) {
                map.put(object.getIndex(), object);
            }
        }
        dataMap = Collections.unmodifiableSortedMap(map);
    }

    @Override
    public ImmutableIndexedObjectListUsingMap<T> withAddedObject(final T newT) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ImmutableIndexedObjectListUsingMap<T> withDeletedObjects(@NonNull final Collection<T> objectsToDelete) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T getLast() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T get(final int objectIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Stream<T> stream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private ImmutableIndexedObjectListUsingMap(final SortedMap<Integer, T> dataMap) {
        this.dataMap = dataMap;
    }

    @Override
    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
