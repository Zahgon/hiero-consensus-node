// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.hashgraph.impl.linking;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.time.Instant;
import org.hiero.consensus.hashgraph.impl.EventImpl;
import org.hiero.consensus.model.event.EventDescriptorWrapper;
import org.hiero.consensus.model.event.PlatformEvent;

/**
 * A no-operation implementation of {@link LinkerLogsAndMetrics} that does nothing.
 */
public class NoOpLinkerLogsAndMetrics implements LinkerLogsAndMetrics {

    /**
     * The singleton instance
     */
    private static final LinkerLogsAndMetrics SINGLETON = new NoOpLinkerLogsAndMetrics();

    public static LinkerLogsAndMetrics getInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private NoOpLinkerLogsAndMetrics() {
        // private constructor to prevent instantiation
    }

    @Override
    public void childHasMissingParent(@NonNull final PlatformEvent child, @NonNull final EventDescriptorWrapper parentDescriptor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void parentHasIncorrectBirthRound(@NonNull final PlatformEvent child, @NonNull final EventDescriptorWrapper parentDescriptor, @NonNull final EventImpl candidateParent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void childTimeIsNotAfterSelfParentTime(@NonNull final PlatformEvent child, @NonNull final EventImpl candidateParent, @NonNull final Instant parentTimeCreated, @NonNull final Instant childTimeCreated) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void eventLinked() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void eventUnlinked() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
