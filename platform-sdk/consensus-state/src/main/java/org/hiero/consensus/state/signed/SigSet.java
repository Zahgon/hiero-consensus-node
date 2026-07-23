// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.state.signed;

import com.hedera.hapi.platform.state.NodeIdSignaturePair;
import com.hedera.pbj.runtime.ParseException;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.hedera.pbj.runtime.io.stream.ReadableStreamingData;
import com.hedera.pbj.runtime.io.stream.WritableStreamingData;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.hiero.base.FastCopyable;
import org.hiero.base.crypto.Signature;
import org.hiero.base.crypto.SignatureType;
import org.hiero.consensus.model.node.NodeId;

/**
 * Signatures of the hash of a state.
 */
public class SigSet implements FastCopyable, Iterable<NodeId> {

    /**
     * The maximum allowed signature count. Used to prevent serialization DOS attacks.
     */
    public static final int MAX_SIGNATURE_COUNT = 1024;

    private final Map<NodeId, Signature> signatures = new HashMap<>();

    /**
     * Zero arg constructor.
     */
    public SigSet() {
    }

    /**
     * Copy constructor.
     *
     * @param that the sig set to copy
     */
    private SigSet(final SigSet that) {
        this.signatures.putAll(that.signatures);
    }

    public void addSignature(@NonNull final NodeId nodeId, @NonNull final Signature signature) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeSignature(@NonNull final NodeId nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public Signature getSignature(@NonNull final NodeId nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasSignature(@NonNull final NodeId nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public Iterator<NodeId> iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public List<NodeId> getSigningNodes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    @NonNull
    public SigSet copy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void serialize(@NonNull final WritableStreamingData out) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void deserialize(@NonNull final ReadableStreamingData in) throws IOException, ParseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
