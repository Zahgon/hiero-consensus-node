// SPDX-License-Identifier: Apache-2.0
package com.hedera.statevalidation;

import com.hedera.statevalidation.exporter.DiffExporter;
import com.hedera.statevalidation.util.StateUtils;
import com.swirlds.state.merkle.VirtualMapState;
import java.io.File;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jspecify.annotations.NonNull;
import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;
import picocli.CommandLine.Parameters;

/**
 * Compares two states and creates files that can be used to diff them.
 */
@Command(name = "diff", description = "Compares two states and creates a diff.")
public class DiffCommand implements Runnable {

    private static final Logger log = LogManager.getLogger(DiffCommand.class);

    private static final String STATE_1 = "STATE1";

    private static final String STATE_2 = "STATE2";

    @CommandLine.ParentCommand
    private StateOperatorCommand parent;

    @Parameters(index = "0", description = "Second state directory.")
    private File stateDir2;

    @Option(names = { "-s", "--service-name" }, description = "Service name.")
    private String serviceName;

    @Option(names = { "-k", "--state-key" }, description = "State key.")
    private String stateKey;

    @Option(names = { "-o", "--out" }, required = true, description = "Resulting diff directory path.")
    private String outputDirStr;

    @Override
    public void run() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    private String getTmpDir(File parentDir) {
        return parentDir.toPath().resolve("tmp").toFile().getAbsolutePath();
    }
}
