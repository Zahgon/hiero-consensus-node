// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.model.event;

import static org.hiero.base.concurrent.interrupt.Uninterruptable.abortAndLogIfInterrupted;
import static org.hiero.consensus.model.hashgraph.ConsensusConstants.MIN_TRANS_TIMESTAMP_INCR_NANOS;
import com.hedera.hapi.platform.event.EventConsensusData;
import com.hedera.hapi.platform.event.EventCore;
import com.hedera.hapi.platform.event.GossipEvent;
import com.hedera.hapi.util.HapiUtils;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.time.Instant;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import org.hiero.base.crypto.Hash;
import org.hiero.base.crypto.Hashable;
import org.hiero.base.iterator.TypedIterator;
import org.hiero.consensus.model.hashgraph.ConsensusConstants;
import org.hiero.consensus.model.node.NodeId;
import org.hiero.consensus.model.transaction.ConsensusTransaction;
import org.hiero.consensus.model.transaction.Transaction;
import org.hiero.consensus.model.transaction.TransactionWrapper;

/**
 * A class used to hold information about an event throughout its lifecycle.
 */
public class PlatformEvent implements ConsensusEvent, Hashable {

    private static final EventConsensusData NO_CONSENSUS = new EventConsensusData(null, ConsensusConstants.NO_CONSENSUS_ORDER);

    /**
     * The gossip event
     */
    private final GossipEvent gossipEvent;

    /**
     * Metadata for an event that can be derived from a GossipEvent
     */
    private final EventMetadata metadata;

    /**
     * The origin of this event
     */
    private final EventOrigin origin;

    /**
     * The time this event was received via gossip
     */
    private Instant timeReceived;

    /**
     * The id of the node which sent us this event
     * <p>
     * The sender ID of an event should not be serialized when an event is serialized, and it should not affect the hash
     * of the event in any way.
     */
    private NodeId senderId;

    /**
     * The consensus data for this event
     */
    private EventConsensusData consensusData;

    /**
     * The consensus timestamp of this event (if it has reached consensus). This is the same timestamp that is stored in
     * {@link #consensusData}, but converted to an {@link Instant}.
     */
    private Instant consensusTimestamp = null;

    /**
     * This latch counts down when prehandle has been called on all application transactions contained in this event.
     */
    private final CountDownLatch prehandleCompleted = new CountDownLatch(1);

    /**
     * The non-deterministic generation. For more info, see {@link NonDeterministicGeneration}
     */
    private long nGen = NonDeterministicGeneration.GENERATION_UNDEFINED;

    /**
     * Represents an unassigned sequence number in a {@code PlatformEvent}. This constant is used as a placeholder to
     * indicate that a specific sequence number has not yet been assigned to an event.
     * <p>
     * The value of {@code UNASSIGNED_SEQUENCE_NUMBER} is defined as {@code -1}. This value is chosen because sequence
     * numbers are non-negative, making {@code -1} a clear and unambiguous indicator of the unassigned state.
     */
    public static final long UNASSIGNED_SEQUENCE_NUMBER = -1;

    /**
     * Represents the sequence number assigned to this event. The sequence number is unique and increments with each
     * event released from orphan buffer, providing a way to identify the order of events, which can be used for
     * topological ordering. If the sequence number is not assigned, it will hold the value of
     * {@code UNASSIGNED_SEQUENCE_NUMBER}.
     */
    private long sequenceNumber = UNASSIGNED_SEQUENCE_NUMBER;

    /**
     * Construct a new instance from an unsigned event and a signature.
     *
     * @param unsignedEvent the unsigned event
     * @param signature     the signature for the event
     */
    public PlatformEvent(@NonNull final UnsignedEvent unsignedEvent, @NonNull final Bytes signature, @NonNull final EventOrigin origin) {
        this(new GossipEvent(Objects.requireNonNull(unsignedEvent, "The unsignedEvent must not be null").getEventCore(), Objects.requireNonNull(signature, "The signature must not be null"), unsignedEvent.getTransactionsBytes(), unsignedEvent.getParents()), unsignedEvent.getMetadata(), // for a newly created event, the time received is the same as the time created
        unsignedEvent.getTimeCreated(), Objects.requireNonNull(origin, "The origin must not be null"));
    }

    /**
     * Construct a new instance from a gossip event.
     *
     * @param gossipEvent the gossip event
     * @throws NullPointerException if gossipEvent or any of its fields are null
     */
    public PlatformEvent(@NonNull final GossipEvent gossipEvent, @NonNull final EventOrigin origin) {
        this(Objects.requireNonNull(gossipEvent, "The gossipEvent must not be null"), new EventMetadata(gossipEvent), Instant.now(), Objects.requireNonNull(origin, "The origin must not be null"));
    }

    private PlatformEvent(@NonNull final GossipEvent gossipEvent, @NonNull final EventMetadata metadata, @NonNull final Instant timeReceived, @NonNull final EventOrigin origin) {
        this.gossipEvent = gossipEvent;
        this.metadata = metadata;
        this.origin = origin;
        this.timeReceived = timeReceived;
        this.senderId = null;
        this.consensusData = NO_CONSENSUS;
        Objects.requireNonNull(gossipEvent.eventCore(), "The eventCore must not be null");
    }

    @NonNull
    public PlatformEvent copyGossipedData() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public GossipEvent getGossipEvent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public EventOrigin getOrigin() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public Bytes getSignature() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public EventDescriptorWrapper getDescriptor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterator<Transaction> transactionIterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Instant getTimeCreated() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public EventCore getEventCore() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public NodeId getCreatorId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getNGen() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasNGen() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNGen(final long nGen) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getSequenceNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasSequenceNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSequenceNumber(final long sequenceNumber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getBirthRound() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getTransactionCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Instant getTimeReceived() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTimeReceived(@NonNull final Instant timeReceived) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public NodeId getSenderId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSenderId(@NonNull final NodeId senderId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public EventConsensusData getConsensusData() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public Instant getConsensusTimestamp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public Iterator<ConsensusTransaction> consensusTransactionIterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getConsensusOrder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setConsensusData(@NonNull final EventConsensusData consensusData) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setConsensusTimestampsOnTransactions(final long transactionOffsetNanos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<TransactionWrapper> getTransactions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Instant getTransactionTime(final int transactionIndex, final long transactionOffsetNanos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void signalPrehandleCompletion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void awaitPrehandleCompletion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public EventDescriptorWrapper getSelfParent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public List<EventDescriptorWrapper> getOtherParents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasOtherParents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public List<EventDescriptorWrapper> getAllParents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(final Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean equalsGossipedData(@NonNull final PlatformEvent that) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    @Override
    public Hash getHash() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public Iterator<EventDescriptorWrapper> allParentsIterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setHash(final Hash hash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
