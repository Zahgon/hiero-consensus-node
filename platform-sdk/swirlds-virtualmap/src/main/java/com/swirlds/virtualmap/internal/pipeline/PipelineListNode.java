// SPDX-License-Identifier: Apache-2.0
package com.swirlds.virtualmap.internal.pipeline;

/**
 * A single link in a {@link PipelineList}.
 *
 * @param <T>
 * 		the type of the data contained
 */
class PipelineListNode<T> {

    private final T value;

    private PipelineListNode<T> previous;

    private PipelineListNode<T> next;

    PipelineListNode(final T value) {
        this.value = value;
    }

    T getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    synchronized PipelineListNode<T> getPrevious() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    synchronized PipelineListNode<T> getNext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    synchronized void remove() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    synchronized void addNext(final PipelineListNode<T> nextNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
