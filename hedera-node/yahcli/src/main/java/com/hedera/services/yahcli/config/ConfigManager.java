// SPDX-License-Identifier: Apache-2.0
package com.hedera.services.yahcli.config;

import static com.hedera.node.app.hapi.utils.keys.Ed25519Utils.readKeyPairFrom;
import static com.hedera.node.app.hapi.utils.keys.Secp256k1Utils.readECKeyFrom;
import static com.hedera.services.bdd.spec.HapiPropertySource.asEntityString;
import static com.hedera.services.bdd.spec.HapiSpecSetup.loadKeyOrThrow;
import static com.hedera.services.bdd.spec.transactions.TxnUtils.randomAlphaNumeric;
import static com.hedera.services.yahcli.config.ConfigUtils.keyFileFor;
import static com.hedera.services.yahcli.output.StdoutYahcliOutput.STDOUT_YAHCLI_OUTPUT;
import static com.hedera.services.yahcli.util.ParseUtils.normalizePossibleIdLiteral;
import static java.util.Objects.requireNonNull;
import com.hedera.services.bdd.spec.HapiPropertySource;
import com.hedera.services.bdd.spec.HapiSpec;
import com.hedera.services.bdd.spec.props.NodeConnectInfo;
import com.hedera.services.bdd.spec.transactions.TxnUtils;
import com.hedera.services.bdd.spec.utilops.inventory.AccessoryUtils;
import com.hedera.services.bdd.suites.utils.sysfiles.serdes.StandardSerdes;
import com.hedera.services.bdd.suites.utils.sysfiles.serdes.ThrottlesJsonToGrpcBytes;
import com.hedera.services.yahcli.Yahcli;
import com.hedera.services.yahcli.config.domain.GlobalConfig;
import com.hedera.services.yahcli.config.domain.NetConfig;
import com.hedera.services.yahcli.config.domain.NodeConfig;
import com.hedera.services.yahcli.output.FileYahcliOutput;
import com.hedera.services.yahcli.output.YahcliOutput;
import com.hederahashgraph.api.proto.java.AccountID;
import com.hederahashgraph.api.proto.java.Key;
import com.hederahashgraph.api.proto.java.RealmID;
import com.hederahashgraph.api.proto.java.ShardID;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.security.PrivateKey;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.UnaryOperator;
import java.util.stream.Collectors;
import org.yaml.snakeyaml.LoaderOptions;
import org.yaml.snakeyaml.Yaml;
import org.yaml.snakeyaml.constructor.Constructor;
import picocli.CommandLine;

public class ConfigManager {

    private static final long MISSING_NODE_ACCOUNT = -1;

    private final Yahcli yahcli;

    private final GlobalConfig global;

    private String defaultPayer;

    private String defaultNodeAccount;

    private String targetName;

    private String workingDir;

    private NetConfig targetNet;

    private YahcliOutput output;

    public ConfigManager(Yahcli yahcli, GlobalConfig global) {
        this.yahcli = yahcli;
        this.global = global;
    }

    public static YahcliOutput outputFrom(Yahcli yahcli) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ConfigManager from(Yahcli yahcli) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long defaultPayerNumOrThrow() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public YahcliOutput output() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public YahcliKeys keys() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int networkSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, String> asSpecConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<NodeConnectInfo> asNodeInfos() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isAllowListEmptyOrContainsAccount(long account) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void addPayerConfig(Map<String, String> specConfig, String payerId) {
        specConfig.put("default.payer", payerId);
        final var typedNum = "account" + defaultPayer;
        var optKeyFile = keyFileFor(keysLoc(), typedNum);
        if (optKeyFile.isEmpty()) {
            fail(String.format("No key available for account %s at '%s'", payerId, Paths.get(keysLoc() + File.separator + typedNum).toAbsolutePath()));
        }
        var keyFile = optKeyFile.get();
        if (keyFile.getAbsolutePath().endsWith("pem")) {
            Optional<String> finalPassphrase = getFinalPassphrase(keyFile);
            if (!isValid(keyFile, finalPassphrase)) {
                fail(String.format("No valid passphrase could be obtained for PEM %s!", keyFile.getName()));
            }
            // clear genesis payer pem resource and then set the new payer as default
            specConfig.put("default.payer.pemKeyResource", "");
            specConfig.put("default.payer.pemKeyLoc", keyFile.getPath());
            specConfig.put("default.payer.pemKeyPassphrase", finalPassphrase.get());
        } else if (keyFile.getAbsolutePath().endsWith("words")) {
            specConfig.put("default.payer.mnemonicFile", keyFile.getAbsolutePath());
        } else {
            try {
                var key = Files.readString(keyFile.toPath()).trim();
                specConfig.put("default.payer.key", key);
            } catch (IOException e) {
                fail(String.format("Key file %s is inaccessible!", keyFile.getPath()));
            }
        }
    }

    private Optional<String> getFinalPassphrase(File keyFile) {
        String fromEnv;
        if ((fromEnv = System.getenv("YAHCLI_PASSPHRASE")) != null) {
            return Optional.of(fromEnv);
        }
        Optional<String> finalPassphrase = Optional.empty();
        var optPassFile = AccessoryUtils.passFileFor(keyFile);
        if (optPassFile.isPresent()) {
            try {
                finalPassphrase = Optional.of(Files.readString(optPassFile.get().toPath()).trim());
            } catch (IOException e) {
                System.out.println(String.format("Password file inaccessible for PEM %s ('%s')!", keyFile.getName(), e.getMessage()));
            }
        }
        if (!isValid(keyFile, finalPassphrase)) {
            var prompt = "Please enter the passphrase for key file " + keyFile;
            finalPassphrase = AccessoryUtils.promptForPassphrase(keyFile.getPath(), prompt, 3);
        }
        return finalPassphrase;
    }

    public static boolean isValid(File keyFile, Optional<String> passphrase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean unlocks(File keyFile, String passphrase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String keysLoc() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String scenariosDirOrThrow() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean useFixedFee() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long fixedFee() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int numNodesInTargetNet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<Long> nodeIdsInTargetNet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void assertNoMissingDefaults() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void assertDefaultNodeAccountIsKnown() {
        final var normalizedNodeAccount = normalizePossibleIdLiteral(this, yahcli.getNodeAccount());
        final var nodeAccountToUse = Optional.ofNullable(normalizedNodeAccount).orElse(String.valueOf(targetNet.getDefaultNodeAccount()));
        // Validate that the node account exists in the network configuration
        if (normalizedNodeAccount != null) {
            try {
                final var accountNum = Long.parseLong(normalizedNodeAccount);
                final var nodeExists = targetNet.getNodes().stream().anyMatch(node -> node.getAccount() == accountNum);
                if (!nodeExists) {
                    final var availableAccounts = targetNet.getNodes().stream().map(NodeConfig::getAccount).map(String::valueOf).collect(Collectors.joining(", "));
                    fail(String.format("Node account '%s' does not exist in network '%s'. Available node accounts: %s", normalizedNodeAccount, targetName, availableAccounts.isEmpty() ? "(none)" : availableAccounts));
                }
            } catch (NumberFormatException e) {
                fail(String.format("Invalid node account format '%s' for network '%s'. Expected a numeric account ID.", normalizedNodeAccount, targetName));
            }
        }
        defaultNodeAccount = nodeAccountToUse;
    }

    private void assertDefaultPayerIsKnown() {
        final var normalizedPayer = normalizePossibleIdLiteral(this, yahcli.getPayer());
        if (normalizedPayer == null && (targetNet.getDefaultPayer() == null || targetNet.getDefaultPayer().isBlank())) {
            fail(String.format("No payer was specified, and no default is available in %s for network" + " '%s'", yahcli.getConfigLoc(), targetName));
        }
        defaultPayer = Optional.ofNullable(normalizedPayer).orElse(targetNet.getDefaultPayer());
    }

    private void assertTargetNetIsKnown() {
        if (yahcli.getNet() == null && global.getDefaultNetwork() == null && global.getNetworks().size() != 1) {
            fail(String.format("No target network was specified, and no default from %d networks is" + " given in %s", global.getNetworks().size(), yahcli.getConfigLoc()));
        }
        targetName = Optional.ofNullable(yahcli.getNet()).orElse(Optional.ofNullable(global.getDefaultNetwork()).orElse(global.getNetworks().keySet().iterator().next()));
        if (!global.getNetworks().containsKey(targetName)) {
            fail(String.format("Target network '%s' not configured in %s, only %s are known", targetName, yahcli.getConfigLoc(), global.getNetworks().keySet().stream().map(s -> "'" + s + "'").collect(Collectors.toList())));
        }
        targetNet = global.getNetworks().get(targetName);
        if (yahcli.getNodeIpv4Addr() != null) {
            final var ip = yahcli.getNodeIpv4Addr();
            final var normalizedNodeAccount = normalizePossibleIdLiteral(this, yahcli.getNodeAccount());
            var nodeAccount = (normalizedNodeAccount == null) ? MISSING_NODE_ACCOUNT : Long.parseLong(normalizedNodeAccount);
            final var nodes = targetNet.getNodes();
            if (nodeAccount == MISSING_NODE_ACCOUNT) {
                for (final var node : nodes) {
                    if (ip.equals(node.getIpv4Addr())) {
                        nodeAccount = node.getAccount();
                        break;
                    }
                }
            }
            if (nodeAccount == MISSING_NODE_ACCOUNT) {
                fail(String.format("Account of node with ip '%s' was not specified, and not in" + " config.yml", ip));
            }
            final var overrideConfig = new NodeConfig();
            overrideConfig.setIpv4Addr(ip);
            overrideConfig.setShard(targetNet.getShard());
            overrideConfig.setRealm(targetNet.getRealm());
            overrideConfig.setAccount(nodeAccount);
            targetNet.setNodes(List.of(overrideConfig));
        }
    }

    private void fail(String msg) {
        throw new CommandLine.ParameterException(yahcli.getSpec().commandLine(), msg);
    }

    public AccountID getDefaultPayer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTargetName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getWorkingDir() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ShardID shard() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RealmID realm() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
