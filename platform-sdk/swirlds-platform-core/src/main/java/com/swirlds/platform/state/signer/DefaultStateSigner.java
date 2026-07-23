// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.state.signer;

import com.hedera.hapi.platform.event.StateSignatureTransaction;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.Objects;
import org.hiero.base.crypto.Hash;
import org.hiero.consensus.crypto.PlatformSigner;
import org.hiero.consensus.state.signed.ReservedSignedState;

/**
 * A standard implementation of a {@link StateSigner}.
 */
public class DefaultStateSigner implements StateSigner {

    /**
     * An object responsible for signing states with this node's key.
     */
    private final PlatformSigner signer;

    /**
     * Constructor.
     *
     * @param signer      an object responsible for signing states with this node's key
     */
    public DefaultStateSigner(@NonNull final PlatformSigner signer) {
        this.signer = Objects.requireNonNull(signer);
    }

    @Override
    @Nullable
    public StateSignatureTransaction signState(@NonNull final ReservedSignedState reservedSignedState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
