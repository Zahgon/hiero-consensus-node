// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.roster;

import static java.util.Objects.requireNonNull;
import static java.util.stream.Collectors.toList;
import static java.util.stream.Collectors.toMap;
import com.hedera.hapi.node.state.roster.Roster;
import com.hedera.hapi.node.state.roster.RosterEntry;
import com.hedera.node.app.spi.migrate.HederaMigrationContext;
import com.hedera.node.app.spi.migrate.StartupNetworks;
import com.hedera.node.config.data.NetworkAdminConfig;
import com.swirlds.state.lifecycle.MigrationContext;
import com.swirlds.state.lifecycle.Schema;
import com.swirlds.state.spi.WritableStates;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Function;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.consensus.roster.RosterUtils;
import org.hiero.consensus.roster.WritableRosterStore;

/**
 * The {@link Schema#restart(MigrationContext)} implementation whereby the {@link RosterService} ensures that any
 * roster overrides in the startup assets are copied into the state.
 * <p>
 * <b>Important:</b> The latest {@link RosterService} schema should always implement this interface.
 */
public interface RosterTransplantSchema {

    Logger log = LogManager.getLogger(RosterTransplantSchema.class);

    default boolean restart(@NonNull final HederaMigrationContext ctx, @NonNull final BiConsumer<Roster, Roster> onAdopt, @NonNull final Function<WritableStates, WritableRosterStore> rosterStoreFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * If there are weights to copy to the first roster from the (possibly null) second roster, then does so and
     * returns a new roster with the result.
     *
     * @param to the roster to copy weights to
     * @param from the roster to copy weights from
     * @return a roster with any weights copied by matching node id
     */
    private static Roster withExtantNodeWeights(@NonNull final Roster to, @Nullable final Roster from) {
        if (from == null) {
            return to;
        }
        final Map<Long, Long> fromNodeWeights = from.rosterEntries().stream().collect(toMap(RosterEntry::nodeId, RosterEntry::weight));
        return new Roster(to.rosterEntries().stream().map(entry -> entry.copyBuilder().weight(fromNodeWeights.getOrDefault(entry.nodeId(), entry.weight())).build()).collect(toList()));
    }
}
