// SPDX-License-Identifier: Apache-2.0
package org.hiero.hapi.fees;

import com.hedera.hapi.node.base.Key;
import edu.umd.cs.findbugs.annotations.NonNull;

/**
 * Utility class for key-related fee calculations per HIP-1261.
 */
public final class FeeKeyUtils {

    private FeeKeyUtils() {
        // Utility class
    }

    public static long countKeys(@NonNull final Key key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
