// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.pces.impl.common;

import java.util.Arrays;

/**
 * The version of the file format used to serialize preconsensus events.
 */
public enum PcesFileVersion {

    /**
     * The version of the file format that serializes events as protobuf.
     */
    PROTOBUF_EVENTS(2);

    private final int versionNumber;

    PcesFileVersion(final int versionNumber) {
        this.versionNumber = versionNumber;
    }

    public int getVersionNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int currentVersionNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PcesFileVersion fromVersionNumber(final int versionNumber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
