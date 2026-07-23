// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.pcli;

import static org.hiero.consensus.pcli.utility.CommandBuilder.buildCommandLine;
import static org.hiero.consensus.pcli.utility.CommandBuilder.whitelistCliPackage;
import com.swirlds.base.formatting.TextEffect;
import com.swirlds.common.startup.Log4jSetup;
import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import org.hiero.consensus.pcli.utility.CommandBuilder;
import org.hiero.consensus.pcli.utility.PlatformCliLogo;
import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;
import picocli.CommandLine.ParseResult;

/**
 * The Hiero Platform CLI.
 */
@Command(name = "pcli", version = "0.40.0", mixinStandardHelpOptions = true, description = "Miscellaneous platform utilities.")
public class Pcli extends AbstractCommand {

    @Option(names = { "-B", "--banner" }, description = "Show the ASCII banner on startup")
    private boolean showBanner = false;

    @Option(names = { "--no-color" }, description = "Disable colored output")
    private boolean noColor = false;

    @Option(names = { "--log4j" }, description = "Path to log4j configuration file")
    private Path log4jPath;

    @Option(names = { "-C", "--cli" }, description = "Package prefix where CLI commands/subcommands can be found. " + "Commands annotated with '@SubcommandOf' in these packages are automatically integrated into pcli.")
    private List<String> cliPackagePrefixes;

    /**
     * Custom execution strategy that handles setup before running commands.
     */
    static class SetupExecutionStrategy implements CommandLine.IExecutionStrategy {

        @Override
        public int execute(final ParseResult parseResult) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @SuppressWarnings("java:S106")
    public static void main(final String[] args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
