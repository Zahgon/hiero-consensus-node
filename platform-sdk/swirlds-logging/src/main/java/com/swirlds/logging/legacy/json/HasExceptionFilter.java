// SPDX-License-Identifier: Apache-2.0
package com.swirlds.logging.legacy.json;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;

/**
 * A filter that operates on exceptions.
 */
public class HasExceptionFilter implements Predicate<JsonLogEntry> {

    private final Set<String> exceptionTypes;

    public static HasExceptionFilter hasException(final String... exceptionTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static HasExceptionFilter hasException(final List<String> exceptionTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static HasExceptionFilter hasException(final Set<String> exceptionTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create a filter that catches only specific exception types.
     *
     * @param exceptionTypes
     * 		a list of exception type names. Exact matches only, does not consider inheritance.
     */
    public HasExceptionFilter(final Set<String> exceptionTypes) {
        this.exceptionTypes = exceptionTypes;
    }

    @Override
    public boolean test(final JsonLogEntry entry) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
