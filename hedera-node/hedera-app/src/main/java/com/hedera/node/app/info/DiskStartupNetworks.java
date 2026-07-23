// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.info;

import static java.util.Objects.requireNonNull;
import static org.hiero.consensus.platformstate.PlatformStateUtils.roundOf;
import com.hedera.node.app.service.addressbook.AddressBookService;
import com.hedera.node.app.service.addressbook.impl.ReadableNodeStoreImpl;
import com.hedera.node.app.service.entityid.EntityIdService;
import com.hedera.node.app.service.entityid.impl.ReadableEntityIdStoreImpl;
import com.hedera.node.app.spi.migrate.StartupNetworks;
import com.hedera.node.config.ConfigProvider;
import com.hedera.node.config.data.NetworkAdminConfig;
import com.hedera.node.internal.network.Network;
import com.hedera.node.internal.network.NodeMetadata;
import com.hedera.pbj.runtime.io.stream.ReadableStreamingData;
import com.hedera.pbj.runtime.io.stream.WritableStreamingData;
import com.swirlds.config.api.Configuration;
import com.swirlds.state.State;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.consensus.roster.RosterRetriever;

/**
 * A {@link StartupNetworks} implementation that loads {@link Network} information from a
 * working directory on disk.
 */
public class DiskStartupNetworks implements StartupNetworks {

    private static final Logger log = LogManager.getLogger(DiskStartupNetworks.class);

    public static final String ARCHIVE = ".archive";

    public static final String GENESIS_NETWORK_JSON = "genesis-network.json";

    public static final String OVERRIDE_NETWORK_JSON = "override-network.json";

    public static final Pattern ROUND_DIR_PATTERN = Pattern.compile("\\d+");

    private final ConfigProvider configProvider;

    private boolean isArchived = false;

    @Nullable
    private Long lastOverrideRoundNumber = null;

    /**
     * The types of network information that could be exported to disk.
     */
    public enum InfoType {

        ROSTER, NODE_DETAILS
    }

    /**
     * The types of network information that could be exported to disk.
     */
    private enum AssetUse {

        GENESIS, OVERRIDE, MIGRATION
    }

    public DiskStartupNetworks(@NonNull final ConfigProvider configProvider) {
        this.configProvider = requireNonNull(configProvider);
    }

    @Override
    public Network genesisNetworkOrThrow(@NonNull final Configuration platformConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<Network> overrideNetworkFor(final long roundNumber, @NonNull final Configuration platformConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<Network> lastUsedOverrideNetwork(Configuration platformConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setOverrideRound(final long roundNumber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void archiveStartupNetworks() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Network migrationNetworkOrThrow(@NonNull final Configuration platformConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeNetworkInfo(@NonNull final State state, @NonNull final Path path, @NonNull final Set<InfoType> infoTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void tryToExport(@NonNull final Network network, @NonNull final Path path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Attempts to load a {@link Network} from a given file in the directory whose relative path is given
     * by the provided {@link Configuration}.
     *
     * @param use the use of the network file
     * @param config the configuration to use to determine the location of the network file
     * @param segments the path segments of the file to load the network from
     * @return the loaded network, if it was found and successfully loaded
     */
    private Optional<Network> loadNetwork(@NonNull final AssetUse use, @NonNull final Configuration config, @NonNull final String... segments) {
        final var path = networksPath(config, segments);
        log.info("Checking for {} network info at {}", use, path.toAbsolutePath());
        final var maybeNetwork = loadNetworkFrom(path);
        maybeNetwork.ifPresentOrElse(network -> log.info("  -> Parsed {} network info for N={} nodes from {}", use, network.nodeMetadata().size(), path.toAbsolutePath()), () -> log.info("  -> N/A"));
        return maybeNetwork;
    }

    public static Optional<Network> loadNetworkFrom(@NonNull final Path path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Attempts to archive the given segments in the given configuration.
     *
     * @param segments the segments to archive
     */
    private static void archiveIfPresent(Path basePath, @NonNull final String... segments) {
        try {
            final var path = Paths.get(basePath.toAbsolutePath().toString(), segments);
            if (Files.exists(path)) {
                final var archiveSegments = Stream.concat(Stream.of(ARCHIVE), Stream.of(segments)).toArray(String[]::new);
                final var dest = Paths.get(basePath.toAbsolutePath().toString(), archiveSegments);
                createIfAbsent(dest.getParent());
                Files.move(path, dest);
            }
        } catch (IOException e) {
            log.warn("Failed to archive {}", segments, e);
        }
    }

    private static void archiveIfPresent(@NonNull final Configuration config, @NonNull final String... segments) {
        archiveIfPresent(networksPath(config), segments);
    }

    /**
     * Ensures that the archive directory exists in the given configuration.
     *
     * @param config the configuration to ensure the archive directory exists in
     */
    private static void ensureArchiveDir(@NonNull final Configuration config) throws IOException {
        createIfAbsent(networksPath(config, ARCHIVE));
    }

    /**
     * Creates the given path as a directory if it does not already exist.
     *
     * @param path the path to the directory create if it does not already exist
     */
    private static void createIfAbsent(@NonNull final Path path) throws IOException {
        if (!Files.exists(path)) {
            Files.createDirectory(path);
        }
    }

    /**
     * Gets the path to the directory containing network files.
     *
     * @param config the configuration to use to determine the location of the network files
     * @return the path to the directory containing network files
     */
    private static Path networksPath(@NonNull final Configuration config, @NonNull final String... segments) {
        return Paths.get(config.getConfigData(NetworkAdminConfig.class).upgradeSysFilesLoc(), segments);
    }
}
