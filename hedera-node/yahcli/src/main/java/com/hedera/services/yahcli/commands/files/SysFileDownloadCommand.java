// SPDX-License-Identifier: Apache-2.0
package com.hedera.services.yahcli.commands.files;

import com.hedera.services.bdd.spec.HapiSpec;
import com.hedera.services.yahcli.config.ConfigUtils;
import com.hedera.services.yahcli.suites.SysFileDownloadSuite;
import com.hedera.services.yahcli.util.ParseUtils;
import java.util.Arrays;
import java.util.concurrent.Callable;
import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.ParentCommand;

@Command(name = "download", subcommands = { picocli.CommandLine.HelpCommand.class }, description = "Downloads system files")
public class SysFileDownloadCommand implements Callable<Integer> {

    @ParentCommand
    private SysFilesCommand sysFilesCommand;

    @CommandLine.Option(names = { "-d", "--dest-dir" }, paramLabel = "destination directory", defaultValue = "{network}/sysfiles/")
    private String destDir;

    @CommandLine.Parameters(arity = "1..*", paramLabel = "<sysfiles>", description = "one or more from " + "{ address-book, node-details, fees, rates, props, " + "permissions, throttles, software-zip, telemetry-zip } (or " + "{ 101, 102, 111, 112, 121, 122, 123, 150, 159 })---or 'all'")
    private String[] sysFiles;

    @Override
    public Integer call() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
