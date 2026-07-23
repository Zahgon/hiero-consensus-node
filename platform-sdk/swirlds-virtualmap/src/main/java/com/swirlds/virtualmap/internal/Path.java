// SPDX-License-Identifier: Apache-2.0
package com.swirlds.virtualmap.internal;

/**
 * A utility class with static methods for working with paths in the virtual tree. A path in the virtual tree
 * is efficiently represented as a single long. This works because internal nodes on the virtual tree always
 * have the same number of children, and that number is always a power of two. In the current implementation,
 * the virtual tree is strictly binary. Encoding the path as a long is critical to the overall performance
 * of the system.
 */
public final class Path {

    /**
     * A special constant that represents the Path of a root node. It isn't necessary
     * for this constant to be used, but it makes the code a little more readable.
     */
    public static final long ROOT_PATH = 0L;

    /**
     * A special constant that represents the first left child of the root not. It isn't
     * necessary, but helps clarify the code a little.
     */
    public static final long FIRST_LEFT_PATH = 1L;

    /**
     * Represents an invalid path. For example, the parent of a root node is an invalid path.
     * Operations on invalid paths return invalid paths.
     */
    // All 1's!
    public static final long INVALID_PATH = -1L;

    /**
     * The maximum "rank" in the tree. The "rank" is the level. A rank of 0 is for the root,
     * the first rank (rank 1) contains the left and right children of root, and so on. Since
     * the path is a long, and all longs are signed the max rank is 62. With some effort we may
     * be able to support negative longs, but this number of ranks is already so incredibly large
     * and beyond our scope, it should be OK.
     */
    public static final int MAX_RANK_VALUE = 62;

    /**
     * The max number of leading zeros that can be in a path. Defines an otherwise magic number.
     */
    private static final int MAX_NUMBER_OF_LEADING_ZEROS = 64;

    /**
     * The leading bit (before being shifted left (rank - 1) times) used by the getIndexInRank() method.
     */
    private static final long LEADING_BIT_FOR_INDEX_IN_RANK = 2L;

    /**
     * Disable creation of Path instances
     */
    private Path() {
    }

    // Gets the rank part of the pathId
    public static int getRank(long path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long getIndexInRank(final long path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long getPathForRankAndIndex(final int rank, final long index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isLeft(long path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isRight(long path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isFarRight(long path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long getParentPath(long path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long getGrandParentPath(final long path, final int levels) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long getChildPath(final long parentPath, final int childIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long getLeftChildPath(long path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long getLeftGrandChildPath(final long path, final int levels) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long getRightChildPath(long path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long getRightGrandChildPath(final long path, final int levels) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isInSubTree(final long parentPath, final long pathToCheck) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long getNextStep(final long thisPath, final long targetPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long getSiblingPath(long path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
