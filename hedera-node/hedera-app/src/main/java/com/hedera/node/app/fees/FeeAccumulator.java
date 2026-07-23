// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.fees;

import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.node.app.service.token.api.FeeStreamBuilder;
import com.hedera.node.app.service.token.api.TokenServiceApi;
import com.hedera.node.app.spi.fees.Fees;
import com.hedera.node.app.spi.workflows.record.StreamBuilder;
import com.hedera.node.app.workflows.handle.stack.SavepointStackImpl;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.HashMap;
import java.util.Map;
import java.util.function.LongConsumer;
import java.util.function.ObjLongConsumer;

/**
 * Accumulates fees for a given transaction. They can either be charged to a payer account, ore refunded to a receiver
 * account.
 */
public class FeeAccumulator {

    private final TokenServiceApi tokenApi;

    private final FeeStreamBuilder feeStreamBuilder;

    private final LongConsumer onNodeFeeCharged;

    private final LongConsumer onNodeFeeRefunded;

    @Nullable
    private AccountID nodeAccountId;

    @Nullable
    private AccountID primaryPayerId;

    private long primaryRefundableNodeFee;

    private long primaryRefundableNonNodeFee;

    @Nullable
    private Map<AccountID, RefundableFees> overflowRefundableFees;

    /**
     * Creates a new instance of {@link FeeAccumulator}.
     *
     * @param tokenApi the {@link TokenServiceApi} to use to charge and refund fees.
     * @param feeStreamBuilder the {@link FeeStreamBuilder} to record any changes
     * @param stack the {@link SavepointStackImpl} to use to manage savepoints
     */
    public FeeAccumulator(@NonNull final TokenServiceApi tokenApi, @NonNull final FeeStreamBuilder feeStreamBuilder, @NonNull final SavepointStackImpl stack) {
        this.tokenApi = requireNonNull(tokenApi);
        this.feeStreamBuilder = requireNonNull(feeStreamBuilder);
        this.onNodeFeeCharged = amount -> stack.peek().trackCollectedNodeFee(amount);
        this.onNodeFeeRefunded = amount -> stack.peek().trackRefundedNodeFee(amount);
    }

    public Fees chargeFee(@NonNull final AccountID payer, final long networkFee, @Nullable final ObjLongConsumer<AccountID> cb) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void refundFee(@NonNull final AccountID payer, final long networkFee) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Fees chargeFees(@NonNull final AccountID payer, @NonNull final AccountID nodeAccount, @NonNull final Fees fees, @Nullable final ObjLongConsumer<AccountID> cb) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void refundFees(@NonNull final AccountID payerId, @NonNull final Fees fees, @NonNull final AccountID nodeAccountId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void resetRefundableFees() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void validateNodeAccount(@NonNull final AccountID nodeAccountId) {
        if (this.nodeAccountId != null && this.nodeAccountId != nodeAccountId && !this.nodeAccountId.equals(nodeAccountId)) {
            throw new IllegalArgumentException("FeeAccumulator cannot change node account during its lifecycle");
        }
    }

    private void rememberNodeAccount(@NonNull final AccountID nodeAccountId) {
        if (this.nodeAccountId == null) {
            this.nodeAccountId = nodeAccountId;
        }
    }

    private void requireNonNegative(final long amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Cannot charge or refund negative fees " + amount);
        }
    }

    private void credit(@NonNull final AccountID payerId, final long nodeFee, final long nonNodeFee) {
        if (nodeFee == 0 && nonNodeFee == 0) {
            return;
        }
        if (primaryPayerId == null) {
            primaryPayerId = payerId;
            primaryRefundableNodeFee = nodeFee;
            primaryRefundableNonNodeFee = nonNodeFee;
        } else if (isPrimaryPayer(payerId)) {
            primaryRefundableNodeFee = Math.addExact(primaryRefundableNodeFee, nodeFee);
            primaryRefundableNonNodeFee = Math.addExact(primaryRefundableNonNodeFee, nonNodeFee);
        } else {
            overflowRefundableFees().computeIfAbsent(payerId, ignored -> new RefundableFees()).credit(nodeFee, nonNodeFee);
        }
    }

    private void requireRefundable(@NonNull final AccountID payerId, final long nodeFee, final long nonNodeFee) {
        if (nodeFee == 0 && nonNodeFee == 0) {
            return;
        }
        if (primaryPayerId != null && isPrimaryPayer(payerId)) {
            requireRefundable(payerId, nodeFee, nonNodeFee, primaryRefundableNodeFee, primaryRefundableNonNodeFee);
        } else {
            final var refundableFees = overflowRefundableFees == null ? null : overflowRefundableFees.get(payerId);
            final long refundableNodeFee = refundableFees == null ? 0 : refundableFees.nodeFee;
            final long refundableNonNodeFee = refundableFees == null ? 0 : refundableFees.nonNodeFee;
            requireRefundable(payerId, nodeFee, nonNodeFee, refundableNodeFee, refundableNonNodeFee);
        }
    }

    private void requireRefundable(@NonNull final AccountID payerId, final long nodeFee, final long nonNodeFee, final long refundableNodeFee, final long refundableNonNodeFee) {
        if (nodeFee > refundableNodeFee || nonNodeFee > refundableNonNodeFee) {
            throw new IllegalArgumentException(("Cannot refund more fees to %s than were charged; " + "requested node/non-node fees %d/%d but only %d/%d remain refundable").formatted(payerId, nodeFee, nonNodeFee, refundableNodeFee, refundableNonNodeFee));
        }
    }

    private void debit(@NonNull final AccountID payerId, final long nodeFee, final long nonNodeFee) {
        if (nodeFee == 0 && nonNodeFee == 0) {
            return;
        }
        if (primaryPayerId != null && isPrimaryPayer(payerId)) {
            primaryRefundableNodeFee -= nodeFee;
            primaryRefundableNonNodeFee -= nonNodeFee;
        } else {
            final var refundableFees = requireNonNull(overflowRefundableFees).get(payerId);
            refundableFees.nodeFee -= nodeFee;
            refundableFees.nonNodeFee -= nonNodeFee;
            if (refundableFees.nodeFee == 0 && refundableFees.nonNodeFee == 0) {
                overflowRefundableFees.remove(payerId);
            }
        }
    }

    private boolean isPrimaryPayer(@NonNull final AccountID payerId) {
        final var primaryPayerId = requireNonNull(this.primaryPayerId);
        return primaryPayerId == payerId || primaryPayerId.equals(payerId);
    }

    private Map<AccountID, RefundableFees> overflowRefundableFees() {
        if (overflowRefundableFees == null) {
            overflowRefundableFees = new HashMap<>();
        }
        return overflowRefundableFees;
    }

    private static final class RefundableFees {

        private long nodeFee;

        private long nonNodeFee;

        private void credit(final long nodeFee, final long nonNodeFee) {
            this.nodeFee = Math.addExact(this.nodeFee, nodeFee);
            this.nonNodeFee = Math.addExact(this.nonNodeFee, nonNodeFee);
        }
    }
}
