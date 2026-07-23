// SPDX-License-Identifier: Apache-2.0
package com.hedera.services.yahcli.commands.system;

import com.hedera.services.bdd.spec.HapiSpec;
import com.hedera.services.yahcli.Yahcli;
import com.hedera.services.yahcli.config.ConfigUtils;
import com.hedera.services.yahcli.suites.FreezeHelperSuite;
import java.util.concurrent.Callable;
import picocli.CommandLine;

@CommandLine.Command(name = "freeze-abort", subcommands = { picocli.CommandLine.HelpCommand.class }, description = "Aborts any scheduled freeze and discards any staged NMT upgrade")
public class FreezeAbortCommand implements Callable<Integer> {

    @CommandLine.ParentCommand
    private Yahcli yahcli;

    @Override
    public Integer call() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
