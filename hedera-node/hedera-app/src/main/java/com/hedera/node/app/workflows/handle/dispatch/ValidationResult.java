// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.workflows.handle.dispatch;

import static com.hedera.hapi.node.base.ResponseCodeEnum.DUPLICATE_TRANSACTION;
import static com.hedera.node.app.workflows.handle.dispatch.DispatchValidator.DuplicateStatus;
import static com.hedera.node.app.workflows.handle.dispatch.DispatchValidator.DuplicateStatus.DUPLICATE;
import static com.hedera.node.app.workflows.handle.dispatch.DispatchValidator.DuplicateStatus.NO_DUPLICATE;
import static com.hedera.node.app.workflows.handle.dispatch.DispatchValidator.ServiceFeeStatus;
import static com.hedera.node.app.workflows.handle.dispatch.DispatchValidator.ServiceFeeStatus.CAN_PAY_SERVICE_FEE;
import static com.hedera.node.app.workflows.handle.dispatch.DispatchValidator.ServiceFeeStatus.UNABLE_TO_PAY_SERVICE_FEE;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.ResponseCodeEnum;
import com.hedera.hapi.node.state.token.Account;
import com.hedera.node.app.spi.fees.FeeCharging.Validation;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;

/**
 * A report of errors that occurred during the processing of a transaction. This records the errors including the
 * creator error, the payer error, and whether the payer was unable to pay the service fee. It also records whether
 * the transaction is a duplicate.
 * @param creatorId the creator account ID, should be non-null
 * @param creatorError the creator error, can be null if there is no creator error
 * @param payer the payer account, can be null if there is no payer account for contract operations. It can be a token address.
 * @param payerError the final determined payer error, if any
 * @param serviceFeeStatus whether the payer was unable to pay the service fee
 * @param duplicateStatus whether the transaction is a duplicate
 */
public record ValidationResult(@NonNull AccountID creatorId, @Nullable ResponseCodeEnum creatorError, @Nullable Account payer, @Nullable ResponseCodeEnum payerError, @NonNull ServiceFeeStatus serviceFeeStatus, @NonNull DuplicateStatus duplicateStatus) implements Validation {

    @Override
    public boolean creatorDidDueDiligence() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public ResponseCodeEnum maybeErrorStatus() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static ValidationResult newCreatorError(@NonNull AccountID creatorId, @NonNull ResponseCodeEnum creatorError) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static ValidationResult newPayerDuplicateError(@NonNull final AccountID creatorId, @NonNull final Account payer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static ValidationResult newPayerUniqueError(@NonNull final AccountID creatorId, @NonNull final Account payer, @NonNull final ResponseCodeEnum payerError) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ValidationResult newPayerError(@NonNull final AccountID creatorId, @NonNull final Account payer, @NonNull final ResponseCodeEnum payerError, @NonNull final ServiceFeeStatus serviceFeeStatus, final boolean isDuplicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static ValidationResult newPayerError(@NonNull final AccountID creatorId, @NonNull final Account payer, @NonNull final ResponseCodeEnum payerError, @NonNull final ServiceFeeStatus serviceFeeStatus, @NonNull final DuplicateStatus duplicateStatus) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static ValidationResult newSuccess(@NonNull final AccountID creatorId, @NonNull final Account payer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static ValidationResult newSuccess(@NonNull final AccountID creatorId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static ValidationResult newGenesisWaiver(@NonNull final AccountID creatorId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSuccess() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isCreatorError() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isPayerError() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public ResponseCodeEnum payerErrorOrThrow() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public ResponseCodeEnum creatorErrorOrThrow() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public ValidationResult withoutServiceFee() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
