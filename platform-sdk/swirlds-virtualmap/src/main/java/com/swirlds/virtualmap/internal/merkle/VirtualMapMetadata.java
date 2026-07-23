// SPDX-License-Identifier: Apache-2.0
package com.swirlds.virtualmap.internal.merkle;

import static com.swirlds.virtualmap.datasource.VirtualDataSource.INVALID_PATH;
import com.swirlds.base.utility.ToStringBuilder;
import com.swirlds.virtualmap.VirtualMap;
import com.swirlds.virtualmap.internal.Path;
import java.util.Objects;

/**
 * Contains state for a {@link VirtualMap}. This state is stored in memory. When an instance of {@link VirtualMap}
 * is serialized, it's stored as one of the key-value pairs.
 */
public class VirtualMapMetadata {

    /**
     * The path of the very first leaf in the tree. Can be -1 if there are no leaves.
     */
    private long firstLeafPath;

    /**
     * The path of the very last leaf in the tree. Can be -1 if there are no leaves.
     */
    private long lastLeafPath;

    /**
     * Create a new {@link VirtualMapMetadata}.
     */
    public VirtualMapMetadata() {
        firstLeafPath = INVALID_PATH;
        lastLeafPath = INVALID_PATH;
    }

    /**
     * Create a new {@link VirtualMapMetadata}.
     */
    public VirtualMapMetadata(final long firstLeafPath, final long lastLeafPath) {
        this.firstLeafPath = firstLeafPath;
        this.lastLeafPath = lastLeafPath;
    }

    /**
     * Create a new {@link VirtualMapMetadata}.
     */
    public VirtualMapMetadata(final long stateSize) {
        if (stateSize == 0) {
            firstLeafPath = INVALID_PATH;
            lastLeafPath = INVALID_PATH;
        }
        if (stateSize == 1) {
            firstLeafPath = 1;
            lastLeafPath = 1;
        } else {
            firstLeafPath = stateSize - 1;
            lastLeafPath = firstLeafPath + stateSize - 1;
        }
    }

    /**
     * Copy constructor.
     */
    private VirtualMapMetadata(final VirtualMapMetadata virtualMapMetadata) {
        firstLeafPath = virtualMapMetadata.getFirstLeafPath();
        lastLeafPath = virtualMapMetadata.getLastLeafPath();
    }

    public long getFirstLeafPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFirstLeafPath(final long path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getLastLeafPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLastLeafPath(final long path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPaths(final long firstLeafPath, final long lastLeafPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public VirtualMapMetadata copy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
