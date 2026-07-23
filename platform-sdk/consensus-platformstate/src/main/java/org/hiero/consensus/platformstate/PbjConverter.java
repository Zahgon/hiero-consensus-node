// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.platformstate;

import static java.util.Objects.requireNonNull;
import static org.hiero.consensus.model.PbjConverters.toPbjTimestamp;
import com.hedera.hapi.platform.state.PlatformState;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Optional;
import org.hiero.base.crypto.Hash;

/**
 * This class handles conversion from PBJ objects related to the platform state to the corresponding Java objects, and vice versa.
 */
public final class PbjConverter {

    @NonNull
    public static com.hedera.hapi.platform.state.PlatformState toPbjPlatformState(@NonNull final PlatformStateAccessor accessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static com.hedera.hapi.platform.state.PlatformState toPbjPlatformState(@NonNull final com.hedera.hapi.platform.state.PlatformState previousState, @NonNull final PlatformStateValueAccumulator accumulator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private PbjConverter() {
        // empty
    }
}
