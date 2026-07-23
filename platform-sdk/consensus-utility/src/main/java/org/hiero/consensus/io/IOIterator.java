// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.io;

import com.swirlds.base.utility.AutoCloseableNonThrowing;
import java.io.IOException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.function.Consumer;
import java.util.function.Function;

/**
 * Similar to an {@link Iterator} but throws IO exceptions.
 *
 * @param <T>
 * 		the type that is being iterated over
 */
public interface IOIterator<T> extends AutoCloseableNonThrowing {

    /**
     * Check if there is another object available. If this method returns true then {@link #next()} will
     * return a valid object without throwing. If this method returns false then {@link #next()} will throw
     * a {@link NoSuchElementException}.
     *
     * @return true if there is another object available
     * @throws IOException
     * 		if there is a problem reading the next object
     */
    boolean hasNext() throws IOException;

    /**
     * Get the next object if there is one available.
     *
     * @return the next object
     * @throws IOException
     * 		if there is a problem reading the next object
     * @throws NoSuchElementException
     * 		if {@link #hasNext()} returns false and this method is called
     */
    T next() throws IOException;

    default T peek() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void forEachRemaining(Consumer<? super T> action) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default <U> IOIterator<U> transform(final Function<T, U> converter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
