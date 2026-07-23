// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.pcli;

import com.swirlds.base.time.Time;
import com.swirlds.common.context.PlatformContext;
import com.swirlds.config.api.Configuration;
import com.swirlds.config.api.ConfigurationBuilder;
import com.swirlds.platform.state.SavedStateUtils;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Scanner;
import org.hiero.base.file.FileSystemManager;
import org.hiero.consensus.config.PathsConfig;
import org.hiero.consensus.io.SimpleRecycleBin;
import org.hiero.consensus.metrics.noop.NoOpMetrics;
import picocli.CommandLine;

@CommandLine.Command(name = "transplant", mixinStandardHelpOptions = true, description = "Prepare a state for transplanting to another network")
@SubcommandOf(StateCommand.class)
public class PrepareForTransplantCommand extends AbstractCommand {

    /**
     * The return code for a successful operation.
     */
    private static final int RETURN_CODE_SUCCESS = 0;

    /**
     * The return code when the user does not confirm the prompt
     */
    private static final int RETURN_CODE_PROMPT_NO = 1;

    /**
     * The path to the state to prepare for transplant.
     */
    private Path statePath;

    @CommandLine.Option(names = { "-ac", "--auto-confirm" }, description = "Automatically confirm the operation without prompting")
    // used by picocli
    @SuppressWarnings("unused")
    private boolean autoConfirm;

    /**
     * Set the path to state to prepare for transplant.
     */
    @CommandLine.Parameters(description = "The path to the state to prepare for transplant")
    // used by picocli
    @SuppressWarnings("unused")
    private void setStatePath(final Path statePath) {
        this.statePath = pathMustExist(statePath.toAbsolutePath());
    }

    @Override
    public Integer call() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
