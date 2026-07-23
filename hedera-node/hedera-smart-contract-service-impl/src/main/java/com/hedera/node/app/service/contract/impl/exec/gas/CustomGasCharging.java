// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.gas;

import static com.hedera.hapi.node.base.ResponseCodeEnum.INSUFFICIENT_GAS;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INSUFFICIENT_PAYER_BALANCE;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INSUFFICIENT_TX_FEE;
import static com.hedera.node.app.spi.workflows.HandleException.validateTrue;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.node.app.service.contract.impl.hevm.HederaEvmContext;
import com.hedera.node.app.service.contract.impl.hevm.HederaEvmTransaction;
import com.hedera.node.app.service.contract.impl.hevm.HederaWorldUpdater;
import com.hedera.node.app.service.contract.impl.state.HederaEvmAccount;
import com.hedera.node.app.spi.workflows.HandleException;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import javax.inject.Inject;
import javax.inject.Singleton;
import org.hyperledger.besu.evm.gascalculator.GasCalculator;

/**
 * Implements the Hedera gas charging logic. The main difference from Besu here is that we can have a
 * "relayer" account from an {@code EthereumTransaction}, in addition to the standard EOA {@code sender}
 * account.
 *
 * <p>As with Besu, the sender offers a gas price for the transaction; and combined with the gas limit
 * for the transaction, this implies a total cost for gas the sender is willing to pay.
 *
 * <p>So the relayer may offer a <i>gas allowance</i> to help pay for gas, in addition to what
 * the sender has offered. The relayer's gas allowance is used only when the network's gas cost is
 * greater than what the sender has offered.
 */
@Singleton
public class CustomGasCharging {

    /**
     * One HBAR denominated in tinybars
     */
    public static final long ONE_HBAR_IN_TINYBARS = 100_000_000L;

    private final GasCalculator gasCalculator;

    /**
     * @param gasCalculator the gas calculator to use
     */
    @Inject
    public CustomGasCharging(@NonNull final GasCalculator gasCalculator) {
        this.gasCalculator = gasCalculator;
    }

    public void maybeRefundGiven(final long unusedGas, final long allowanceUsed, @NonNull final HederaEvmAccount sender, @Nullable final HederaEvmAccount relayer, @NonNull final HederaEvmContext context, @NonNull final HederaWorldUpdater worldUpdater) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GasCharges chargeForGas(@NonNull final HederaEvmAccount sender, @Nullable final HederaEvmAccount relayer, @NonNull final HederaEvmContext context, @NonNull final HederaWorldUpdater worldUpdater, @NonNull final HederaEvmTransaction transaction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void chargeGasForAbortedTransaction(@NonNull final AccountID sender, @NonNull final HederaEvmContext context, @NonNull final HederaWorldUpdater worldUpdater, @NonNull final HederaEvmTransaction transaction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private long feeForAborted(@NonNull final AccountID accountID, @NonNull final HederaEvmContext context, @NonNull final HederaWorldUpdater worldUpdater, final long intrinsicGas) {
        requireNonNull(accountID);
        requireNonNull(context);
        requireNonNull(worldUpdater);
        final var hederaAccount = worldUpdater.getHederaAccount(accountID);
        requireNonNull(hederaAccount);
        final var fee = Math.min(gasCostGiven(intrinsicGas, context.gasPrice()), hederaAccount.getBalance().toLong());
        // protective check to ensure that the fee is not excessive
        final var protectedFee = Math.min(fee, ONE_HBAR_IN_TINYBARS);
        validateTrue(hederaAccount.getBalance().toLong() >= protectedFee, INSUFFICIENT_PAYER_BALANCE);
        return protectedFee;
    }

    private void chargeWithOnlySender(@NonNull final HederaEvmAccount sender, @NonNull final HederaEvmContext context, @NonNull final HederaWorldUpdater worldUpdater, @NonNull final HederaEvmTransaction transaction) {
        validateTrue(sender.getBalance().toLong() >= transaction.upfrontCostGiven(context.gasPrice()), INSUFFICIENT_PAYER_BALANCE);
        worldUpdater.collectGasFee(sender.hederaId(), transaction.gasCostGiven(context.gasPrice()), false);
    }

    private long chargeWithRelayer(@NonNull final HederaEvmAccount sender, @NonNull final HederaEvmAccount relayer, @NonNull final HederaEvmContext context, @NonNull final HederaWorldUpdater worldUpdater, @NonNull final HederaEvmTransaction transaction) {
        final var gasCost = transaction.gasCostGiven(context.gasPrice());
        final long senderGasCost;
        final long relayerGasCost;
        if (transaction.requiresFullRelayerAllowance()) {
            senderGasCost = 0L;
            relayerGasCost = gasCost;
        } else if (transaction.offeredGasPrice() >= context.gasPrice()) {
            senderGasCost = gasCost;
            relayerGasCost = 0L;
        } else {
            senderGasCost = transaction.offeredGasCost();
            relayerGasCost = gasCost - transaction.offeredGasCost();
        }
        // Ensure all up-front charges are payable (including any to-be-collected value sent with the initial frame)
        validateTrue(transaction.maxGasAllowance() >= relayerGasCost, INSUFFICIENT_TX_FEE);
        validateTrue(relayer.getBalance().toLong() >= relayerGasCost, INSUFFICIENT_PAYER_BALANCE);
        validateTrue(sender.getBalance().toLong() >= senderGasCost + transaction.value(), INSUFFICIENT_PAYER_BALANCE);
        worldUpdater.collectGasFee(relayer.hederaId(), relayerGasCost, false);
        worldUpdater.collectGasFee(sender.hederaId(), senderGasCost, true);
        return relayerGasCost;
    }

    public long gasCostGiven(final long gasCharge, final long gasPrice) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
