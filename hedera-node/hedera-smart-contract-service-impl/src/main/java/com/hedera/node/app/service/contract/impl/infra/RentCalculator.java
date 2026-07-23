// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.infra;

import static java.util.Objects.requireNonNull;
import com.hedera.node.app.service.contract.impl.annotations.TransactionScope;
import com.hedera.node.config.data.ContractsConfig;
import com.swirlds.config.api.Configuration;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.time.Instant;
import javax.inject.Inject;

/**
 * Calculates the rent in tinybars that should be charged to an allocating contract, given
 * the current consensus time and contract service configuration.
 */
@TransactionScope
public class RentCalculator {

    private final Instant consensusNow;

    private final ContractsConfig contractsConfig;

    @Inject
    public RentCalculator(@NonNull final Instant consensusNow, @NonNull final Configuration config) {
        this.consensusNow = requireNonNull(consensusNow);
        this.contractsConfig = requireNonNull(config).getConfigData(ContractsConfig.class);
    }

    public long computeFor(final long totalSlotsUsed, final int contractSlotsAdded, final int contractSlotsAlreadyUsed, final long expectedSlotExpiry) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
