// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app;

import static com.swirlds.logging.legacy.LogMarker.EXCEPTION;
import static com.swirlds.platform.builder.PlatformBuildConstants.DEFAULT_OVERRIDES_YAML_FILE_NAME;
import static com.swirlds.platform.builder.PlatformBuildConstants.DEFAULT_SETTINGS_FILE_NAME;
import static com.swirlds.platform.builder.internal.StaticPlatformBuilder.getMetricsProvider;
import static com.swirlds.platform.builder.internal.StaticPlatformBuilder.initLogging;
import static com.swirlds.platform.builder.internal.StaticPlatformBuilder.setupGlobalMetrics;
import static com.swirlds.platform.config.internal.PlatformConfigUtils.checkConfiguration;
import static com.swirlds.platform.crypto.CryptoStatic.initNodeSecurity;
import static com.swirlds.platform.state.signed.StartupStateUtils.loadInitialState;
import static com.swirlds.platform.system.InitTrigger.GENESIS;
import static com.swirlds.platform.system.InitTrigger.RESTART;
import static com.swirlds.platform.system.SystemExitCode.NODE_ID_NOT_PROVIDED;
import static com.swirlds.platform.system.SystemExitUtils.exitSystem;
import static java.util.Objects.requireNonNull;
import static org.hiero.base.file.FileUtils.getAbsolutePath;
import static org.hiero.base.file.FileUtils.rethrowIO;
import static org.hiero.consensus.concurrent.manager.AdHocThreadManager.getStaticThreadManager;
import com.google.common.annotations.VisibleForTesting;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.SemanticVersion;
import com.hedera.hapi.node.state.blockrecords.BlockInfo;
import com.hedera.hapi.node.state.roster.RosterEntry;
import com.hedera.node.app.hints.impl.HintsLibraryImpl;
import com.hedera.node.app.hints.impl.HintsServiceImpl;
import com.hedera.node.app.history.impl.HistoryLibraryImpl;
import com.hedera.node.app.history.impl.HistoryServiceImpl;
import com.hedera.node.app.info.DiskStartupNetworks;
import com.hedera.node.app.records.BlockRecordService;
import com.hedera.node.app.records.schemas.V0490BlockRecordSchema;
import com.hedera.node.app.service.addressbook.AddressBookService;
import com.hedera.node.app.service.addressbook.impl.ReadableNodeStoreImpl;
import com.hedera.node.app.service.entityid.EntityIdService;
import com.hedera.node.app.service.entityid.impl.ReadableEntityIdStoreImpl;
import com.hedera.node.app.services.OrderedServiceMigrator;
import com.hedera.node.app.services.ServicesRegistryImpl;
import com.hedera.node.app.store.ReadableStoreFactoryImpl;
import com.hedera.node.app.tss.DualBlockHashSigner;
import com.hedera.node.config.data.BlockRecordStreamConfig;
import com.hedera.node.config.data.BlockStreamConfig;
import com.hedera.node.config.data.BlockStreamJumpstartConfig;
import com.hedera.node.config.data.ConsensusConfig;
import com.hedera.node.config.data.SchedulingConfig;
import com.hedera.node.internal.network.Network;
import com.hedera.node.internal.network.NodeMetadata;
import com.swirlds.base.time.Time;
import com.swirlds.common.context.PlatformContext;
import com.swirlds.config.api.Configuration;
import com.swirlds.config.api.ConfigurationBuilder;
import com.swirlds.config.extensions.sources.SystemEnvironmentConfigSource;
import com.swirlds.config.extensions.sources.SystemPropertiesConfigSource;
import com.swirlds.metrics.api.Metrics;
import com.swirlds.platform.CommandLineArgs;
import com.swirlds.platform.builder.PlatformBuilder;
import com.swirlds.platform.config.legacy.ConfigurationException;
import com.swirlds.platform.state.ConsensusStateEventHandler;
import com.swirlds.platform.state.signed.HashedReservedSignedState;
import com.swirlds.platform.system.InitTrigger;
import com.swirlds.platform.system.Platform;
import com.swirlds.platform.util.BootstrapUtils;
import com.swirlds.state.State;
import com.swirlds.state.StateLifecycleManager;
import com.swirlds.state.merkle.VirtualMapState;
import com.swirlds.state.merkle.VirtualMapStateLifecycleManager;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.time.InstantSource;
import java.util.List;
import java.util.concurrent.ForkJoinPool;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.base.constructable.ConstructableRegistry;
import org.hiero.base.constructable.RuntimeConstructable;
import org.hiero.base.file.FileSystemManager;
import org.hiero.consensus.config.PathsConfig;
import org.hiero.consensus.io.RecycleBinImpl;
import org.hiero.consensus.roster.ReadableRosterStore;
import org.hiero.consensus.roster.RosterHistory;
import org.hiero.consensus.roster.RosterStateUtils;
import org.hiero.consensus.state.signed.ReservedSignedState;

/**
 * Main entry point.
 *
 * <p>This class simply delegates to {@link Hedera}.
 */
public class ServicesMain {

    private static final Logger logger = LogManager.getLogger(ServicesMain.class);

    /**
     * The {@link Hedera} singleton.
     */
    private static Hedera hedera;

    /**
     * The {@link Metrics} to use.
     */
    private static Metrics metrics;

    public static void main(final String... args) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the event stream location for the given node id based on the given network metadata.
     * @param network the network metadata
     * @param nodeId the node id
     * @return the event stream location
     */
    private static String eventStreamLocOrThrow(@NonNull final Network network, final long nodeId) {
        return network.nodeMetadata().stream().map(NodeMetadata::nodeOrThrow).filter(node -> node.nodeId() == nodeId).map(node -> canonicalEventStreamLoc(node.accountIdOrThrow())).findFirst().orElseThrow();
    }

    /**
     * Returns the event stream name for the given node id.
     *
     * @param nodeId the node id
     * @param root the platform merkle state root
     * @return the event stream name
     */
    private static String canonicalEventStreamLoc(final long nodeId, @NonNull final State root) {
        try {
            final var nodeStore = new ReadableNodeStoreImpl(root.getReadableStates(AddressBookService.NAME), new ReadableEntityIdStoreImpl(root.getReadableStates(EntityIdService.NAME)));
            final var accountId = requireNonNull(nodeStore.get(nodeId)).accountIdOrThrow();
            return canonicalEventStreamLoc(accountId);
        } catch (final Exception ignore) {
            // If this node id was not in the state address book, as a final fallback assume
            // we are restarting from round zero state and try to use genesis startup assets,
            // which are not archived until at least one round has been handled
            final var genesisNetwork = hederaOrThrow().genesisNetworkSupplierOrThrow().get();
            return eventStreamLocOrThrow(genesisNetwork, nodeId);
        }
    }

    /**
     * Returns the event stream name for the given account id.
     * @return the event stream name
     */
    private static String canonicalEventStreamLoc(@NonNull final AccountID accountId) {
        requireNonNull(accountId);
        return accountId.shardNum() + "." + accountId.realmNum() + "." + accountId.accountNumOrThrow();
    }

    public static Hedera newHedera(@NonNull final Configuration configuration, @NonNull final FileSystemManager fileSystemManager, @NonNull final Metrics metrics, @NonNull final Time time) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static Configuration buildPlatformConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    private static Hedera hederaOrThrow() {
        return requireNonNull(hedera);
    }

    @VisibleForTesting
    static boolean isMigrationVotingComplete(@NonNull final State state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    public static int transactionOffsetNanos(@NonNull final Configuration config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
