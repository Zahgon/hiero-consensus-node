// SPDX-License-Identifier: Apache-2.0
package com.hedera.services.yahcli.commands.registerednodes;

import static com.hedera.services.yahcli.commands.nodes.NodesCommand.validateKeyAt;
import static com.hedera.services.yahcli.util.ParseUtils.normalizePossibleIdLiteral;
import com.hedera.services.bdd.spec.HapiSpec;
import com.hedera.services.yahcli.config.ConfigUtils;
import com.hedera.services.yahcli.suites.DeleteRegisteredNodeSuite;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.concurrent.Callable;
import picocli.CommandLine;

@CommandLine.Command(name = "delete", subcommands = { CommandLine.HelpCommand.class }, description = "Delete a registered node")
public class DeleteRegisteredNodeCommand implements Callable<Integer> {

    @CommandLine.ParentCommand
    RegisteredNodesCommand registeredNodesCommand;

    @CommandLine.Option(names = { "-n", "--nodeId" }, paramLabel = "id of the registered node to delete", required = true)
    String nodeId;

    @CommandLine.Option(names = { "-k", "--adminKey" }, paramLabel = "path to the admin key to use")
    @Nullable
    String adminKeyPath;

    @Override
    public Integer call() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
