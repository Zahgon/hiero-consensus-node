// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.pcli.utility;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import picocli.CommandLine;

/**
 * A picocli class that contains parameter definitions.
 */
public class ParameterizedClass {

    @CommandLine.Spec
    // used by picocli
    @SuppressWarnings("unused")
    private CommandLine.Model.CommandSpec spec;

    public CommandLine.Model.CommandSpec getSpec() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    protected CommandLine.ParameterException buildParameterException(@NonNull final String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    protected Path pathMustExist(@NonNull final Path path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    protected Path dirMustExist(@NonNull final Path path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    protected Path pathMustNotExist(@NonNull final Path path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    protected File fileMustExist(@NonNull final Path path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
