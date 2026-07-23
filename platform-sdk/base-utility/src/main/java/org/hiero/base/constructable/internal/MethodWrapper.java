// SPDX-License-Identifier: Apache-2.0
package org.hiero.base.constructable.internal;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Objects;

/**
 * Used as a wrapper for a {@link Method} to compare if the methods have the same signature
 */
public record MethodWrapper(Method method) {

    @Override
    public boolean equals(final Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
