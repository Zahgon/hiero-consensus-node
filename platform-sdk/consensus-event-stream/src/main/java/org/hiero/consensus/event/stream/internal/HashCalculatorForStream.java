// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.event.stream.internal;

import static com.swirlds.logging.legacy.LogMarker.OBJECT_STREAM;
import java.util.Objects;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.base.crypto.Cryptography;
import org.hiero.base.crypto.CryptographyProvider;
import org.hiero.base.crypto.RunningHashable;
import org.hiero.base.crypto.SerializableHashable;
import org.hiero.consensus.event.stream.AbstractLinkedObjectStream;
import org.hiero.consensus.event.stream.LinkedObjectStream;

/**
 * Accepts a SerializableRunningHashable object each time, calculates and sets its Hash
 * when nextStream is not null, pass this object to the next stream
 *
 * @param <T>
 * 		type of the objects
 */
public class HashCalculatorForStream<T extends RunningHashable & SerializableHashable> extends AbstractLinkedObjectStream<T> {

    /**
     * use this for all logging, as controlled by the optional data/log4j2.xml file
     */
    private static final Logger logger = LogManager.getLogger(HashCalculatorForStream.class);

    /**
     * Used for hashing
     */
    private static final Cryptography CRYPTOGRAPHY = CryptographyProvider.getInstance();

    public HashCalculatorForStream() {
    }

    public HashCalculatorForStream(LinkedObjectStream<T> nextStream) {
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
}
