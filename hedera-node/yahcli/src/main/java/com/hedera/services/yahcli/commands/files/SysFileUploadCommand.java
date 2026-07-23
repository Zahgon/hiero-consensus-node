// SPDX-License-Identifier: Apache-2.0
package com.hedera.services.yahcli.commands.files;

import com.hedera.services.bdd.spec.HapiSpec;
import com.hedera.services.bdd.spec.transactions.TxnUtils;
import com.hedera.services.yahcli.config.ConfigManager;
import com.hedera.services.yahcli.config.ConfigUtils;
import com.hedera.services.yahcli.suites.SysFileUploadSuite;
import com.hedera.services.yahcli.util.ParseUtils;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import picocli.CommandLine;

@CommandLine.Command(name = "upload", subcommands = { picocli.CommandLine.HelpCommand.class }, description = "Uploads a system file")
public class SysFileUploadCommand implements Callable<Integer> {

    private static final int DEFAULT_BYTES_PER_APPEND = TxnUtils.BYTES_4K;

    private static final int DEFAULT_APPENDS_PER_BURST = 256;

    public static AtomicReference<String> activeSrcDir = new AtomicReference<>();

    @CommandLine.ParentCommand
    private SysFilesCommand sysFilesCommand;

    @CommandLine.Option(names = { "-s", "--source-dir" }, paramLabel = "source directory", defaultValue = "{network}/sysfiles/")
    private String srcDir;

    @CommandLine.Option(names = { "--dry-run" }, description = "only write the serialized form of the system file to disk, do not send a" + " FileUpdate")
    private boolean dryRun;

    @CommandLine.Option(names = { "--bytes-per-append" }, description = "number of bytes to add in each append to a special file (default " + DEFAULT_BYTES_PER_APPEND + ")")
    private Integer bytesPerAppend;

    @CommandLine.Option(names = { "--appends-per-burst" }, description = "number of appends to \"burst\" when uploading a special file (default " + DEFAULT_APPENDS_PER_BURST + ")")
    private Integer appendsPerBurst;

    @CommandLine.Option(names = { "--restart-from-failure" }, description = "try to only append missing content")
    private Boolean restartFromFailure;

    @CommandLine.Parameters(arity = "1", paramLabel = "<sysfile>", description = "one of " + "{ address-book, node-details, fees, rates, props, " + "permissions, throttles, software-zip, telemetry-zip } (or " + "{ 101, 102, 111, 112, 121, 122, 123, 150, 159 })")
    private String sysFile;

    @Override
    public Integer call() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String failureWarning(final HapiSpec.Failure cause) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String describeFailure(final HapiSpec.Failure cause) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String summarizeCauseChain(final Throwable t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isSpecialFile(ConfigManager config) {
        final var normalizedSysFile = ParseUtils.normalizePossibleIdLiteral(config, sysFile);
        return "software-zip".equals(normalizedSysFile) || "150".equals(normalizedSysFile) || "telemetry-zip".equals(normalizedSysFile) || "159".equals(normalizedSysFile);
    }
}
