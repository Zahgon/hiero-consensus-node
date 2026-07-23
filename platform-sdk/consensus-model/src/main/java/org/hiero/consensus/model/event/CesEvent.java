// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.model.event;

import com.hedera.hapi.platform.event.EventConsensusData;
import com.hedera.hapi.platform.event.EventCore;
import com.hedera.hapi.platform.event.GossipEvent;
import com.hedera.hapi.util.HapiUtils;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.swirlds.base.utility.ToStringBuilder;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.IOException;
import java.time.Instant;
import java.util.Iterator;
import java.util.Objects;
import org.hiero.base.crypto.AbstractSerializableHashable;
import org.hiero.base.crypto.RunningHash;
import org.hiero.base.crypto.RunningHashable;
import org.hiero.base.io.streams.SerializableDataInputStream;
import org.hiero.base.io.streams.SerializableDataOutputStream;
import org.hiero.consensus.model.node.NodeId;
import org.hiero.consensus.model.stream.StreamAligned;
import org.hiero.consensus.model.stream.Timestamped;
import org.hiero.consensus.model.transaction.ConsensusTransaction;
import org.hiero.consensus.model.transaction.Transaction;

/**
 * A wrapper around a {@link PlatformEvent} that holds additional information required by the
 * {@code com.swirlds.platform.event.stream.ConsensusEventStream}.
 */
public class CesEvent extends AbstractSerializableHashable implements RunningHashable, StreamAligned, Timestamped, ConsensusEvent {

    /**
     * Value used to indicate that it is undefined
     */
    public static final long UNDEFINED = -1;

    public static final long CLASS_ID = 0xe250a9fbdcc4b1baL;

    private static final int CES_EVENT_VERSION_PBJ_EVENT = 2;

    private static final int CONSENSUS_DATA_CLASS_VERSION = 2;

    /**
     * the pre-consensus event
     */
    private PlatformEvent platformEvent;

    /**
     * the running hash of this event
     */
    private final RunningHash runningHash = new RunningHash();

    /**
     * the round in which this event received a consensus order and timestamp
     */
    private long roundReceived = UNDEFINED;

    /**
     * true if this event is the last in consensus order of all those with the same received round
     */
    private boolean lastInRoundReceived = false;

    /**
     * Creates an empty instance
     */
    public CesEvent() {
    }

    /**
     * Create a new instance with the provided data.
     *
     * @param platformEvent         the pre-consensus event
     * @param roundReceived       the round in which this event received a consensus order and timestamp
     * @param lastInRoundReceived true if this event is the last in consensus order of all those with the same received
     *                            round
     */
    public CesEvent(@NonNull final PlatformEvent platformEvent, final long roundReceived, final boolean lastInRoundReceived) {
        Objects.requireNonNull(platformEvent);
        this.platformEvent = platformEvent;
        this.roundReceived = roundReceived;
        this.lastInRoundReceived = lastInRoundReceived;
    }

    @Override
    public void serialize(@NonNull final SerializableDataOutputStream out) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void deserialize(@NonNull final SerializableDataInputStream in, final int version) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RunningHash getRunningHash() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PlatformEvent getPlatformEvent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public Iterator<ConsensusTransaction> consensusTransactionIterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public Iterator<EventDescriptorWrapper> allParentsIterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getConsensusOrder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Instant getConsensusTimestamp() {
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
    public NodeId getCreatorId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getBirthRound() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public EventCore getEventCore() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Bytes getSignature() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getRoundReceived() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isLastInRoundReceived() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getClassId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //
    // Timestamped
    //
    @Override
    public Instant getTimestamp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(final Object other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
