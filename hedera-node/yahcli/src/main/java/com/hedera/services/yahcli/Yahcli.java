// SPDX-License-Identifier: Apache-2.0
package com.hedera.services.yahcli;

import com.hedera.services.yahcli.commands.accounts.AccountsCommand;
import com.hedera.services.yahcli.commands.accounts.SetupStakeCommand;
import com.hedera.services.yahcli.commands.fees.FeesCommand;
import com.hedera.services.yahcli.commands.files.SysFilesCommand;
import com.hedera.services.yahcli.commands.ivy.IvyCommand;
import com.hedera.services.yahcli.commands.keys.KeysCommand;
import com.hedera.services.yahcli.commands.nodes.NodesCommand;
import com.hedera.services.yahcli.commands.registerednodes.RegisteredNodesCommand;
import com.hedera.services.yahcli.commands.schedules.ScheduleCommand;
import com.hedera.services.yahcli.commands.system.FreezeAbortCommand;
import com.hedera.services.yahcli.commands.system.FreezeOnlyCommand;
import com.hedera.services.yahcli.commands.system.FreezeUpgradeCommand;
import com.hedera.services.yahcli.commands.system.PrepareUpgradeCommand;
import com.hedera.services.yahcli.commands.system.TelemetryUpgradeCommand;
import com.hedera.services.yahcli.commands.system.VersionInfoCommand;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.concurrent.Callable;
import org.apache.logging.log4j.Level;
import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.HelpCommand;
import picocli.CommandLine.Model.CommandSpec;
import picocli.CommandLine.Option;
import picocli.CommandLine.ParameterException;
import picocli.CommandLine.Spec;

@Command(name = "yahcli", subcommands = { HelpCommand.class, KeysCommand.class, AccountsCommand.class, ScheduleCommand.class, SysFilesCommand.class, FeesCommand.class, FreezeAbortCommand.class, FreezeOnlyCommand.class, PrepareUpgradeCommand.class, FreezeUpgradeCommand.class, TelemetryUpgradeCommand.class, VersionInfoCommand.class, SetupStakeCommand.class, NodesCommand.class, RegisteredNodesCommand.class, IvyCommand.class }, description = "Performs DevOps-type actions against a Hedera Services network")
public class Yahcli implements Callable<Integer> {

    public static final long NO_FIXED_FEE = Long.MIN_VALUE;

    public static final String DEFAULT_LOG_LEVEL = "WARN";

    @Spec
    CommandSpec spec;

    @Option(names = { "-f", "--fixed-fee" }, paramLabel = "fee", defaultValue = "" + NO_FIXED_FEE)
    Long fixedFee;

    @Option(names = { "-n", "--network" }, paramLabel = "network")
    String net;

    @Option(names = { "-a", "--node-account" }, paramLabel = "node account")
    String nodeAccount;

    @Option(names = { "-i", "--node-ip" }, paramLabel = "node IPv4 address")
    String nodeIpv4Addr;

    @Option(names = { "-p", "--payer" }, paramLabel = "payer")
    String payer;

    @Option(names = { "-s", "--schedule" }, paramLabel = "schedule", description = "true if the transaction should be scheduled, false otherwise")
    boolean schedule;

    @Option(names = { "-c", "--config" }, paramLabel = "config YAML", defaultValue = "config.yml")
    String configLoc;

    @Option(names = { "-w", "--working-dir" }, paramLabel = "working directory", defaultValue = ".")
    String workingDir;

    @Option(names = { "-o", "--output-file" }, paramLabel = "output file for messages")
    String outputFile;

    @Option(names = { "-v", "--verbose" }, paramLabel = "log level", description = "one of : WARN, INFO and DEBUG", defaultValue = DEFAULT_LOG_LEVEL)
    String loglevel;

    @Override
    public Integer call() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void main(String... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getNet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getPayer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isScheduled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getConfigLoc() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getWorkingDir() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public String getOutputFile() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CommandSpec getSpec() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Long getFixedFee() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getNodeAccount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Level getLogLevel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getNodeIpv4Addr() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
