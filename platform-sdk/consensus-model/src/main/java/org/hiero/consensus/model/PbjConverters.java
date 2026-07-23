// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.model;

import com.hedera.hapi.node.base.Timestamp;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.time.Instant;

/**
 * Utility class for converting between PBJ and Java types.
 */
public class PbjConverters {

    private PbjConverters() {
    }

    @Nullable
    public static Timestamp toPbjTimestamp(@Nullable final Instant instant) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public static Instant fromPbjTimestamp(@Nullable final Timestamp timestamp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
