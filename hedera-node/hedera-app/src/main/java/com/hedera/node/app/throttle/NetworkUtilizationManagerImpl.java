// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.throttle;

import static com.hedera.hapi.node.base.HederaFunctionality.CRYPTO_TRANSFER;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.HederaFunctionality;
import com.hedera.hapi.node.base.SignatureMap;
import com.hedera.hapi.node.base.TransactionID;
import com.hedera.hapi.node.transaction.SignedTransaction;
import com.hedera.hapi.node.transaction.TransactionBody;
import com.hedera.node.app.fees.congestion.CongestionMultipliers;
import com.hedera.node.app.throttle.annotations.BackendThrottle;
import com.hedera.node.app.workflows.TransactionInfo;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.swirlds.state.State;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.time.Instant;
import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * Implementation of {@link NetworkUtilizationManager}  that delegates to injected
 * {@link ThrottleAccumulator} and {@link CongestionMultipliers}.
 */
@Singleton
public class NetworkUtilizationManagerImpl implements NetworkUtilizationManager {

    private final ThrottleAccumulator backendThrottle;

    private final CongestionMultipliers congestionMultipliers;

    @Inject
    public NetworkUtilizationManagerImpl(@NonNull @BackendThrottle final ThrottleAccumulator backendThrottle, @NonNull final CongestionMultipliers congestionMultipliers) {
        this.backendThrottle = requireNonNull(backendThrottle, "backendThrottle must not be null");
        this.congestionMultipliers = requireNonNull(congestionMultipliers, "congestionMultipliers must not be null");
    }

    @Override
    public boolean trackTxn(@NonNull final TransactionInfo txnInfo, @NonNull final Instant consensusTime, @NonNull final State state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void trackFeePayments(@NonNull final Instant consensusNow, @NonNull final State state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean wasLastTxnGasThrottled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void leakUnusedGasPreviouslyReserved(@NonNull final TransactionInfo txnInfo, long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long availableOpsDurationCapacity(@NonNull final Instant consensusTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void consumeOpsDurationThrottleCapacity(final long opsDurationUnitsToConsume, @NonNull final Instant consensusTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean shouldThrottleNOfUnscaled(final int n, @NonNull final HederaFunctionality function, @NonNull final Instant consensusTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int highVolumeThrottleUtilization(@NonNull final HederaFunctionality function, @NonNull final Instant consensusTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
