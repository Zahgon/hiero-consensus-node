// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.gui.internal;

/**
 * Metadata for an event that is part of a branched event.
 * <p>
 * This metadata contains the index of the branch and the generation of the event.
 */
public record BranchedEventMetadata(Integer branchIndex, Long generation) {

    public Long getGeneration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
