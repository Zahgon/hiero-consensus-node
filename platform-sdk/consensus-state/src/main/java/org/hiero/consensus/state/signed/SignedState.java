// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.state.signed;

import static com.swirlds.logging.legacy.LogMarker.EXCEPTION;
import static java.util.Objects.requireNonNull;
import static org.hiero.base.utility.Threshold.MAJORITY;
import static org.hiero.base.utility.Threshold.SUPER_MAJORITY;
import static org.hiero.consensus.platformstate.PlatformStateUtils.consensusTimestampOf;
import static org.hiero.consensus.platformstate.PlatformStateUtils.isGenesisStateOf;
import static org.hiero.consensus.platformstate.PlatformStateUtils.roundOf;
import static org.hiero.consensus.state.signed.SignedStateHistory.SignedStateAction.CREATION;
import static org.hiero.consensus.state.signed.SignedStateHistory.SignedStateAction.RELEASE;
import static org.hiero.consensus.state.signed.SignedStateHistory.SignedStateAction.RESERVE;
import com.hedera.hapi.node.state.roster.Roster;
import com.hedera.hapi.node.state.roster.RosterEntry;
import com.swirlds.base.time.Time;
import com.swirlds.config.api.Configuration;
import com.swirlds.state.merkle.VirtualMapState;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.security.cert.X509Certificate;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.base.constructable.RuntimeObjectRecord;
import org.hiero.base.constructable.RuntimeObjectRegistry;
import org.hiero.base.crypto.Signature;
import org.hiero.base.crypto.SignatureVerifier;
import org.hiero.base.utility.Threshold;
import org.hiero.consensus.model.node.NodeId;
import org.hiero.consensus.roster.RosterRetriever;
import org.hiero.consensus.roster.RosterUtils;
import org.hiero.consensus.state.config.StateConfig;
import org.hiero.consensus.state.signed.SignedStateHistory.SignedStateAction;
import org.hiero.consensus.state.snapshot.StateToDiskReason;

/**
 * <p>
 * This is a signed state, in a form that allows those outside the network to verify that it is a legitimate state at a
 * given time.
 * </p>
 *
 * <p>
 * It includes a copy of a SwirldsState at a given moment, and the address book, and the history of the address book,
 * and a set of signatures (with identities of the signers) attesting to it.
 * </p>
 *
 * <p>
 * It can be created at the moment all the famous witnesses become known for a given round. The signatures can be
 * created and collected for every round, or for every Nth round, or for each round whose last famous witness has a
 * consensus time stamp at least T seconds after the last signed state, or by some other criterion.
 * </p>
 *
 * <p>
 * The signed state is also saved to disk, and is given to a new member joining the network, or to an old member
 * rejoining after a long absence.
 * </p>
 */
public class SignedState {

    private static final Logger logger = LogManager.getLogger(SignedState.class);

    /**
     * the signatures collected so far (including from self)
     */
    private SigSet sigSet;

    /**
     * The total weight that has signed this state.
     */
    private long signingWeight;

    /**
     * Is this the last state saved before the freeze period
     */
    private final boolean freezeState;

    /**
     * True if this state has been deleted. Used to prevent the same state from being deleted more than once.
     */
    private boolean deleted = false;

    /**
     * The root of the merkle state.
     */
    private final VirtualMapState state;

    /**
     * The timestamp of when this object was created.
     */
    private final Instant creationTimestamp = Instant.now();

    /**
     * If not null, then this state should eventually be written to disk. The enum value indicates the reason that the
     * state should be written to disk
     */
    private StateToDiskReason stateToDiskReason;

    /**
     * Indicates whether this signed state has been saved to disk.
     * <p>
     * Note: this value only applies to signed states that are saved inside the normal workflow: states that are dumped
     * out of band do not affect this value.
     */
    private boolean hasBeenSavedToDisk;

    /**
     * Used to track the lifespan of this signed state.
     */
    private final RuntimeObjectRecord registryRecord;

    /**
     * Information about how this signed state was used.
     */
    private final SignedStateHistory history;

    /**
     * Keeps track of reservations on this object.
     */
    private final ReferenceCounter reservations = new ReferenceCounter(this::markEligibleForDeletion, this::onReferenceCountException);

    /**
     * The signature verifier used to verify signatures.
     */
    private final SignatureVerifier signatureVerifier;

    private final AtomicBoolean eligibleForDeletion = new AtomicBoolean(false);

    /**
     * If false, delete signed states on the thread that removes the last reference count. Otherwise, let the background
     * deletion handler delete the state.
     */
    private final boolean deleteOnBackgroundThread;

    /**
     * True if this round reached consensus during the replaying of the preconsensus event stream.
     */
    private final boolean pcesRound;

    /**
     * Instantiate a signed state.
     *
     * @param configuration            the configuration for this node
     * @param signatureVerifier        the signature verifier
     * @param state                    a fast copy of the state resulting from all transactions in consensus order from
     *                                 all events with received rounds up through the round this SignedState represents
     * @param reason                   a short description of why this SignedState is being created. Each location where
     *                                 a SignedState is created should attempt to use a unique reason, as this makes
     *                                 debugging reservation bugs easier.
     * @param freezeState              specifies whether this state is the last one saved before the freeze
     * @param deleteOnBackgroundThread if true, delete this state on the background thread, otherwise delete on the
     *                                 thread that removes the last reference count. Should only be set to true for
     *                                 states that have been sent to the state garbage collector.
     * @param pcesRound                true if this round reached consensus during the replaying of the preconsensus
     *                                 event stream
     */
    public SignedState(@NonNull final Configuration configuration, @NonNull final SignatureVerifier signatureVerifier, @NonNull final VirtualMapState state, @NonNull final String reason, final boolean freezeState, final boolean deleteOnBackgroundThread, final boolean pcesRound) {
        this.signatureVerifier = requireNonNull(signatureVerifier);
        this.state = requireNonNull(state);
        state.getRoot().reserve();
        final StateConfig stateConfig = configuration.getConfigData(StateConfig.class);
        if (stateConfig.stateHistoryEnabled()) {
            history = new SignedStateHistory(Time.getCurrent(), getRound(), stateConfig.debugStackTracesEnabled());
            history.recordAction(CREATION, getReservationCount(), reason, null);
        } else {
            history = null;
        }
        registryRecord = RuntimeObjectRegistry.createRecord(getClass(), history);
        sigSet = new SigSet();
        this.freezeState = freezeState;
        this.deleteOnBackgroundThread = deleteOnBackgroundThread;
        this.pcesRound = pcesRound;
    }

    public long getRound() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isGenesisState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public SigSet getSigSet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSigSet(@NonNull final SigSet sigSet) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Roster getRoster() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public VirtualMapState getState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isFreezeState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isPcesRound() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public ReservedSignedState reserve(@NonNull final String reason) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void incrementReservationCount(@NonNull final String reason, final long reservationId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean tryIncrementReservationCount(@NonNull final String reason, final long reservationId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void decrementReservationCount(@NonNull final String reason, final long reservationId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Mark this state as eligible for deletion. If configured to delete on the calling thread, then this method will
     * also delete the state.
     */
    private void markEligibleForDeletion() {
        eligibleForDeletion.set(true);
        if (!deleteOnBackgroundThread) {
            delete();
        }
    }

    boolean shouldDeleteOnBackgroundThread() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * This method is called when there is a reference count exception.
     */
    private void onReferenceCountException() {
        if (history != null) {
            logger.error(EXCEPTION.getMarker(), "SignedState reference count error detected, dumping history.\n{}", history);
        }
    }

    boolean isEligibleForDeletion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    synchronized void delete() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized int getReservationCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(final Object other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Instant getConsensusTimestamp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Instant getCreationTimestamp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isStateToSave() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void markAsStateToSave(@NonNull final StateToDiskReason reason) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public StateToDiskReason getStateToDiskReason() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasStateBeenSavedToDisk() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void stateSavedToDisk() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getSigningWeight() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isComplete() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isVerifiable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if this state is signed by a supplied threshold
     *
     * @param threshold the threshold to check
     * @return true if this state is signed by the threshold, false otherwise
     */
    private boolean signedBy(@NonNull final Threshold threshold) {
        return requireNonNull(threshold).isSatisfiedBy(signingWeight, RosterUtils.computeTotalWeight(getRoster()));
    }

    public void throwIfNotVerifiable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean addSignature(@NonNull final NodeId nodeId, @NonNull final Signature signature) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Check if a signature is valid. If a node has no weight or is missing a certificate, we consider the signature to
     * be invalid.
     *
     * @param rosterEntry the roster entry of the signer, or null if there was no signing address
     * @param signature   the signature to check
     * @return true if the signature is valid, else false
     */
    private boolean isSignatureValid(@Nullable final RosterEntry rosterEntry, @NonNull final Signature signature) {
        if (rosterEntry == null) {
            // Signing node is not in the roster.
            return false;
        }
        if (rosterEntry.weight() == 0) {
            // Signing node has no weight.
            return false;
        }
        final X509Certificate cert = RosterUtils.fetchGossipCaCertificate(rosterEntry);
        if (cert == null) {
            // If the address does not have a valid public key, the signature is invalid.
            // https://github.com/hashgraph/hedera-services/issues/16648
            return false;
        }
        return signatureVerifier.verifySignature(state.getHash().getBytes(), signature.getBytes(), cert.getPublicKey());
    }

    public void pruneInvalidSignatures() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void pruneInvalidSignatures(@NonNull final Roster trustedRoster) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public SignedStateHistory getHistory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
