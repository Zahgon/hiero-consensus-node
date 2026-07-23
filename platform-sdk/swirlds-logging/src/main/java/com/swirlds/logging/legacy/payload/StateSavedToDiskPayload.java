// SPDX-License-Identifier: Apache-2.0
package com.swirlds.logging.legacy.payload;

import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.nio.file.Path;
import java.util.Objects;

/**
 * This payload is logged when the platform save a saved state to disk.
 */
public class StateSavedToDiskPayload extends AbstractLogPayload {

    private long round;

    private boolean freezeState;

    /**
     * The reason for writing the state to disk
     */
    private String reason;

    /**
     * The directory where the state was written
     */
    private Path directory;

    public StateSavedToDiskPayload() {
    }

    /**
     * Constructor
     *
     * @param round       the round number of the state
     * @param freezeState true if the state is a freeze state, false otherwise
     * @param reason      the reason for writing the state to disk
     * @param directory   the directory where the state was written
     */
    public StateSavedToDiskPayload(final long round, final boolean freezeState, @NonNull final String reason, @NonNull final Path directory) {
        super("Finished writing state for round " + round + " to disk. Reason: " + reason + ", directory: " + directory);
        this.round = round;
        this.freezeState = freezeState;
        this.reason = Objects.requireNonNull(reason);
        this.directory = Objects.requireNonNull(directory);
    }

    public long getRound() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRound(final long round) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isFreezeState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFreezeState(boolean freezeState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public String getReason() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public Path getDirectory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
