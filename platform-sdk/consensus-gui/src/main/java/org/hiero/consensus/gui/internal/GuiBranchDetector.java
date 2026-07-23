// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.gui.internal;

import com.hedera.hapi.platform.event.GossipEvent;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.HashMap;
import java.util.Map;
import org.hiero.consensus.model.event.EventDescriptorWrapper;
import org.hiero.consensus.model.event.PlatformEvent;
import org.hiero.consensus.model.hashgraph.EventWindow;
import org.hiero.consensus.model.node.NodeId;

/**
 * This class is responsible for detecting branch events for visualization in the GUI. It mirrors the logic of
 * DefaultBranchDetector, but is decoupled from the consensus implementation and only tracks the information needed for
 * visualization.
 */
public class GuiBranchDetector {

    private final Map<GossipEvent, BranchedEventMetadata> branchedEventsMetadata = new HashMap<>();

    /**
     * Tracks the most recent event per creator, for branch detection.
     */
    private final Map<NodeId, EventDescriptorWrapper> mostRecentPerCreator = new HashMap<>();

    /**
     * Tracks the next branch index to assign per creator, for branch visualization.
     */
    private final Map<NodeId, Integer> nextBranchIndexPerCreator = new HashMap<>();

    /**
     * The current event window, used to avoid false positive branch detection on ancient parents.
     */
    private EventWindow currentEventWindow = EventWindow.getGenesisEventWindow();

    public void detectBranches(@NonNull final NodeId creator, @NonNull final PlatformEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEventWindow(@NonNull final EventWindow currentEventWindow) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Map<GossipEvent, BranchedEventMetadata> getBranchedEvents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
