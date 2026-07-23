// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.gossip.impl.gossip.shadowgraph;

import static org.hiero.base.CompareTo.isGreaterThan;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Predicate;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.base.crypto.Hash;
import org.hiero.consensus.model.event.EventDescriptorWrapper;
import org.hiero.consensus.model.event.PlatformEvent;
import org.hiero.consensus.model.hashgraph.EventWindow;
import org.hiero.consensus.model.node.NodeId;

/**
 * Various static utility method used in syncing
 */
public final class SyncUtils {

    private static final Logger logger = LogManager.getLogger();

    /**
     * Private constructor to never instantiate this class
     */
    private SyncUtils() {
    }

    @NonNull
    public static List<PlatformEvent> filterLikelyDuplicates(@NonNull final NodeId selfId, @NonNull final Duration nonAncestorThreshold, @NonNull final Duration ancestorFilterThreshold, @NonNull final Duration selfFilterThreshold, @NonNull final Instant now, @NonNull final List<PlatformEvent> eventsTheyNeed) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Decide if we've known about an event for long enough to make it eligible to be sent.
     *
     * @param event                the event to check
     * @param nonAncestorThreshold the amount of time the event must be known about before it is eligible to be sent
     * @param now                  the current time
     * @return true if we've known about the event for long enough, false otherwise
     */
    private static boolean haveWeKnownAboutEventForALongTime(@NonNull final PlatformEvent event, @NonNull final Duration nonAncestorThreshold, @NonNull final Instant now) {
        final Instant eventReceivedTime = event.getTimeReceived();
        final Duration timeKnown = Duration.between(eventReceivedTime, now);
        return isGreaterThan(timeKnown, nonAncestorThreshold);
    }

    @NonNull
    public static Predicate<ShadowEvent> unknownNonAncient(@NonNull final Collection<ShadowEvent> knownShadows, @NonNull final EventWindow myEventWindow, @NonNull final EventWindow theirEventWindow) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int computeMultiTipCount(final Iterable<ShadowEvent> tips) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void sort(@NonNull final List<PlatformEvent> sendList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    static List<Boolean> getTheirTipsIHave(@NonNull final List<ShadowEvent> theirTipShadows) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    static List<ShadowEvent> getMyTipsTheyKnow(@NonNull final NodeId peerId, @NonNull final List<ShadowEvent> myTips, @NonNull final List<Boolean> myTipsTheyHave) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    private static List<ShadowEvent> getMyTipsTheyKnow(@NonNull final List<ShadowEvent> myTips, @NonNull final List<Boolean> myTipsTheyHave) {
        final List<ShadowEvent> knownTips = new ArrayList<>();
        // process their booleans
        for (int i = 0; i < myTipsTheyHave.size(); i++) {
            if (Boolean.TRUE.equals(myTipsTheyHave.get(i))) {
                knownTips.add(myTips.get(i));
            }
        }
        return knownTips;
    }
}
