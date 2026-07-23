// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.recovery.internal;

import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Path;
import java.util.NoSuchElementException;
import org.hiero.base.crypto.Hash;
import org.hiero.base.io.SelfSerializable;
import org.hiero.consensus.io.IOIterator;
import org.hiero.consensus.model.event.CesEvent;

/**
 * An iterator that walks over events in a single event stream file.
 */
public class EventStreamSingleFileIterator implements IOIterator<CesEvent> {

    private final ObjectStreamIterator<SelfSerializable> iterator;

    private final Hash startHash;

    private Hash endHash;

    private boolean finished;

    private final boolean toleratePartialFile;

    /**
     * The path to the file being iterated over
     */
    private final Path filePath;

    /**
     * Create an iterator that walks over an event stream file.
     *
     * @param objectStreamFile    the file
     * @param toleratePartialFile if true then allow the event stream file to end abruptly (possibly mid-event), and
     *                            return all events that are complete within the stream. If false then throw if the file
     *                            is incomplete.
     * @throws IOException if there is an error reading the file
     */
    public EventStreamSingleFileIterator(final Path objectStreamFile, final boolean toleratePartialFile) throws IOException {
        this.toleratePartialFile = toleratePartialFile;
        this.filePath = objectStreamFile;
        this.iterator = new ObjectStreamIterator<>(new FileInputStream(objectStreamFile.toFile()), toleratePartialFile);
        // First thing in the stream is a hash
        if (!iterator.hasNext()) {
            this.startHash = null;
            throw new IOException("event stream file `%s` has no objects".formatted(filePath));
        }
        final SelfSerializable firstObject = iterator.next();
        if (firstObject != null && firstObject.getClassId() != Hash.CLASS_ID) {
            throw new IOException("Illegal object in event stream file `%s` at position 0, expected a Hash: ".formatted(filePath) + firstObject.getClass());
        }
        this.startHash = (Hash) firstObject;
        // An event stream is required to have at least 1 event to be considered valid
        if (!hasNext()) {
            throw new IOException("event stream file `%s` does not contain any events".formatted(filePath));
        }
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasNext() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CesEvent peek() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CesEvent next() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Hash getStartHash() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Hash getEndHash() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getBytesRead() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isDamaged() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
