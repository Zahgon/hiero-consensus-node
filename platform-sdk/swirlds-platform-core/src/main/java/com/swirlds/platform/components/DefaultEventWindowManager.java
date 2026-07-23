// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.components;

import edu.umd.cs.findbugs.annotations.NonNull;
import org.hiero.consensus.model.hashgraph.ConsensusRound;
import org.hiero.consensus.model.hashgraph.EventWindow;

/**
 * The default implementation of the {@link EventWindowManager} interface.
 */
public class DefaultEventWindowManager implements EventWindowManager {

    @Override
    @NonNull
    public EventWindow extractEventWindow(@NonNull final ConsensusRound round) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public EventWindow updateEventWindow(@NonNull final EventWindow eventWindow) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
