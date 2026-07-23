// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.fees.congestion;

import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.HederaFunctionality;
import com.hedera.hapi.node.transaction.TransactionBody;
import com.hedera.node.app.spi.store.ReadableStoreFactory;
import com.hedera.node.app.throttle.annotations.GasThrottleMultiplier;
import com.hedera.node.app.workflows.TransactionInfo;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.time.Instant;
import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * An implementation for congestion multipliers that uses two types of multiplier implementation (
 * {@link UtilizationScaledThrottleMultiplier} and a {@link ThrottleMultiplier})
 * to determine the current congestion multiplier.
 */
@Singleton
public class CongestionMultipliers {

    private final UtilizationScaledThrottleMultiplier utilizationScaledThrottleMultiplier;

    private final ThrottleMultiplier gasThrottleMultiplier;

    @Inject
    public CongestionMultipliers(@NonNull final UtilizationScaledThrottleMultiplier utilizationScaledThrottleMultiplier, @NonNull @GasThrottleMultiplier final ThrottleMultiplier gasThrottleMultiplier) {
        this.utilizationScaledThrottleMultiplier = requireNonNull(utilizationScaledThrottleMultiplier, "entityUtilizationMultiplier must not be null");
        this.gasThrottleMultiplier = requireNonNull(gasThrottleMultiplier, "throttleMultiplier must not be null");
    }

    public void updateMultiplier(@NonNull final Instant consensusTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long maxCurrentMultiplier(@NonNull final TransactionInfo txnInfo, @NonNull final ReadableStoreFactory storeFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long maxCurrentMultiplier(@NonNull final TransactionBody body, @NonNull final HederaFunctionality functionality, @NonNull final ReadableStoreFactory storeFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Instant[] entityUtilizationCongestionStarts() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Instant[] gasThrottleMultiplierCongestionStarts() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void resetUtilizationScaledThrottleMultiplierStarts(@NonNull final Instant[] startTimes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void resetGasThrottleMultiplierStarts(@NonNull final Instant[] startTimes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void resetExpectations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
