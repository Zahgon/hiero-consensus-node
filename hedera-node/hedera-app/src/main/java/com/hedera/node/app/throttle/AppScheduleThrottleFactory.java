// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.throttle;

import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.HederaFunctionality;
import com.hedera.hapi.node.base.SignatureMap;
import com.hedera.hapi.node.base.TransactionID;
import com.hedera.hapi.node.state.throttles.ThrottleUsageSnapshots;
import com.hedera.hapi.node.transaction.SignedTransaction;
import com.hedera.hapi.node.transaction.ThrottleDefinitions;
import com.hedera.hapi.node.transaction.TransactionBody;
import com.hedera.node.app.hapi.utils.throttles.DeterministicThrottle;
import com.hedera.node.app.spi.throttle.ScheduleThrottle;
import com.hedera.node.app.workflows.TransactionInfo;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.swirlds.config.api.Configuration;
import com.swirlds.state.State;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.time.Instant;
import java.util.List;
import java.util.function.IntSupplier;
import java.util.function.Supplier;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * The application's strategy for creating a {@link ScheduleThrottle} to use at consensus.
 */
public class AppScheduleThrottleFactory implements ScheduleThrottle.Factory {

    private static final Logger log = LogManager.getLogger(AppScheduleThrottleFactory.class);

    private final Supplier<State> stateSupplier;

    private final Supplier<Configuration> configSupplier;

    private final Supplier<ThrottleDefinitions> definitionsSupplier;

    private final ThrottleAccumulatorFactory throttleAccumulatorFactory;

    public interface ThrottleAccumulatorFactory {

        ThrottleAccumulator newThrottleAccumulator(@NonNull Supplier<Configuration> config, @NonNull IntSupplier capacitySplitSource, @NonNull ThrottleAccumulator.ThrottleType throttleType);
    }

    public AppScheduleThrottleFactory(@NonNull final Supplier<Configuration> configSupplier, @NonNull final Supplier<State> stateSupplier, @NonNull final Supplier<ThrottleDefinitions> definitionsSupplier, @NonNull final ThrottleAccumulatorFactory throttleAccumulatorFactory) {
        this.configSupplier = requireNonNull(configSupplier);
        this.stateSupplier = requireNonNull(stateSupplier);
        this.definitionsSupplier = requireNonNull(definitionsSupplier);
        this.throttleAccumulatorFactory = requireNonNull(throttleAccumulatorFactory);
    }

    @Override
    public ScheduleThrottle newScheduleThrottle(final int capacitySplit, @Nullable final ThrottleUsageSnapshots initialUsageSnapshots) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Selects the throttle list compatible with the given snapshots.
     * Legacy snapshots contain only normal TPS throttles.
     */
    private static List<DeterministicThrottle> selectedThrottlesFor(@NonNull final ThrottleAccumulator throttleAccumulator, @NonNull final ThrottleUsageSnapshots initialUsageSnapshots) {
        final var allThrottles = throttleAccumulator.allActiveThrottlesIncludingHighVolume();
        final var snapshots = initialUsageSnapshots.tpsThrottles();
        if (allThrottles.size() == snapshots.size()) {
            return allThrottles;
        }
        final var normalThrottles = throttleAccumulator.allActiveThrottles();
        if (normalThrottles.size() == snapshots.size()) {
            return normalThrottles;
        }
        return allThrottles;
    }
}
