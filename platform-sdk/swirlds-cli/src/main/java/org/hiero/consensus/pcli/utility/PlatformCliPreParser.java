// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.pcli.utility;

import java.lang.reflect.Method;
import java.nio.file.Path;
import java.util.List;
import picocli.CommandLine;

/**
 * This class does preliminary parsing for arguments that need to be handled prior to the main CLI argument parsing.
 */
@CommandLine.Command()
public class PlatformCliPreParser implements Runnable {

    private List<String> cliPackagePrefixes;

    private Path log4jPath;

    private String[] unparsedArgs;

    private boolean colorDisabled;

    private String bootstrapFunction;

    private static final ClassLoader classLoader = PlatformCliPreParser.class.getClassLoader();

    @CommandLine.Option(names = { "-C", "--cli" })
    private void setCliPackagePrefixes(final List<String> cliPackagePrefixes) {
        this.cliPackagePrefixes = cliPackagePrefixes;
    }

    /**
     * Set the log4j path.
     */
    @CommandLine.Option(names = { "-L", "--log4j" })
    private void setLog4jPath(final Path log4jPath) {
        this.log4jPath = log4jPath;
    }

    @CommandLine.Option(names = { "--no-color" })
    private void setColorDisabled(final boolean colorDisabled) {
        this.colorDisabled = colorDisabled;
    }

    @CommandLine.Option(names = { "-B", "--bootstrap" })
    private void setBoostrapFunction(final String boostrapFunction) {
        this.bootstrapFunction = boostrapFunction;
    }

    public List<String> getCliPackagePrefixes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Path getLog4jPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isColorDisabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String[] getUnparsedArgs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setUnparsedArgs(final String[] unparsedArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void exampleBootstrapFunction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void runBootstrapFunction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void run() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
