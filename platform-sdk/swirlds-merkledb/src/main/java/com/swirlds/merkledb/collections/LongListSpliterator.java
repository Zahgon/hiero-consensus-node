// SPDX-License-Identifier: Apache-2.0
package com.swirlds.merkledb.collections;

import java.util.Comparator;
import java.util.Objects;
import java.util.Spliterator;
import java.util.function.LongConsumer;

/**
 * A Spliterator.OfLong based on long array spliterator.
 */
final class LongListSpliterator implements Spliterator.OfLong {

    private final LongList longList;

    /**
     * One past the last usable index.
     */
    private final long fence;

    /**
     * The current index, modified on advance and split.
     */
    private long index;

    /**
     * Creates a spliterator covering the given OffHeapLongList
     *
     * @param longList
     * 		the long list
     */
    public LongListSpliterator(final LongList longList) {
        this(longList, 0, longList.size());
    }

    /**
     * Creates a spliterator covering the given OffHeapLongList and range
     *
     * @param longList
     * 		the long list
     * @param origin
     * 		the least index (inclusive) to cover
     * @param fence
     * 		one past the greatest index to cover
     */
    public LongListSpliterator(final LongList longList, final long origin, final long fence) {
        this.longList = longList;
        this.index = origin;
        this.fence = fence;
    }

    @Override
    public OfLong trySplit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void forEachRemaining(final LongConsumer action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean tryAdvance(LongConsumer action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long estimateSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int characteristics() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Comparator<? super Long> getComparator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
