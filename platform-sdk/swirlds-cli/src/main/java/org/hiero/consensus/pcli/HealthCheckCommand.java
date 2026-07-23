// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.pcli;

import com.swirlds.base.units.UnitConstants;
import com.swirlds.platform.health.clock.OSClockSourceSpeedCheck;
import com.swirlds.platform.health.entropy.OSEntropyCheck;
import com.swirlds.platform.health.filesystem.OSFileSystemCheck;
import com.swirlds.platform.health.filesystem.OSFileSystemCheck.Report;
import com.swirlds.platform.health.filesystem.OSFileSystemCheck.TestResultCode;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.nio.file.Path;
import picocli.CommandLine;

@CommandLine.Command(name = "health-check", mixinStandardHelpOptions = true, description = "Executes basic OS health checks and reports results")
@SubcommandOf(Pcli.class)
public class HealthCheckCommand extends AbstractCommand {

    private String file;

    private int clockLimit;

    private double randomLimit;

    private double fileLimit;

    @CommandLine.Option(names = { "-f", "--file" }, description = "Path to existing non-empty file on which read performance will be checked")
    private void setFile(@NonNull final String file) {
        this.file = file;
    }

    @CommandLine.Option(names = { "--clock-limit" }, description = "Minimum amount of calls per second for clock check to pass")
    private void setClockLimit(final int clockLimit) {
        this.clockLimit = clockLimit;
    }

    @CommandLine.Option(names = { "--random-limit" }, description = "Maximum time (in ms) for random entropy generator to count as a pass")
    private void setRandomLimit(final double randomLimit) {
        this.randomLimit = randomLimit;
    }

    @CommandLine.Option(names = { "--file-limit" }, description = "Maximum time (in ms) for file read check to count as a pass")
    private void setFileLimit(final double fileLimit) {
        this.fileLimit = fileLimit;
    }

    @Override
    public Integer call() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long printOSClockSourceSpeedReport() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double printOSEntropyReport() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double printOSFileSystemReport(final Path fileToRead) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
