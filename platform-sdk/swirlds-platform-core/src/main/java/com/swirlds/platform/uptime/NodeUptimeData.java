// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.uptime;

import static com.swirlds.platform.uptime.UptimeData.NO_ROUND;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.time.Instant;

/**
 * Uptime data about a particular node.
 */
class NodeUptimeData {

    private long lastEventRound = NO_ROUND;

    private Instant lastEventTime;

    private long lastJudgeRound = NO_ROUND;

    private Instant lastJudgeTime;

    public long getLastEventRound() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public NodeUptimeData setLastEventRound(final long lastEventRound) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public Instant getLastEventTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public NodeUptimeData setLastEventTime(@Nullable final Instant lastEventTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getLastJudgeRound() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public NodeUptimeData setLastJudgeRound(final long lastJudgeRound) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public Instant getLastJudgeTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public NodeUptimeData setLastJudgeTime(@Nullable final Instant lastJudgeTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
