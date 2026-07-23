// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.util;

import static java.util.concurrent.TimeUnit.MILLISECONDS;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UncheckedIOException;
import java.util.function.Consumer;

/**
 * A virtual terminal for running bash commands.
 */
public final class VirtualTerminal {

    private boolean printStdout;

    private boolean printStderr;

    private boolean printCommand;

    private boolean printExitCode;

    private boolean throwOnError;

    private boolean progressIndicatorEnabled;

    private final ProgressIndicator progressIndicator = new ProgressIndicator(1);

    public VirtualTerminal() {
    }

    @NonNull
    public VirtualTerminal setPrintStdout(boolean printStdout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public VirtualTerminal setPrintStderr(boolean printStderr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public VirtualTerminal setPrintCommand(boolean printCommand) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public VirtualTerminal setPrintExitCode(boolean printExitCode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public VirtualTerminal setThrowOnError(boolean throwOnError) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public VirtualTerminal setProgressIndicatorEnabled(boolean progressIndicatorEnabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public ProgressIndicator getProgressIndicator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public CommandResult run(@NonNull final String... command) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int run(@NonNull final Consumer<String> stdoutHandler, @NonNull final Consumer<String> stderrHandler, @NonNull final String... command) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
