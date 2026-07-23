// SPDX-License-Identifier: Apache-2.0
package com.hedera.services.yahcli.commands.fees;

import com.hedera.services.yahcli.config.ConfigUtils;
import com.hedera.services.yahcli.suites.CostOfEveryThingSuite;
import java.util.concurrent.Callable;
import picocli.CommandLine;

@CommandLine.Command(name = "list-base-prices", subcommands = { CommandLine.HelpCommand.class }, description = "List base prices for all operations")
public class FeeBasePriceCommand implements Callable<Integer> {

    @CommandLine.ParentCommand
    FeesCommand feesCommand;

    @CommandLine.Parameters(arity = "1..*", paramLabel = "<services>", description = "services ('crypto', 'consensus', 'token', 'file', 'contract', 'scheduled')  \n" + "or 'all' to get fees for all basic operations ")
    String[] services;

    @Override
    public Integer call() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void printTable(final StringBuilder feeTableSB) {
        System.out.println(feeTableSB.toString());
    }
}
