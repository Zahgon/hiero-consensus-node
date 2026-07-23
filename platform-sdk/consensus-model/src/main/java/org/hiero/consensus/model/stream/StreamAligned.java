// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.model.stream;

/**
 * Describes an object that requires specific alignment within a stream.
 * Linguistically similar to, but in no way actually related to "streamlined".
 */
public interface StreamAligned {

    long NO_ALIGNMENT = Long.MIN_VALUE;

    default long getStreamAlignment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
