// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.token;

import static java.util.Comparator.comparingLong;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.AccountID;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Represents a grouping of reward-eligible nodes categorized into active and inactive groups
 * based on their participation in a staking period.
 * <p>
 * Nodes that decline rewards must be excluded by the caller before invoking {@link #from}.
 * The resulting active and inactive groups are disjoint and contain only nodes that are
 * eligible for reward distribution.
 * <p>
 * Immutable collections are used to ensure that the grouping remains unchanged once created.
 */
public record NodeRewardGroups(@NonNull List<NodeRewardActivity> activeNodeActivities, @NonNull List<NodeRewardActivity> inactiveNodeActivities) {

    /**
     * Creates a new instance of {@code NodeRewardGroups} and ensures the activity sets are
     * unmodifiable.
     *
     * @param activeNodeActivities   the list of active node activities.
     * @param inactiveNodeActivities the list of inactive node activities.
     */
    public NodeRewardGroups {
        activeNodeActivities = Collections.unmodifiableList(activeNodeActivities);
        inactiveNodeActivities = Collections.unmodifiableList(inactiveNodeActivities);
    }

    public static NodeRewardGroups from(@NonNull final List<NodeRewardActivity> eligibleActivities) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Long> activeNodeIds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Long> inactiveNodeIds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<AccountID> activeNodeAccountIds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<AccountID> inactiveNodeAccountIds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
