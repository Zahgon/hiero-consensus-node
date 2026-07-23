// SPDX-License-Identifier: Apache-2.0
package com.hedera.services.yahcli.commands.registerednodes;

import static com.hedera.services.bdd.spec.HapiPropertySource.asBlockNodeEndpoint;
import static com.hedera.services.bdd.spec.HapiPropertySource.asGeneralServiceEndpoint;
import static com.hedera.services.bdd.spec.HapiPropertySource.asMirrorNodeEndpoint;
import static com.hedera.services.bdd.spec.HapiPropertySource.asRpcRelayEndpoint;
import static com.hedera.services.yahcli.commands.nodes.NodesCommand.validateKeyAt;
import static com.hedera.services.yahcli.util.ParseUtils.normalizePossibleIdLiteral;
import com.hedera.services.bdd.spec.HapiSpec;
import com.hedera.services.yahcli.config.ConfigUtils;
import com.hedera.services.yahcli.suites.UpdateRegisteredNodeSuite;
import com.hederahashgraph.api.proto.java.RegisteredServiceEndpoint;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import picocli.CommandLine;

@CommandLine.Command(name = "update", subcommands = { CommandLine.HelpCommand.class }, description = "Updates an existing registered node")
public class UpdateRegisteredNodeCommand implements Callable<Integer> {

    @CommandLine.ParentCommand
    RegisteredNodesCommand registeredNodesCommand;

    @CommandLine.Option(names = { "-n", "--nodeId" }, paramLabel = "id of the registered node to update", required = true)
    String nodeId;

    @CommandLine.Option(names = { "-d", "--description" }, paramLabel = "updated description for the registered node")
    @Nullable
    String description;

    @CommandLine.Option(names = { "--blockNodeEndpoint" }, paramLabel = "updated block node endpoint, format: addr:port:api1[,api2][:tls]", arity = "0..*")
    @Nullable
    List<String> blockNodeEndpoints;

    @CommandLine.Option(names = { "--mirrorNodeEndpoint" }, paramLabel = "updated mirror node endpoint, format: addr:port[:tls]", arity = "0..*")
    @Nullable
    List<String> mirrorNodeEndpoints;

    @CommandLine.Option(names = { "--rpcRelayEndpoint" }, paramLabel = "updated RPC relay endpoint, format: addr:port[:tls]", arity = "0..*")
    @Nullable
    List<String> rpcRelayEndpoints;

    @CommandLine.Option(names = { "--generalServiceEndpoint" }, paramLabel = "updated general service endpoint, format: addr:port[:description][:tls]", arity = "0..*")
    @Nullable
    List<String> generalServiceEndpoints;

    @CommandLine.Option(names = { "-k", "--adminKey" }, paramLabel = "path to the current admin key to use")
    @Nullable
    String adminKeyPath;

    @CommandLine.Option(names = { "-nk", "--newAdminKey" }, paramLabel = "path to the updated admin key to use")
    @Nullable
    String newAdminKeyPath;

    @Override
    public Integer call() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    private List<RegisteredServiceEndpoint> buildEndpoints() {
        final List<RegisteredServiceEndpoint> endpoints = new ArrayList<>();
        if (blockNodeEndpoints != null) {
            for (final var s : blockNodeEndpoints) {
                endpoints.add(asBlockNodeEndpoint(s));
            }
        }
        if (mirrorNodeEndpoints != null) {
            for (final var s : mirrorNodeEndpoints) {
                endpoints.add(asMirrorNodeEndpoint(s));
            }
        }
        if (rpcRelayEndpoints != null) {
            for (final var s : rpcRelayEndpoints) {
                endpoints.add(asRpcRelayEndpoint(s));
            }
        }
        if (generalServiceEndpoints != null) {
            for (final var s : generalServiceEndpoints) {
                endpoints.add(asGeneralServiceEndpoint(s));
            }
        }
        return endpoints.isEmpty() ? null : endpoints;
    }
}
