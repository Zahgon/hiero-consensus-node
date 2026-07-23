// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.event.creator.impl.rules;

import static org.hiero.consensus.event.creator.impl.EventCreationStatus.ROUND_LAG;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.function.Supplier;
import org.hiero.consensus.event.creator.impl.EventCreationStatus;

/**
 * Do not create events if we are behind median of latest rounds of peers by at least configured amount of rounds
 */
public class SyncLagRule implements EventCreationRule {

    private final int maxAllowedSyncLag;

    private final Supplier<Double> getSyncRoundLag;

    public SyncLagRule(final int maxAllowedSyncLag, final Supplier<Double> getSyncRoundLag) {
        this.maxAllowedSyncLag = maxAllowedSyncLag;
        this.getSyncRoundLag = getSyncRoundLag;
    }

    @Override
    public boolean isEventCreationPermitted() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void eventWasCreated() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public EventCreationStatus getEventCreationStatus() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
