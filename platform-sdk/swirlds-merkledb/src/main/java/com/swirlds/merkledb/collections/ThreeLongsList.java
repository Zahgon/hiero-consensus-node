// SPDX-License-Identifier: Apache-2.0
package com.swirlds.merkledb.collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Provides auto-expanding storage for triples of longs, up to some maximum capacity. The triples
 * are stored in "chunks" of configurable size, and retrieved by using an integer index.
 *
 * Allocated chunks are never released; but the existing chunks may be re-used by calling
 * {@link ThreeLongsList#clear()} and then storing more triples starting again at index 0.
 *
 * <b>Important:</b> This class is not thread-safe, and by default has a capacity of only 4k triples (12k total longs).
 */
public class ThreeLongsList {

    private static final int LONGS_PER_TRIPLE = 3;

    private static final int SECOND_LONG_OFFSET = 1;

    private static final int THIRD_LONG_OFFSET = 2;

    public static final int SMALL_MAX_TRIPLES = 4_000;

    public static final int SMALL_TRIPLES_PER_CHUNK = 1_000;

    private final int maxTriples;

    private final int triplesPerChunk;

    private final List<long[]> data = new ArrayList<>();

    private int numChunks = 0;

    private int nextIndex = 0;

    /**
     * Construct a new ThreeLongsList with the default max and initial capacities.
     */
    public ThreeLongsList() {
        this(SMALL_MAX_TRIPLES, SMALL_TRIPLES_PER_CHUNK);
    }

    /**
     * Construct a new ThreeLongsList with the given max capacity and default
     * initial triples per chunk.
     *
     * @param maxTriples
     * 		the maximum number of triplets that can be stored
     */
    public ThreeLongsList(final int maxTriples) {
        this(maxTriples, Math.min(maxTriples, SMALL_TRIPLES_PER_CHUNK));
    }

    /**
     * Construct a new ThreeLongsList with the given max capacity and triples per chunk.
     *
     * @param maxTriples
     * 		the maximum number of triplets that can be stored
     * @throws IllegalArgumentException
     * 		if triplesPerChunk is non-positive or greater than maxTriples
     */
    public ThreeLongsList(final int maxTriples, final int triplesPerChunk) {
        if (triplesPerChunk < 1 || maxTriples < triplesPerChunk) {
            throw new IllegalArgumentException("Cannot construct ThreeLongsList with " + maxTriples + " max triples and " + triplesPerChunk + " triples per chunk");
        }
        this.maxTriples = maxTriples;
        this.triplesPerChunk = triplesPerChunk;
    }

    public void add(final long l1, final long l2, final long l3) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long[] get(final int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T extends Throwable> void forEach(final ThreeLongFunction<T> handler) throws T {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int capacity() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Simple functional interface to process three longs. A Throwable of the given
     * type may be thrown.
     *
     * @param <T>
     *     Type of Throwable that may be thrown
     */
    @FunctionalInterface
    public interface ThreeLongFunction<T extends Throwable> {

        void process(long l1, long l2, long l3) throws T;
    }

    int getTriplesPerChunk() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
