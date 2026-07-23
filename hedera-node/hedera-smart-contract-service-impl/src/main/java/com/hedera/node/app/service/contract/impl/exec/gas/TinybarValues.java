// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.gas;

import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.FEE_SCHEDULE_UNITS_PER_TINYCENT;
import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.fromTinybarsToTinycents;
import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.fromTinycentsToTinybars;
import static com.hedera.node.app.spi.workflows.FunctionalityResourcePrices.PREPAID_RESOURCE_PRICES;
import com.hedera.hapi.node.transaction.ExchangeRate;
import com.hedera.node.app.spi.workflows.FunctionalityResourcePrices;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.Objects;

/**
 * Provides tinybar-denominated resource prices for the current operation (could be either transaction or query).
 */
public class TinybarValues {

    private final ExchangeRate exchangeRate;

    private final FunctionalityResourcePrices topLevelResourcePrices;

    // Only non-null for a top-level transaction, since queries cannot have child transactions
    @Nullable
    private final FunctionalityResourcePrices childTransactionResourcePrices;

    public static TinybarValues forQueryWith(@NonNull final ExchangeRate exchangeRate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TinybarValues forTransactionWith(@NonNull final ExchangeRate exchangeRate, @NonNull final FunctionalityResourcePrices topLevelResourcePrices, @Nullable final FunctionalityResourcePrices childTransactionResourcePrices) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private TinybarValues(@NonNull final ExchangeRate exchangeRate, @NonNull final FunctionalityResourcePrices topLevelResourcePrices, @Nullable final FunctionalityResourcePrices childTransactionResourcePrices) {
        this.exchangeRate = Objects.requireNonNull(exchangeRate);
        this.topLevelResourcePrices = Objects.requireNonNull(topLevelResourcePrices);
        this.childTransactionResourcePrices = childTransactionResourcePrices;
    }

    public long asTinybars(final long tinycents) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long asTinycents(final long tinyBars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long topLevelTinybarGasPrice() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long topLevelTinybarGasPriceFullPrecision() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long topLevelTinycentGasPrice() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long childTransactionTinybarGasPrice() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long childTransactionTinycentGasPrice() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long topLevelTinycentRbhPrice() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
