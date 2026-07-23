// SPDX-License-Identifier: Apache-2.0
package com.swirlds.base.state;

import edu.umd.cs.findbugs.annotations.NonNull;

/**
 * Describes an object that may be mutable or immutable.
 */
public interface Mutable {

    /**
     * Determines if an object is immutable or not.
     *
     * @return Whether is immutable or not
     */
    boolean isImmutable();

    default boolean isMutable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void throwIfImmutable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void throwIfImmutable(@NonNull final String errorMessage) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void throwIfMutable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void throwIfMutable(@NonNull final String errorMessage) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
