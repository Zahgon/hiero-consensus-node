// SPDX-License-Identifier: Apache-2.0
package org.hiero.base;

import com.swirlds.base.utility.ToStringBuilder;
import java.util.Objects;

/**
 * An object wrapper for an int that allows it to mutate, unlike {@link Integer}. Similar to {@link ValueReference} but
 * for a primitive int with increment decrement functions included.
 */
public class IntReference {

    /**
     * the int value
     */
    private int value;

    /**
     * @param value the initial value of the int
     */
    public IntReference(final int value) {
        this.value = value;
    }

    public int get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void set(final int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void increment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void decrement() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean equalsInt(final int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(final Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
