// SPDX-License-Identifier: Apache-2.0
package com.hedera.services.yahcli.commands.fees;

import com.hedera.services.yahcli.Yahcli;
import java.util.concurrent.Callable;
import picocli.CommandLine;

@CommandLine.Command(name = "fees", subcommands = { picocli.CommandLine.HelpCommand.class, FeeBasePriceCommand.class }, description = "Reports network fees")
public class FeesCommand implements Callable<Integer> {

    @CommandLine.ParentCommand
    Yahcli yahcli;

    @Override
    public Integer call() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Yahcli getYahcli() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
