// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.exceptions;

import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.io.IOException;
import java.net.SocketException;

/**
 * This is a collection of static utility methods, such as for comparing and deep cloning of arrays.
 */
public final class ThrowableUtilities {

    private ThrowableUtilities() {
    }

    public static boolean isOrCausedBySocketException(@Nullable final Throwable ex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isCausedByIOException(@Nullable final Exception e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isRootCauseSuppliedType(@Nullable final Throwable t, @NonNull final Class<? extends Throwable> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean hasAnyCauseSuppliedType(@NonNull final Throwable throwable, @NonNull final Class<? extends Throwable> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
