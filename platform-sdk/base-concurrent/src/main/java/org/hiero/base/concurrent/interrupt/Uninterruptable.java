// SPDX-License-Identifier: Apache-2.0
package org.hiero.base.concurrent.interrupt;

import static com.swirlds.logging.legacy.LogMarker.EXCEPTION;
import static java.util.concurrent.TimeUnit.MILLISECONDS;
import com.swirlds.base.function.CheckedConsumer;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.time.Duration;
import java.util.Objects;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * <p>
 * Utility class for converting interruptable methods into uninterruptable methods.
 * </p>
 *
 * <p>
 * WITH GREAT POWER COMES GREAT RESPONSIBILITY. It's really easy to shoot yourself in the foot with these methods. Be
 * EXTRA confident that you understand the big picture on any thread where you use one of these methods. Incorrectly
 * handing an interrupt can cause a lot of headache.
 * </p>
 */
public final class Uninterruptable {

    private static final Logger logger = LogManager.getLogger(Uninterruptable.class);

    private Uninterruptable() {
    }

    public static void retryIfInterrupted(@NonNull final InterruptableRunnable action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public static <T> T retryIfInterrupted(@NonNull final InterruptableSupplier<T> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void abortIfInterrupted(@NonNull final InterruptableRunnable action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void abortAndLogIfInterrupted(@NonNull final InterruptableRunnable action, @NonNull final String errorMessage) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> void abortAndLogIfInterrupted(@NonNull final CheckedConsumer<T, InterruptedException> consumer, @Nullable final T object, @NonNull final String errorMessage) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void abortAndThrowIfInterrupted(@NonNull final InterruptableRunnable action, @NonNull final String errorMessage) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> void abortAndThrowIfInterrupted(@NonNull final CheckedConsumer<T, InterruptedException> consumer, @Nullable final T object, @NonNull final String errorMessage) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void tryToSleep(@NonNull final Duration duration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
