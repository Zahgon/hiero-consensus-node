// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.state.iss.internal;

import static com.swirlds.logging.legacy.LogMarker.EXCEPTION;
import static org.hiero.base.utility.Threshold.SUPER_MAJORITY;
import com.swirlds.platform.metrics.IssMetrics;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Objects;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.base.crypto.Hash;
import org.hiero.consensus.model.node.NodeId;

/**
 * <p>
 * Collects data, and validates this node's hash for a particular round once sufficient data has been collected.
 * This class is responsible for collecting the following:
 * </p>
 *
 * <ul>
 * <li>the hash computed by this node for the round</li>
 * <li>the hashes computed by other nodes for this round</li>
 * </ul>
 *
 * <p>
 * All of this data is reported asynchronously to this class by different threads, and so this class must be capable
 * of buffering that data until enough becomes available to reach a conclusion on the validity of the hash.
 * </p>
 */
public class RoundHashValidator {

    private static final Logger logger = LogManager.getLogger(RoundHashValidator.class);

    /**
     * The round number. Known at construction time.
     */
    private final long round;

    /**
     * An object capable of determining the consensus hash.
     */
    private final ConsensusHashFinder hashFinder;

    /**
     * The hash computed by this node. This data is collected after construction.
     */
    private Hash selfStateHash;

    /**
     * The validation status. Is {@link HashValidityStatus#UNDECIDED} until sufficient data is collected. Once decided
     * this value is never changed.
     */
    private HashValidityStatus status = HashValidityStatus.UNDECIDED;

    /**
     * Create an object that validates this node's hash for a round.
     *
     * @param round       the round number
     * @param roundWeight the total weight for this round
     * @param issMetrics  iss related metrics
     */
    public RoundHashValidator(final long round, final long roundWeight, @NonNull final IssMetrics issMetrics) {
        this.round = round;
        hashFinder = new ConsensusHashFinder(round, roundWeight, Objects.requireNonNull(issMetrics));
    }

    public long getRound() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Hash getSelfStateHash() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Hash getConsensusHash() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ConsensusHashFinder getHashFinder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean reportSelfHash(@NonNull final Hash selfStateHash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean reportHashFromNetwork(@NonNull final NodeId nodeId, final long nodeWeight, @NonNull final Hash stateHash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Given all data collected, make a decision about the hash for this round, if possible.
     *
     * @return if we are currently undecided and this method call causes us to become decided then return true
     */
    private boolean decide() {
        if (status != HashValidityStatus.UNDECIDED) {
            // Already decided, once decided we don't decide again
            return false;
        }
        if (hashFinder.getStatus() == ConsensusHashStatus.CATASTROPHIC_ISS) {
            // We don't need to wait for this node's hash if we detect a catastrophic ISS.
            status = HashValidityStatus.CATASTROPHIC_ISS;
            return true;
        }
        if (hashFinder.getStatus() == ConsensusHashStatus.DECIDED && selfStateHash != null) {
            if (hashFinder.getConsensusHash().equals(selfStateHash)) {
                status = HashValidityStatus.VALID;
            } else {
                status = HashValidityStatus.SELF_ISS;
            }
            return true;
        }
        // wait for more information
        return false;
    }

    public boolean outOfTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HashValidityStatus getStatus() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasDisagreement() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
