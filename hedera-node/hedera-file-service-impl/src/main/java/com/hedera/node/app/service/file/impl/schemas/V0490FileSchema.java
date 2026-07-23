// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.file.impl.schemas;

import static com.hedera.hapi.node.base.HederaFunctionality.fromString;
import static com.hedera.hapi.util.HapiUtils.SEMANTIC_VERSION_COMPARATOR;
import static com.swirlds.state.lifecycle.StateMetadata.computeLabel;
import static java.nio.charset.StandardCharsets.UTF_8;
import static java.util.Objects.requireNonNull;
import static org.hiero.base.utility.CommonUtils.hex;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hedera.hapi.node.base.CurrentAndNextFeeSchedule;
import com.hedera.hapi.node.base.FeeComponents;
import com.hedera.hapi.node.base.FeeData;
import com.hedera.hapi.node.base.FeeSchedule;
import com.hedera.hapi.node.base.FileID;
import com.hedera.hapi.node.base.Key;
import com.hedera.hapi.node.base.KeyList;
import com.hedera.hapi.node.base.NodeAddress;
import com.hedera.hapi.node.base.NodeAddressBook;
import com.hedera.hapi.node.base.SemanticVersion;
import com.hedera.hapi.node.base.ServicesConfigurationList;
import com.hedera.hapi.node.base.Setting;
import com.hedera.hapi.node.base.SubType;
import com.hedera.hapi.node.base.Timestamp;
import com.hedera.hapi.node.base.TimestampSeconds;
import com.hedera.hapi.node.base.TransactionFeeSchedule;
import com.hedera.hapi.node.file.FileCreateTransactionBody;
import com.hedera.hapi.node.file.FileUpdateTransactionBody;
import com.hedera.hapi.node.state.addressbook.Node;
import com.hedera.hapi.node.state.common.EntityNumber;
import com.hedera.hapi.node.state.file.File;
import com.hedera.hapi.node.state.primitives.ProtoBytes;
import com.hedera.hapi.node.transaction.ExchangeRate;
import com.hedera.hapi.node.transaction.ExchangeRateSet;
import com.hedera.hapi.node.transaction.ThrottleDefinitions;
import com.hedera.hapi.platform.state.SingletonType;
import com.hedera.hapi.platform.state.StateKey;
import com.hedera.node.app.service.addressbook.ReadableNodeStore;
import com.hedera.node.app.service.file.FileService;
import com.hedera.node.app.spi.workflows.SystemContext;
import com.hedera.node.config.ConfigProvider;
import com.hedera.node.config.data.BootstrapConfig;
import com.hedera.node.config.data.EntitiesConfig;
import com.hedera.node.config.data.FilesConfig;
import com.hedera.node.config.data.HederaConfig;
import com.hedera.node.config.types.LongPair;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.swirlds.config.api.Configuration;
import com.swirlds.state.lifecycle.Schema;
import com.swirlds.state.lifecycle.StateDefinition;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.PublicKey;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HexFormat;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.Properties;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Singleton;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * The initial schema definition for the file service.
 * (FUTURE) When mod-service release is finalized, rename this class to e.g.
 * {@code Release47FileGenesisSchema} as it will no longer be appropriate to assume
 * this schema is always correct for the current version of the software.
 */
@Singleton
public class V0490FileSchema extends Schema<SemanticVersion> {

    private static final Logger logger = LogManager.getLogger(V0490FileSchema.class);

    public static final String FILES_KEY = "FILES";

    public static final int FILES_STATE_ID = StateKey.KeyOneOfType.FILESERVICE_I_FILES.protoOrdinal();

    public static final String FILES_STATE_LABEL = computeLabel(FileService.NAME, FILES_KEY);

    public static final String UPGRADE_DATA_STATE_KEY_PATTERN = "FileService_I_UPGRADE_DATA_%d";

    /**
     * The default throttle definitions resource. Used as the ultimate fallback if the configured file and resource is
     * not found.
     */
    private static final String DEFAULT_THROTTLES_RESOURCE = "genesis/throttles.json";

    /**
     * A hint to the database system of the expected maximum number of files we will store. This hint
     * is used by the database to optimize its indices. If more than this number of files are actually
     * stored, the database can handle that just fine.
     *
     * <p>If this number is changed, it will not have any effect on existing networks. Only new
     * deployments will use the updated hint.
     */
    private static final int MAX_FILES_HINT = 50_000;

    /**
     * The version of the schema.
     */
    private static final SemanticVersion VERSION = SemanticVersion.newBuilder().major(0).minor(49).patch(0).build();

    /**
     * Constructs a new {@link V0490FileSchema} instance with the given {@link ConfigProvider}.
     */
    @Inject
    public V0490FileSchema() {
        super(VERSION, SEMANTIC_VERSION_COMPARATOR);
    }

    @NonNull
    @Override
    @SuppressWarnings("rawtypes")
    public Set<StateDefinition> statesToCreate(@NonNull final Configuration config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ================================================================================================================
    // Creates and loads the Address Book into state
    public void createGenesisAddressBookAndNodeDetails(@NonNull final SystemContext systemContext, @NonNull final ReadableNodeStore nodeStore) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void updateAddressBookAndNodeDetailsAfterFreeze(@NonNull final SystemContext systemContext, @NonNull final ReadableNodeStore nodeStore) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void dispatchSynthFileUpdate(@NonNull final SystemContext systemContext, @NonNull final FileID fileId, @NonNull final Bytes contents) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Bytes nodeStoreNodeDetails(@NonNull final ReadableNodeStore nodeStore) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Bytes getHexStringBytesFromBytes(final Bytes rawBytes) {
        final String hexString = HexFormat.of().formatHex(rawBytes.toByteArray());
        return Bytes.wrap(Normalizer.normalize(hexString, Normalizer.Form.NFD).getBytes(UTF_8));
    }

    public Bytes nodeStoreAddressBook(@NonNull final ReadableNodeStore nodeStore) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ================================================================================================================
    // Creates and loads the initial Fee Schedule into state
    public void createGenesisFeeSchedule(@NonNull final SystemContext systemContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void createGenesisSimpleFeesSchedule(@NonNull final SystemContext systemContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Bytes genesisFeeSchedules(@NonNull final Configuration config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Bytes genesisSimpleFeesSchedules(@NonNull final Configuration config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CurrentAndNextFeeSchedule parseFeeSchedules(@NonNull final byte[] feeScheduleJsonBytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static FeeSchedule parseFeeSchedule(@NonNull final JsonNode scheduleNode) {
        final var builder = FeeSchedule.newBuilder();
        final var transactionFeeSchedules = new ArrayList<TransactionFeeSchedule>();
        final var transactionFeeScheduleIterator = scheduleNode.elements();
        while (transactionFeeScheduleIterator.hasNext()) {
            final var childNode = transactionFeeScheduleIterator.next();
            if (childNode.has("transactionFeeSchedule")) {
                final var transactionFeeScheduleNode = childNode.get("transactionFeeSchedule");
                final var feesContainer = transactionFeeScheduleNode.get("fees");
                final var feeDataList = new ArrayList<FeeData>();
                feesContainer.elements().forEachRemaining(feeNode -> feeDataList.add(parseFeeData(feeNode)));
                transactionFeeSchedules.add(TransactionFeeSchedule.newBuilder().hederaFunctionality(fromString(transactionFeeScheduleNode.get("hederaFunctionality").asText())).fees(feeDataList).build());
            } else if (childNode.has("expiryTime")) {
                final var expiryTime = childNode.get("expiryTime").asLong();
                builder.expiryTime(TimestampSeconds.newBuilder().seconds(expiryTime));
            } else {
                logger.warn("Unexpected node encountered while parsing fee schedule: {}", childNode);
            }
        }
        return builder.transactionFeeSchedule(transactionFeeSchedules).build();
    }

    private static FeeData parseFeeData(@NonNull final JsonNode feeNode) {
        return FeeData.newBuilder().subType((Optional.ofNullable(feeNode.get("subType")).map(JsonNode::asText).map(SubType::fromString).orElse(SubType.DEFAULT))).nodedata(parseFeeComponents(feeNode.get("nodedata"))).networkdata(parseFeeComponents(feeNode.get("networkdata"))).servicedata(parseFeeComponents(feeNode.get("servicedata"))).build();
    }

    private static FeeComponents parseFeeComponents(@NonNull final JsonNode componentNode) {
        final var feeComponents = FeeComponents.newBuilder().constant(componentNode.get("constant").asLong()).bpt(componentNode.get("bpt").asLong()).vpt(componentNode.get("vpt").asLong()).rbh(componentNode.get("rbh").asLong()).sbh(componentNode.get("sbh").asLong()).gas(componentNode.get("gas").asLong()).bpr(componentNode.get("bpr").asLong()).sbpr(componentNode.get("sbpr").asLong()).min(componentNode.get("min").asLong()).max(componentNode.get("max").asLong());
        // This is only used for ContractUpdate
        if (componentNode.get("tv") != null) {
            feeComponents.tv(componentNode.get("tv").asLong());
        }
        return feeComponents.build();
    }

    public static org.hiero.hapi.support.fees.FeeSchedule parseSimpleFeesSchedules(@NonNull final byte[] feeScheduleJsonBytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ================================================================================================================
    // Creates and loads the initial Exchange Rate into state
    public void createGenesisExchangeRate(@NonNull final SystemContext systemContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Bytes genesisExchangeRatesBytes(@NonNull final Configuration config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExchangeRateSet genesisMidnightRates(@NonNull final Configuration config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ================================================================================================================
    // Creates and loads the network properties into state
    public void createGenesisNetworkProperties(@NonNull final SystemContext systemContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Bytes genesisNetworkProperties(@NonNull final Configuration config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ================================================================================================================
    // Creates and loads the HAPI Permissions into state
    public void createGenesisHapiPermissions(@NonNull final SystemContext systemContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Bytes genesisHapiPermissions(@NonNull final Configuration config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Bytes parseConfigList(@NonNull final String purpose, @NonNull final String content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ================================================================================================================
    // Creates and loads the Throttle definitions into state
    public void createGenesisThrottleDefinitions(@NonNull final SystemContext systemContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Bytes genesisThrottleDefinitions(@NonNull final Configuration config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Load the throttle definitions from the bootstrap configuration.
     *
     * @param bootstrapConfig the bootstrap configuration
     * @return the throttle definitions proto as a byte array
     */
    private static byte[] loadBootstrapThrottleDefinitions(@NonNull BootstrapConfig bootstrapConfig) {
        // Get the path to the throttles resource
        final var throttleDefinitionsResource = bootstrapConfig.throttleDefsJsonResource();
        // Get the path to the throttles file
        final var throttleDefinitionsFile = bootstrapConfig.throttleDefsJsonFile();
        final var pathToThrottleDefinitions = Path.of(throttleDefinitionsFile);
        // If the file exists, load from there
        String throttleDefinitionsContent = null;
        if (Files.exists(pathToThrottleDefinitions)) {
            try {
                throttleDefinitionsContent = Files.readString(pathToThrottleDefinitions);
                logger.info("Throttle definitions loaded from {}", pathToThrottleDefinitions);
            } catch (IOException e) {
                logger.warn("Throttle definitions could not be loaded from {}, looking for fallback on classpath", pathToThrottleDefinitions);
            }
        }
        // Otherwise, load from the classpath. If that cannot be done, we have a totally broken build.
        if (throttleDefinitionsContent == null) {
            try (final var in = loadResourceInPackage(throttleDefinitionsResource)) {
                throttleDefinitionsContent = new String(requireNonNull(in).readAllBytes(), UTF_8);
                logger.info("Throttle definitions loaded from classpath resource {}", throttleDefinitionsResource);
            } catch (IOException | NullPointerException e) {
                logger.warn("Throttle definitions could not be loaded from classpath resource {}, using default fallback resource", throttleDefinitionsResource);
            }
        }
        if (throttleDefinitionsContent == null) {
            // Load the default throttle definitions resource
            try (final var in = loadResourceInPackage(DEFAULT_THROTTLES_RESOURCE)) {
                throttleDefinitionsContent = new String(requireNonNull(in).readAllBytes(), UTF_8);
                logger.info("Throttle definitions loaded from default fallback classpath resource {}", DEFAULT_THROTTLES_RESOURCE);
            } catch (IOException | NullPointerException e) {
                logger.fatal("Throttle definitions could not be loaded from default fallback classpath resource {}", DEFAULT_THROTTLES_RESOURCE);
                throw new IllegalArgumentException("Throttle definitions could not be loaded from default fallback classpath resource", e);
            }
        }
        // Parse the throttle definitions JSON file into a ServicesConfigurationList protobuf object
        return parseThrottleDefinitions(throttleDefinitionsContent);
    }

    public static byte[] parseThrottleDefinitions(@NonNull final String throttleJson) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ================================================================================================================
    // Creates and loads the software update file into state
    public void createGenesisSoftwareUpdateFiles(@NonNull final SystemContext systemContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Timestamp maxLifetimeExpiry(@NonNull final SystemContext systemContext) {
        return Timestamp.newBuilder().seconds(systemContext.now().getEpochSecond() + systemContext.configuration().getConfigData(EntitiesConfig.class).maxLifetime()).build();
    }

    private PublicKey getPublicKeyFromCertBytes(@NonNull final byte[] certBytes, long nodeId) {
        try {
            final var certificate = (X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(certBytes));
            return certificate.getPublicKey();
        } catch (final CertificateException e) {
            logger.error("Unable to extract RSA key for node{} from certificate bytes {}", nodeId, hex(certBytes), e);
        }
        return null;
    }

    private String readableKey(@Nullable final PublicKey publicKey) {
        if (publicKey == null) {
            return "";
        } else {
            return hex(publicKey.getEncoded());
        }
    }

    private static FileID createFileID(final long fileNum, @NonNull final Configuration config) {
        final var hederaConfig = config.getConfigData(HederaConfig.class);
        return FileID.newBuilder().realmNum(hederaConfig.realm()).shardNum(hederaConfig.shard()).fileNum(fileNum).build();
    }

    public static InputStream loadResourceInPackage(String resourcePath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Loads a resource from the root of any Jar file (not inside a package).
     */
    private static InputStream loadResourceInRoot(String resourceName) {
        return Thread.currentThread().getContextClassLoader().getResourceAsStream(resourceName);
    }
}
