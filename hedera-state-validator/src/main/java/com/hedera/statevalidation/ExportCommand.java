// SPDX-License-Identifier: Apache-2.0
package com.hedera.statevalidation;

import com.hedera.statevalidation.exporter.JsonExporter;
import com.hedera.statevalidation.util.StateUtils;
import com.swirlds.state.merkle.VirtualMapState;
import java.io.File;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;
import picocli.CommandLine.ParentCommand;

@Command(name = "export", description = "Exports the state.")
public class ExportCommand implements Runnable {

    private static final Logger log = LogManager.getLogger(ExportCommand.class);

    @ParentCommand
    private StateOperatorCommand parent;

    @Option(names = { "-s", "--service-name" }, description = "Service name.")
    private String serviceName;

    @Option(names = { "-k", "--state-key" }, description = "State key.")
    private String stateKey;

    @Option(names = { "-f", "--first-leaf-path" }, defaultValue = "-1", description = "First leaf path in the export range (inclusive). If not specified, defaults to the actual first leaf path in the supplied state. Must be within the range of actual leaf paths in the supplied state.")
    private long firstLeafPath;

    @Option(names = { "-l", "--last-leaf-path" }, defaultValue = "-1", description = "Last leaf path in the export range (inclusive). If not specified, defaults to the actual last leaf path in the supplied state. Must be within the range of actual leaf paths in the supplied state.")
    private long lastLeafPath;

    @Option(names = { "-o", "--out" }, required = true, description = "Directory where the exported JSON files are written. Must exist before invocation.")
    private String outputDirStr;

    @Override
    public void run() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
