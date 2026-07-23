// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.gas;

import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.FEE_SCHEDULE_UNITS_PER_TINYCENT;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.transaction.TransactionBody;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.function.ToLongBiFunction;

/**
 * Computes the gas requirements for dispatching transactions or queries.
 */
public class SystemContractGasCalculator {

    private static final long FIXED_VIEW_GAS_COST = 100L;

    // This represents the predefined gas price which is $0.000_000_0852 per unit of gas.
    // 852_000 = $0.000_000_0852 * 100(cents per dollars) * 100_000_000 (tiny cents per cents) * 1000 (Fee schedule
    // units
    // per tiny cents). For more info -> https://hedera.com/blog/rolling-smart-contract-hedera-api-fees-into-gas-fees
    private static final long FIXED_TINY_CENT_GAS_PRICE_COST = 852_000L;

    private final TinybarValues tinybarValues;

    private final CanonicalDispatchPrices dispatchPrices;

    private final ToLongBiFunction<TransactionBody, AccountID> feeCalculator;

    public SystemContractGasCalculator(@NonNull final TinybarValues tinybarValues, @NonNull final CanonicalDispatchPrices dispatchPrices, @NonNull final ToLongBiFunction<TransactionBody, AccountID> feeCalculator) {
        this.tinybarValues = requireNonNull(tinybarValues);
        this.dispatchPrices = requireNonNull(dispatchPrices);
        this.feeCalculator = requireNonNull(feeCalculator);
    }

    public long gasRequirement(@NonNull final TransactionBody body, @NonNull final DispatchType dispatchType, @NonNull final AccountID payer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long gasRequirementWithTinycents(@NonNull final TransactionBody body, @NonNull final AccountID payer, final long minimumPriceInTinycents) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long topLevelGasPriceInTinyBars() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long viewGasRequirement() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long canonicalGasRequirement(@NonNull final DispatchType dispatchType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long canonicalPriceInTinycents(@NonNull final DispatchType dispatchType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long feeCalculatorPriceInTinyBars(@NonNull final TransactionBody body, @NonNull final AccountID payer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long gasCostInTinybars(final long gas) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Calculates the gas requirement for an operation based on the provided tinycents price and gas price.
     * The calculation rounds up the result to the nearest gas unit and then adds 20% to the computed gas
     * requirement to account for the premium of executing a HAPI operation within the EVM.
     *
     * @param tinycentsPrice the price of the operation in tinycents
     * @param gasPriceInCents the current gas price in cents
     * @return the computed gas requirement for the operation
     */
    private long gasRequirementFromTinycents(long tinycentsPrice, final long gasPriceInCents) {
        final var gasRequirement = (tinycentsPrice + gasPriceInCents - 1) * FEE_SCHEDULE_UNITS_PER_TINYCENT / gasPriceInCents;
        return gasRequirement + (gasRequirement / 5);
    }
}
