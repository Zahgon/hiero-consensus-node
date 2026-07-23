// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.health;

import static com.swirlds.base.formatting.StringFormattingUtils.addLine;
import java.time.Duration;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Supplier;

/**
 * Utility methods for performing and reporting OS health checks.
 */
public final class OSHealthCheckUtils {

    private OSHealthCheckUtils() {
    }

    /**
     * The result of timing a supplier's execution.
     *
     * @param result
     * 		the result supplied by the supplier
     * @param duration
     * 		the duration the supplier took to complete
     * @param <R>
     * 		the type supplied by the supplier
     */
    public record SupplierResult<R>(R result, Duration duration) {
    }

    public static <R> SupplierResult<R> timeSupplier(final Supplier<R> supplierToMeasure, final long timeoutMillis) throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void reportHeader(final StringBuilder sb, final String name, final boolean passed) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
