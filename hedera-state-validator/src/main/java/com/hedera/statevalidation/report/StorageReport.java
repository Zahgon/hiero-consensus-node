// SPDX-License-Identifier: Apache-2.0
package com.hedera.statevalidation.report;

/**
 * Represents a report for a specific storage type, containing details about key range, size, waste, and duplicates.
 */
public class StorageReport {

    private long minKey;

    private long maxKey;

    private long onDiskSizeInMb;

    private long numberOfStorageFiles;

    private double wastePercentage;

    private long duplicateItems;

    private long itemCount;

    public long minKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMinKey(final long minKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long maxKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMaxKey(final long maxKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long onDiskSizeInMb() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOnDiskSizeInMb(final long onDiskSizeInMb) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long numberOfStorageFiles() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNumberOfStorageFiles(final long numberOfStorageFiles) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double wastePercentage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setWastePercentage(final double wastePercentage) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long duplicateItems() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDuplicateItems(final long duplicateItems) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long itemCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setItemCount(final long itemCount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
