// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.fees;

import com.hedera.node.app.hapi.utils.fee.SigValueObj;
import com.hedera.node.app.spi.fees.FeeCalculator;
import com.hedera.node.app.spi.fees.Fees;
import com.hederahashgraph.api.proto.java.FeeData;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.function.Function;
import org.hiero.hapi.support.fees.FeeSchedule;

/**
 * A no-op implementation of {@link FeeCalculator} that always returns {@link Fees#FREE}.
 */
public class NoOpFeeCalculator implements FeeCalculator {

    public static final NoOpFeeCalculator INSTANCE = new NoOpFeeCalculator();

    @NonNull
    @Override
    public FeeCalculator withResourceUsagePercent(double percent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public FeeCalculator addBytesPerTransaction(long bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public FeeCalculator addStorageBytesSeconds(long seconds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public FeeCalculator addNetworkRamByteSeconds(long amount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public FeeCalculator addRamByteSeconds(long amount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public FeeCalculator addVerificationsPerTransaction(long amount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public FeeCalculator addGas(final long amount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public FeeCalculator resetUsage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public FeeSchedule getSimpleFeesSchedule() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public Fees legacyCalculate(@NonNull Function<SigValueObj, FeeData> callback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public Fees calculate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getCongestionMultiplier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
