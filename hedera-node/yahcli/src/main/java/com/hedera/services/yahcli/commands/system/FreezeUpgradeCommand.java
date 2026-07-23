// SPDX-License-Identifier: Apache-2.0
package com.hedera.services.yahcli.commands.system;

import static com.hedera.services.bdd.spec.HapiPropertySource.asEntityString;
import static com.hedera.services.yahcli.util.ParseUtils.normalizePossibleIdLiteral;
import com.hedera.services.bdd.spec.HapiSpec;
import com.hedera.services.yahcli.Yahcli;
import com.hedera.services.yahcli.config.ConfigUtils;
import com.hedera.services.yahcli.suites.UpgradeHelperSuite;
import com.hedera.services.yahcli.suites.Utils;
import java.util.concurrent.Callable;
import org.hiero.base.utility.CommonUtils;
import picocli.CommandLine;

@CommandLine.Command(name = "freeze-upgrade", subcommands = { picocli.CommandLine.HelpCommand.class }, description = "Schedules a staged NMT software upgrade")
public class FreezeUpgradeCommand implements Callable<Integer> {

    @CommandLine.ParentCommand
    private Yahcli yahcli;

    @CommandLine.Option(names = { "-f", "--upgrade-file-num" }, paramLabel = "Number of the upgrade ZIP file", defaultValue = "150")
    private String upgradeFileNum;

    @CommandLine.Option(names = { "-h", "--upgrade-zip-hash" }, paramLabel = "Hex-encoded SHA-384 hash of the upgrade ZIP")
    private String upgradeFileHash;

    @CommandLine.Option(names = { "-s", "--start-time" }, paramLabel = "Upgrade start time in UTC (yyyy-MM-dd.HH:mm:ss)")
    private String startTime;

    @Override
    public Integer call() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
