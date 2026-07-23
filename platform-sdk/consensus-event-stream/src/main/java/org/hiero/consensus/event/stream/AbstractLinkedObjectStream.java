// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.event.stream;

import java.util.Objects;
import org.hiero.base.crypto.Hash;
import org.hiero.base.crypto.RunningHashable;
import org.hiero.base.crypto.SerializableHashable;

/**
 * This abstract class implements boiler plate functionality for a {@link LinkedObjectStream}.
 *
 * @param <T>
 * 		type of the objects to be processed by this stream
 */
public abstract class AbstractLinkedObjectStream<T extends RunningHashable & SerializableHashable> implements LinkedObjectStream<T> {

    private LinkedObjectStream<T> nextStream;

    protected AbstractLinkedObjectStream() {
    }

    protected AbstractLinkedObjectStream(final LinkedObjectStream<T> nextStream) {
        this();
        this.nextStream = nextStream;
    }

    @Override
    public void setRunningHash(final Hash hash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addObject(T t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
