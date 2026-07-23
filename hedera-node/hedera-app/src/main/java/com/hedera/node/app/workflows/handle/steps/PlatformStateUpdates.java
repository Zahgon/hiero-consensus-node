// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.workflows.handle.steps;

import static com.hedera.node.app.service.networkadmin.impl.schemas.V0490FreezeSchema.FREEZE_TIME_STATE_ID;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.Timestamp;
import com.hedera.hapi.node.state.roster.Roster;
import com.hedera.hapi.node.state.roster.RosterEntry;
import com.hedera.hapi.node.transaction.TransactionBody;
import com.hedera.node.app.service.addressbook.AddressBookService;
import com.hedera.node.app.service.addressbook.impl.ReadableNodeStoreImpl;
import com.hedera.node.app.service.entityid.EntityIdService;
import com.hedera.node.app.service.entityid.impl.ReadableEntityIdStoreImpl;
import com.hedera.node.app.service.networkadmin.FreezeService;
import com.hedera.node.app.service.roster.RosterService;
import com.hedera.node.app.service.token.TokenService;
import com.hedera.node.app.service.token.impl.ReadableStakingInfoStoreImpl;
import com.hedera.node.config.data.NetworkAdminConfig;
import com.swirlds.config.api.Configuration;
import com.swirlds.state.State;
import com.swirlds.state.spi.ReadableSingletonState;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Instant;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.stream.Collectors;
import javax.inject.Inject;
import javax.inject.Singleton;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.consensus.platformstate.PlatformStateService;
import org.hiero.consensus.platformstate.WritablePlatformStateStore;
import org.hiero.consensus.roster.WritableRosterStore;

/**
 * Simple facility that notifies interested parties when the freeze state is updated.
 */
@Singleton
public class PlatformStateUpdates {

    private static final Logger logger = LogManager.getLogger(PlatformStateUpdates.class);

    private final BiConsumer<Roster, Path> rosterExportHelper;

    /**
     * Creates a new instance of this class.
     */
    @Inject
    public PlatformStateUpdates(@NonNull final BiConsumer<Roster, Path> rosterExportHelper) {
        this.rosterExportHelper = requireNonNull(rosterExportHelper);
    }

    public void handleTxBody(@NonNull final State state, @NonNull final TransactionBody txBody, @NonNull final Configuration config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Roster assignWeights(@NonNull final Roster to, @NonNull final Roster from) {
        final Map<Long, Long> fromWeights = from.rosterEntries().stream().collect(Collectors.toMap(RosterEntry::nodeId, RosterEntry::weight));
        return new Roster(to.rosterEntries().stream().map(entry -> entry.copyBuilder().weight(fromWeights.getOrDefault(entry.nodeId(), 0L)).build()).toList());
    }

    private boolean hasZeroWeight(@NonNull final Roster roster) {
        return roster.rosterEntries().stream().mapToLong(RosterEntry::weight).sum() == 0L;
    }

    private void doExport(@NonNull final Roster candidateRoster, @NonNull final NetworkAdminConfig networkAdminConfig) {
        final var exportPath = Paths.get(networkAdminConfig.candidateRosterExportFile());
        logger.info("Exporting candidate roster after PREPARE_UPGRADE to '{}'", exportPath.toAbsolutePath());
        rosterExportHelper.accept(candidateRoster, exportPath);
    }
}
