// SPDX-License-Identifier: Apache-2.0
package org.hiero.base.concurrent.futures;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/**
 * Utility methods for working with {@link Future} instances.
 */
public final class FutureUtils {

    private FutureUtils() {
    }

    @NonNull
    public static <K, V> Map<K, V> awaitAll(@NonNull final Map<K, Future<V>> futures) throws ExecutionException, InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
