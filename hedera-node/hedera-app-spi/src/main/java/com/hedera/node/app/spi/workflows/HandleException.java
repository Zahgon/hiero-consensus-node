// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.spi.workflows;

import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.ResponseCodeEnum;
import com.hedera.node.app.spi.fees.FeeCharging;
import com.hedera.node.app.spi.workflows.record.StreamBuilder;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;

/**
 * A runtime exception that wraps a {@link ResponseCodeEnum} status. Thrown by
 * components in the {@code handle} workflow to signal a transaction has reached
 * an unsuccessful outcome.
 *
 * <p>In general, this exception is <i>not</i> appropriate to throw when code
 * detects an internal error. Instead, use {@link IllegalStateException} or
 * {@link IllegalArgumentException} as appropriate.
 */
public class HandleException extends RuntimeException {

    private final ResponseCodeEnum status;

    @Nullable
    private final OnRollback onRollback;

    /**
     * A callback that can dispatch child transactions while replaying rollback side effects.
     */
    @FunctionalInterface
    public interface ChildDispatch {

        <T extends StreamBuilder> T dispatch(@NonNull DispatchOptions<T> options);
    }

    /**
     * A callback that replays side effects after a failed dispatch has been rolled back.
     */
    @FunctionalInterface
    public interface OnRollback {

        void replay(@NonNull FeeCharging.Context feeChargingContext, @NonNull HandleContext context);
    }

    public HandleException(final ResponseCodeEnum status) {
        this(status, null);
    }

    public HandleException(@NonNull final ResponseCodeEnum status, @Nullable final OnRollback onRollback) {
        super(status.protoName());
        this.status = requireNonNull(status);
        this.onRollback = onRollback;
    }

    public void maybeReplay(@NonNull final FeeCharging.Context feeChargingContext, @NonNull HandleContext handleContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    // Suppressing the warning that this method is not synchronized as its parent.
    // Since the method will only throw an error there is no need for synchronization
    @SuppressWarnings("java:S3551")
    public Throwable initCause(Throwable cause) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ResponseCodeEnum getStatus() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void validateTrue(final boolean flag, final ResponseCodeEnum errorStatus) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void validateFalse(final boolean flag, final ResponseCodeEnum errorStatus) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
