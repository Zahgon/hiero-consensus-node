// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.spi.fees;

import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.HederaFunctionality;
import com.hedera.hapi.node.base.ResponseCodeEnum;
import com.hedera.hapi.node.state.token.Account;
import com.hedera.hapi.node.transaction.TransactionBody;
import com.hedera.node.app.spi.workflows.HandleContext;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;

/**
 * A fee charging strategy that validates all scenarios and charges no fees.
 */
public class NoopFeeCharging implements FeeCharging {

    public static final NoopFeeCharging UNIVERSAL_NOOP_FEE_CHARGING = new NoopFeeCharging(false);

    public static final NoopFeeCharging DISPATCH_ONLY_NOOP_FEE_CHARGING = new NoopFeeCharging(true);

    private final boolean bypassForExtraHandlerCharges;

    public NoopFeeCharging(final boolean bypassForExtraHandlerCharges) {
        this.bypassForExtraHandlerCharges = bypassForExtraHandlerCharges;
    }

    @Override
    public Validation validate(@NonNull final Account payer, @NonNull final AccountID creatorId, @NonNull final Fees fees, @NonNull final TransactionBody body, final boolean isDuplicate, @NonNull final HederaFunctionality function, @NonNull final HandleContext.TransactionCategory category) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Fees charge(@NonNull final AccountID payerId, @NonNull final Context ctx, @NonNull final Validation validation, @NonNull final Fees fees) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void refund(@NonNull final AccountID payerId, @NonNull final Context ctx, @NonNull final Fees fees) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean bypassForExtraHandlerCharges() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private record PassedValidation(boolean creatorDidDueDiligence, @Nullable ResponseCodeEnum maybeErrorStatus) implements Validation {

        private static final PassedValidation INSTANCE = new PassedValidation(true, null);
    }
}
