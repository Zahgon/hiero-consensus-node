// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.event;

import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import org.hiero.consensus.model.node.NodeId;

/**
 * A no-op implementation of {@link IntakeEventCounter}.
 */
public class NoOpIntakeEventCounter implements IntakeEventCounter {

    @Override
    public boolean hasUnprocessedEvents(@NonNull NodeId peer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void eventEnteredIntakePipeline(@NonNull NodeId peer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void eventExitedIntakePipeline(@Nullable NodeId peer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void reset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
