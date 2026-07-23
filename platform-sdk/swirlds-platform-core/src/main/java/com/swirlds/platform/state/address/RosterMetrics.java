// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.state.address;

import com.hedera.hapi.node.state.roster.Roster;
import com.swirlds.metrics.api.Metrics;
import edu.umd.cs.findbugs.annotations.NonNull;
import org.hiero.consensus.metrics.FunctionGauge;
import org.hiero.consensus.model.node.NodeId;

/**
 * A utility class to encapsulate the metrics for the address book.
 */
public final class RosterMetrics {

    private RosterMetrics() {
    }

    public static void registerRosterMetrics(@NonNull final Metrics metrics, @NonNull final Roster roster, @NonNull final NodeId selfId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
