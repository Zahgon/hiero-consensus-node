// SPDX-License-Identifier: Apache-2.0
package com.swirlds.logging.legacy;

import java.io.IOException;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;
import java.util.function.Predicate;

/**
 * An object that is able to read a swirlds log.
 */
public abstract class SwirldsLogReader<T> {

    /**
     * Contains a list of operations that are performed on each entry if a filter is passed.
     */
    private final List<FilterActionPair<T>> actions;

    /**
     * Create a new log reader.
     */
    public SwirldsLogReader() {
        this.actions = new LinkedList<>();
    }

    /**
     * Extract the next entry from the log source (e.g. a log file).
     */
    protected abstract T readNextEntry() throws IOException;

    public List<T> collect(final Predicate<T> filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<T> collect(final Predicate<T> filter, int limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AtomicInteger count(final Predicate<T> filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addAction(final Predicate<T> filter, final Consumer<T> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T nextEntry() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T nextEntry(final Predicate<T> filter) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void readFully() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
