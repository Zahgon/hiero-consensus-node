// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.model.event;

import com.hedera.hapi.platform.event.EventDescriptor;
import com.hedera.hapi.platform.event.GossipEvent;
import com.hedera.hapi.util.HapiUtils;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.time.Instant;
import java.util.List;
import java.util.Objects;
import org.hiero.base.crypto.AbstractHashable;
import org.hiero.consensus.model.node.NodeId;
import org.hiero.consensus.model.transaction.TransactionWrapper;

/**
 * Metadata for an event that can be derived from the event itself
 */
public class EventMetadata extends AbstractHashable {

    /**
     * ID of this event's creator (translate before sending)
     */
    private final NodeId creatorId;

    /**
     * the self parent event descriptor
     */
    private final EventDescriptorWrapper selfParent;

    /**
     * the other parents' event descriptors
     */
    private final List<EventDescriptorWrapper> otherParents;

    /**
     * a combined list of all parents, selfParent + otherParents
     */
    private final List<EventDescriptorWrapper> allParents;

    /**
     * creation time, as claimed by its creator
     */
    private final Instant timeCreated;

    /**
     * list of transactions
     */
    private final List<TransactionWrapper> transactions;

    /**
     * The event descriptor for this event. Is not itself hashed.
     */
    private EventDescriptorWrapper descriptor;

    /**
     * The birth round that was initialized to the event.
     */
    private final long birthRound;

    /**
     * Create a EventMetadata object
     *
     * @param creatorId    ID of this event's creator
     * @param allParents   all parent event descriptors
     * @param timeCreated  creation time, as claimed by its creator
     * @param transactions list of transactions included in this event instance
     * @param birthRound   birth round associated with event
     */
    public EventMetadata(@NonNull final NodeId creatorId, @NonNull final List<EventDescriptorWrapper> allParents, @NonNull final Instant timeCreated, @NonNull final List<Bytes> transactions, final long birthRound) {
        Objects.requireNonNull(transactions, "The transactions must not be null");
        this.creatorId = Objects.requireNonNull(creatorId, "The creatorId must not be null");
        this.allParents = Objects.requireNonNull(allParents, "The allParents must not be null");
        if (!allParents.isEmpty() && allParents.getFirst().creator().equals(creatorId)) {
            // this event has a self parent
            this.selfParent = allParents.getFirst();
            this.otherParents = allParents.subList(1, allParents.size());
        } else {
            // this event does not have a self parent
            this.selfParent = null;
            this.otherParents = allParents;
        }
        this.timeCreated = Objects.requireNonNull(timeCreated, "The timeCreated must not be null");
        this.transactions = Objects.requireNonNull(transactions, "transactions must not be null").stream().map(TransactionWrapper::new).toList();
        this.birthRound = birthRound;
    }

    /**
     * Create a EventMetadata object
     *
     * @param gossipEvent the gossip event to extract metadata from
     */
    public EventMetadata(@NonNull final GossipEvent gossipEvent) {
        this(NodeId.of(Objects.requireNonNull(gossipEvent.eventCore(), "The eventCore must not be null").creatorNodeId()), gossipEvent.parents().stream().map(EventDescriptorWrapper::new).toList(), HapiUtils.asInstant(Objects.requireNonNull(gossipEvent.eventCore().timeCreated(), "The timeCreated must not be null")), gossipEvent.transactions(), gossipEvent.eventCore().birthRound());
    }

    public long getBirthRound() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public NodeId getCreatorId() {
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

    @NonNull
    public Instant getTimeCreated() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public List<TransactionWrapper> getTransactions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public EventDescriptorWrapper getDescriptor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
