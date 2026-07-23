// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.state.signed;

import static org.hiero.consensus.state.signed.SignedStateHistory.SignedStateAction.RESERVE;
import com.swirlds.base.formatting.TextTable;
import com.swirlds.base.time.Time;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.time.Instant;
import java.util.HashSet;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.hiero.base.StackTrace;

/**
 * Tracks the usage of a signed state over time, storing stack traces that can be used at a later time for debugging.
 */
public class SignedStateHistory {

    /**
     * An operation performed on a signed state.
     */
    public enum SignedStateAction {

        /**
         * When the signed state constructor is called.
         */
        CREATION,
        /**
         * When {@link SignedState#incrementReservationCount(String, long)} is called.
         */
        RESERVE,
        /**
         * When {@link SignedState#decrementReservationCount(String, long)} is called.
         */
        RELEASE,
        /**
         * When a signed state is destroyed.
         */
        DESTROY
    }

    /**
     * A record of an action taking with a signed state.
     *
     * @param action       the action
     * @param reason       the reason for the action, may be null for actions that do not require a reason
     * @param uniqueId     a unique id for the action, may be null for actions that do not require a unique id
     * @param stackTrace   where the action was performed, may be null if stack traces are not enabled
     * @param timestamp    the timestamp of the action
     * @param reservations the reservation count prior to the action
     */
    public record SignedStateActionReport(@NonNull SignedStateAction action, @Nullable String reason, @Nullable Long uniqueId, @Nullable StackTrace stackTrace, @NonNull Instant timestamp, int reservations) {

        public void generateReport(@NonNull final StringBuilder sb, @NonNull final Set<Long> releasedReservations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private final Queue<SignedStateActionReport> actions = new ConcurrentLinkedQueue<>();

    private final Time time;

    private final long round;

    private final boolean stackTracesEnabled;

    /**
     * Create a new object to track the history of a signed state.
     *
     * @param time               used to access wall clock time
     * @param round              the round number of the signed state
     * @param stackTracesEnabled whether stack traces should be recorded
     */
    public SignedStateHistory(@NonNull final Time time, final long round, final boolean stackTracesEnabled) {
        this.time = time;
        this.round = round;
        this.stackTracesEnabled = stackTracesEnabled;
    }

    public void recordAction(@NonNull final SignedStateAction action, int reservations, @Nullable final String reason, @Nullable final Long uniqueId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
