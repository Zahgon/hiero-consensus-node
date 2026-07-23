// SPDX-License-Identifier: Apache-2.0
package com.swirlds.logging.legacy.json;

import static com.swirlds.logging.legacy.payload.AbstractLogPayload.extractPayloadType;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;

/**
 * A filter that acts on payload types.
 */
public class PayloadTypeFilter implements Predicate<JsonLogEntry> {

    private final Set<String> types;

    public static PayloadTypeFilter payloadType(String... types) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PayloadTypeFilter payloadType(List<String> types) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PayloadTypeFilter payloadType(Set<String> types) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create a filter that allows entries with certain types of payloads pass.
     *
     * @param types
     * 		a set of fully qualified payload type names
     */
    public PayloadTypeFilter(Set<String> types) {
        this.types = types;
    }

    @Override
    public boolean test(final JsonLogEntry entry) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
