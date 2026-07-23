// SPDX-License-Identifier: Apache-2.0
package com.swirlds.virtualmap.internal.pipeline;

import java.util.function.Predicate;

/**
 * <p>
 * A simple linked list implementation that exposes the actual links to the user. Adding elements and removing elements
 * are thread safe with respect to iteration. Adding and removing elements are not thread safe with respect to other
 * add/remove operations.
 * </p>
 *
 * <p>
 * This class was specially designed to meet an algorithmic need by {@link VirtualPipeline}. This class needs a list
 * of elements with the following properties:
 * </p>
 *
 * <ul>
 * <li>
 * forward/backward movement during traversal
 * </li>
 * <li>
 * the ability to remove an element in the middle of the list in O(1) time during traversal
 * </li>
 * <li>
 * thread safety between modification and traversal
 * </li>
 * </ul>
 *
 * @param <T>
 * 		the type of the thing in the list
 */
class PipelineList<T> {

    private PipelineListNode<T> first;

    private PipelineListNode<T> last;

    private int size;

    PipelineList() {
    }

    synchronized PipelineListNode<T> getFirst() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    synchronized void add(final T value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    synchronized void remove(final PipelineListNode<T> node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    synchronized boolean testAll(final Predicate<T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    synchronized int getSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
