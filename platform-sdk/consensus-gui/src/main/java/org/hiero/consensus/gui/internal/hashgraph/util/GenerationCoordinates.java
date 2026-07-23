// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.gui.internal.hashgraph.util;

import com.hedera.hapi.platform.event.GossipEvent;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Map;

/**
 * Class holding X coordinates for branched events with a specific generation for a given node.
 * Note that it's normal the branch to contain events with different generations.
 */
public class GenerationCoordinates {

    // the X coordinates of all branched events with the same generation
    private Map<GossipEvent, Integer> xCoordinates;

    // the X coordinate of the most right branched event for a given generation
    private Integer rightMostX = 0;

    public Map<GossipEvent, Integer> getXCoordinates() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setXCoordinates(@NonNull final Map<GossipEvent, Integer> xCoordinates) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getRightMostX() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRightMostX(@NonNull final Integer rightMostX) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
