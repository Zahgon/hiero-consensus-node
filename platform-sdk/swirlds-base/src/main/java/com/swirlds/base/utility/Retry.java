// SPDX-License-Identifier: Apache-2.0
package com.swirlds.base.utility;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.time.Duration;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;

/**
 * Utility class that provides a method to retry a given operation until a specified condition is met or the maximum
 * number of attempts have been exhausted. Methods may support an optional delay between each retry attempt.
 */
public final class Retry {

    /**
     * The default delay between retry attempts.
     */
    static final Duration DEFAULT_RETRY_DELAY = Duration.ofMillis(500);

    /**
     * The default amount of time to wait for the file, directory, block device, or symlink to be available.
     */
    static final Duration DEFAULT_WAIT_TIME = Duration.ofSeconds(10);

    /**
     * Private constructor to prevent utility class instantiation.
     */
    private Retry() {
    }

    public static <T> boolean check(@NonNull final Function<T, Boolean> checkFn, @NonNull final T value, @NonNull final Duration maxWaitTime, @NonNull final Duration retryDelay) throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> boolean check(@NonNull final Function<T, Boolean> checkFn, @NonNull final T value, final int maxAttempts, final long delayMs) throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T, R> R resolve(@NonNull final ThrowableFunction<T, R> resolveFn, @NonNull final T value, @NonNull final Duration maxWaitTime, @NonNull final Duration retryDelay) throws InterruptedException, ExecutionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T, R> R resolve(@NonNull final ThrowableFunction<T, R> resolveFn, @NonNull final T value, final int maxAttempts, final long delayMs) throws InterruptedException, ExecutionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
