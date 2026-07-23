// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.tss;

import static java.util.Objects.requireNonNull;
import com.hedera.node.app.blocks.BlockHashSigner;
import com.hedera.node.app.hints.impl.BlockHashSigning;
import com.hedera.node.app.hints.impl.RsaContext;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.concurrent.ConcurrentMap;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * A {@link BlockHashSigner} that delegates succinct signature requests and directly orchestrates RSA
 * list-of-partial-signature requests.
 */
public class DualBlockHashSigner implements BlockHashSigner {

    private static final Logger log = LogManager.getLogger(DualBlockHashSigner.class);

    private final RsaContext rsaContext;

    private final ConcurrentMap<Bytes, BlockHashSigning> rsaSignings;

    private final TssSubmissions submissions;

    private final BlockHashSigner succinctSignatureDelegate;

    public DualBlockHashSigner(@NonNull final RsaContext rsaContext, @NonNull final ConcurrentMap<Bytes, BlockHashSigning> rsaSignings, @NonNull final TssSubmissions submissions, @NonNull final BlockHashSigner succinctSignatureDelegate) {
        this.rsaContext = requireNonNull(rsaContext);
        this.rsaSignings = requireNonNull(rsaSignings);
        this.submissions = requireNonNull(submissions);
        this.succinctSignatureDelegate = requireNonNull(succinctSignatureDelegate);
    }

    @Override
    public boolean isReady() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Attempt sign(@NonNull final Bytes blockHash, @NonNull final Request request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
