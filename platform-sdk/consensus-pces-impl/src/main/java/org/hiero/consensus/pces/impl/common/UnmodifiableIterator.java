// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.pces.impl.common;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Iterator;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * This class can be used to wrap an iterator that is modifiable to make it unmodifiable.
 *
 * @param <T>
 * 		the type of the object that the iterator walks over
 */
public class UnmodifiableIterator<T> implements Iterator<T> {

    private final Iterator<T> baseIterator;

    public UnmodifiableIterator(@NonNull final Iterator<T> baseIterator) {
        Objects.requireNonNull(baseIterator, "baseIterator must not be null");
        this.baseIterator = baseIterator;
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

    @Override
    public void forEachRemaining(final Consumer<? super T> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
