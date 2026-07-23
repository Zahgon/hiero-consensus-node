// SPDX-License-Identifier: Apache-2.0
package com.hedera.services.yahcli.commands.registerednodes;

import static com.hedera.services.bdd.spec.HapiPropertySource.asBlockNodeEndpoint;
import static com.hedera.services.bdd.spec.HapiPropertySource.asGeneralServiceEndpoint;
import static com.hedera.services.bdd.spec.HapiPropertySource.asMirrorNodeEndpoint;
import static com.hedera.services.bdd.spec.HapiPropertySource.asRpcRelayEndpoint;
import static com.hedera.services.yahcli.commands.nodes.NodesCommand.validateKeyAt;
import com.hedera.services.bdd.spec.HapiSpec;
import com.hedera.services.yahcli.config.ConfigUtils;
import com.hedera.services.yahcli.suites.CreateRegisteredNodeSuite;
import com.hederahashgraph.api.proto.java.RegisteredServiceEndpoint;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import picocli.CommandLine;

@CommandLine.Command(name = "create", subcommands = { CommandLine.HelpCommand.class }, description = "Creates a new registered node")
public class CreateRegisteredNodeCommand implements Callable<Integer> {

    @CommandLine.ParentCommand
    RegisteredNodesCommand registeredNodesCommand;

    @CommandLine.Option(names = { "-d", "--description" }, paramLabel = "description for the new registered node")
    @Nullable
    String description;

    @CommandLine.Option(names = { "--blockNodeEndpoint" }, paramLabel = "block node endpoint, format: addr:port:api1[,api2][:tls]", arity = "0..*")
    List<String> blockNodeEndpoints;

    @CommandLine.Option(names = { "--mirrorNodeEndpoint" }, paramLabel = "mirror node endpoint, format: addr:port[:tls]", arity = "0..*")
    List<String> mirrorNodeEndpoints;

    @CommandLine.Option(names = { "--rpcRelayEndpoint" }, paramLabel = "RPC relay endpoint, format: addr:port[:tls]", arity = "0..*")
    List<String> rpcRelayEndpoints;

    @CommandLine.Option(names = { "--generalServiceEndpoint" }, paramLabel = "general service endpoint, format: addr:port[:description][:tls]", arity = "0..*")
    List<String> generalServiceEndpoints;

    @CommandLine.Option(names = { "-k", "--adminKey" }, paramLabel = "path to the admin key to use", required = true)
    String adminKeyPath;

    @Override
    public Integer call() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
