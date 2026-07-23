// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.event.stream;

import static com.swirlds.logging.legacy.LogMarker.OBJECT_STREAM;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.base.crypto.Cryptography;
import org.hiero.base.crypto.CryptographyProvider;
import org.hiero.base.crypto.Hash;
import org.hiero.base.crypto.RunningHashable;
import org.hiero.base.crypto.SerializableHashable;

/**
 * Accepts a SerializableRunningHashable object each time, calculates and sets its runningHash
 * when nextStream is not null, pass this object to the next stream
 *
 * @param <T>
 * 		type of the objects
 */
public class RunningHashCalculatorForStream<T extends RunningHashable & SerializableHashable> extends AbstractLinkedObjectStream<T> {

    /**
     * use this for all logging, as controlled by the optional data/log4j2.xml file
     */
    private static final Logger logger = LogManager.getLogger(RunningHashCalculatorForStream.class);

    /**
     * Used for hashing
     */
    private static final Cryptography cryptography = CryptographyProvider.getInstance();

    /**
     * current running Hash
     */
    private Hash runningHash;

    public RunningHashCalculatorForStream() {
    }

    public RunningHashCalculatorForStream(final LinkedObjectStream<T> nextStream) {
        super(nextStream);
    }

    @Override
    public void addObject(T t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Hash getRunningHash() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setRunningHash(final Hash hash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
