// SPDX-License-Identifier: Apache-2.0
package com.hedera.services.yahcli.commands.nodes;

import static com.hedera.services.yahcli.util.ParseUtils.normalizePossibleIdLiteral;
import com.hedera.services.bdd.spec.HapiSpec;
import com.hedera.services.yahcli.config.ConfigUtils;
import com.hedera.services.yahcli.suites.DeleteNodeSuite;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.concurrent.Callable;
import picocli.CommandLine;

@CommandLine.Command(name = "delete", subcommands = { CommandLine.HelpCommand.class }, description = "Delete a node")
public class DeleteCommand implements Callable<Integer> {

    @CommandLine.ParentCommand
    NodesCommand nodesCommand;

    @CommandLine.Option(names = { "-n", "--nodeId" }, paramLabel = "node id for deletion")
    String nodeId;

    @CommandLine.Option(names = { "-k", "--adminKey" }, paramLabel = "path to the admin key to use")
    @Nullable
    String adminKeyPath;

    @Override
    public Integer call() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private long validatedNodeId(@NonNull final String nodeId) {
        try {
            return Long.parseLong(nodeId);
        } catch (Exception e) {
            throw new CommandLine.ParameterException(nodesCommand.getYahcli().getSpec().commandLine(), "Invalid node id '" + nodeId + "'");
        }
    }
}
