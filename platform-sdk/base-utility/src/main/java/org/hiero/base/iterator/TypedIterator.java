// SPDX-License-Identifier: Apache-2.0
package org.hiero.base.iterator;

import java.util.Iterator;
import java.util.Objects;

/**
 * A wrapper for an iterator that allows the exposed type to be a super type of the iterator provided.
 * <p>
 * Support for {@link #remove()} is the same as the iterator provided.
 *
 * @param <T>
 * 		the type to expose to callers
 */
public class TypedIterator<T> implements Iterator<T> {

    private final Iterator<? extends T> itr;

    /**
     * Creates a new instance.
     *
     * @param itr
     * 		the iterator to wrap
     * @throws NullPointerException in case {@code itr} parameter is {@code null}
     */
    public TypedIterator(final Iterator<? extends T> itr) {
        Objects.requireNonNull(itr, "itr must not be null");
        this.itr = itr;
    }

    @Override
    public boolean hasNext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T next() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
