// SPDX-License-Identifier: Apache-2.0
package com.swirlds.logging.legacy.json;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;

/**
 * A filter that operates on log4j markers.
 */
public class HasMarkerFilter implements Predicate<JsonLogEntry> {

    private final Set<String> markers;

    public static HasMarkerFilter hasMarker(final String... markers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static HasMarkerFilter hasMarker(List<String> markerNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static HasMarkerFilter hasMarker(Set<String> markerNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create a filter that allows only certain markers to pass.
     *
     * @param markers
     * 		markers to be allowed by this filter
     */
    public HasMarkerFilter(final Set<String> markers) {
        this.markers = markers;
    }

    @Override
    public boolean test(final JsonLogEntry entry) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
