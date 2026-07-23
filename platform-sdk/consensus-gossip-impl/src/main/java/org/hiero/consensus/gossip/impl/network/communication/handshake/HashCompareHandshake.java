// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.gossip.impl.network.communication.handshake;

import static com.swirlds.logging.legacy.LogMarker.EXCEPTION;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.io.IOException;
import java.util.Objects;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.base.crypto.Hash;
import org.hiero.base.io.SelfSerializable;
import org.hiero.consensus.gossip.impl.network.Connection;
import org.hiero.consensus.gossip.impl.network.NetworkProtocolException;
import org.hiero.consensus.gossip.impl.network.protocol.ProtocolRunnable;

/**
 * Exchanges a hash with the peer, either throws a {@link HandshakeException} or logs an error if the hashes
 * do not match
 */
public class HashCompareHandshake implements ProtocolRunnable {

    private static final Logger logger = LogManager.getLogger(HashCompareHandshake.class);

    /**
     * This node's hash
     */
    private final Hash hash;

    /**
     * Whether an exception should be thrown if there is a mismatch during the handshake
     */
    private final boolean throwOnMismatch;

    /**
     * Constructor
     *
     * @param hash            this node's hash
     * @param throwOnMismatch if set to true, the protocol will throw an exception on a mismatch.
     *                        if set to false, it will log an error and continue
     */
    public HashCompareHandshake(@Nullable final Hash hash, final boolean throwOnMismatch) {
        this.hash = hash;
        this.throwOnMismatch = throwOnMismatch;
    }

    @Override
    public void runProtocol(@NonNull final Connection connection) throws NetworkProtocolException, IOException, InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
