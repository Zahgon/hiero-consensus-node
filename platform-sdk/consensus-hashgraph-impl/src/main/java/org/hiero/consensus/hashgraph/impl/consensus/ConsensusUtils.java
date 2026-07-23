// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.hashgraph.impl.consensus;

import static org.hiero.consensus.model.hashgraph.ConsensusConstants.MIN_TRANS_TIMESTAMP_INCR_NANOS;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.time.Instant;
import org.hiero.base.crypto.CryptoConstants;
import org.hiero.consensus.hashgraph.impl.EventImpl;
import org.hiero.consensus.model.event.Event;

/**
 * Various utility methods used by {@link ConsensusImpl}
 */
public final class ConsensusUtils {

    private ConsensusUtils() {
    }

    public static boolean coin(@NonNull final Event event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static Instant calcMinTimestampForNextEvent(@NonNull final Instant lastTransTimestamp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static byte[] generateWhitening(@NonNull final Iterable<EventImpl> judges) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
