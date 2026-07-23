// SPDX-License-Identifier: Apache-2.0
package org.hiero.base;

/**
 * This class is a convenience wrapper around for the java stack trace.
 */
public record StackTrace(StackTraceElement[] frames) {

    public static StackTrace getStackTrace() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static StackTrace getStackTrace(final Thread thread) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static StackTrace getStackTrace(final Throwable t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return a list of stack trace elements, less a few ignored frames at the beginning.
     *
     * @param frames
     * 		an array of frames
     * @param ignoredFrames
     * 		the number of frames to remove from the beginning
     * @return a new array that does not contain the ignored frames
     */
    private static StackTraceElement[] ignoreFrames(final StackTraceElement[] frames, final int ignoredFrames) {
        if (frames.length <= ignoredFrames) {
            return new StackTraceElement[0];
        }
        final StackTraceElement[] reducedFrames = new StackTraceElement[frames.length - ignoredFrames];
        System.arraycopy(frames, ignoredFrames, reducedFrames, 0, reducedFrames.length);
        return reducedFrames;
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
