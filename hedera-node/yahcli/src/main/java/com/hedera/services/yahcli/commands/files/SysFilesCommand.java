// SPDX-License-Identifier: Apache-2.0
package com.hedera.services.yahcli.commands.files;

import com.hedera.services.yahcli.Yahcli;
import com.hedera.services.yahcli.config.ConfigManager;
import com.hedera.services.yahcli.config.ConfigUtils;
import java.io.File;
import java.util.concurrent.Callable;
import picocli.CommandLine.Command;
import picocli.CommandLine.ParentCommand;

@Command(name = "sysfiles", subcommands = { picocli.CommandLine.HelpCommand.class, SpecialFileHashCommand.class, SysFileDownloadCommand.class, SysFileUploadCommand.class }, description = "Uploads/downloads system files")
public class SysFilesCommand implements Callable<Integer> {

    @ParentCommand
    Yahcli yahcli;

    static String resolvedDir(String literal, ConfigManager config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Integer call() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Yahcli getYahcli() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
