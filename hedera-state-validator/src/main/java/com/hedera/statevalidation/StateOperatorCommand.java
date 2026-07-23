// SPDX-License-Identifier: Apache-2.0
package com.hedera.statevalidation;

import java.io.File;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Parameters;

@Command(name = "operator", mixinStandardHelpOptions = true, subcommands = { ValidateCommand.class, AnalyzeCommand.class, IntrospectCommand.class, ExportCommand.class, SortedExportCommand.class, DiffCommand.class, CompactionCommand.class, ApplyBlocksCommand.class }, description = "CLI tool with validation and introspection modes.")
public class StateOperatorCommand implements Runnable {

    private static final Logger log = LogManager.getLogger(StateOperatorCommand.class);

    @Parameters(index = "0", description = "State directory.")
    private File stateDir;

    // shorthand for subcommands
    void initializeStateDir() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void run() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void main(String[] args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    File getStateDir() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
