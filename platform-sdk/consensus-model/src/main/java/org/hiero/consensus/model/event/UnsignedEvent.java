// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.model.event;

import com.hedera.hapi.platform.event.EventCore;
import com.hedera.hapi.platform.event.EventDescriptor;
import com.hedera.hapi.util.HapiUtils;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.swirlds.base.utility.ToStringBuilder;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.time.Instant;
import java.util.List;
import java.util.Objects;
import org.hiero.base.crypto.Hash;
import org.hiero.base.crypto.Hashable;
import org.hiero.consensus.model.node.NodeId;
import org.hiero.consensus.model.transaction.TransactionWrapper;

/**
 * An event that has not yet been signed
 */
public class UnsignedEvent implements Hashable {

    /**
     * The core event data.
     */
    private final EventCore eventCore;

    /**
     * The transactions of the event.
     */
    private final List<Bytes> transactions;

    /**
     * The metadata of the event.
     */
    private final EventMetadata metadata;

    /**
     * The parents of the event.
     */
    private final List<EventDescriptor> parents;

    /**
     * Create a UnsignedEvent object
     *
     * @param creatorId       ID of this event's creator
     * @param allParents      all parent event descriptors
     * @param birthRound      the round in which this event was created.
     * @param timeCreated     creation time, as claimed by its creator
     * @param transactions    list of transactions included in this event instance
     * @param coin            a random number, see {@link EventCore#coin()} for more details
     */
    public UnsignedEvent(@NonNull final NodeId creatorId, @NonNull final List<EventDescriptorWrapper> allParents, final long birthRound, @NonNull final Instant timeCreated, @NonNull final List<Bytes> transactions, final long coin) {
        this.transactions = Objects.requireNonNull(transactions, "transactions must not be null");
        this.metadata = new EventMetadata(creatorId, allParents, timeCreated, transactions, birthRound);
        this.parents = allParents.stream().map(EventDescriptorWrapper::eventDescriptor).toList();
        this.eventCore = new EventCore(creatorId.id(), birthRound, HapiUtils.asTimestamp(timeCreated), coin);
    }

    public EventMetadata getMetadata() {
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

    @NonNull
    public EventCore getEventCore() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public List<EventDescriptor> getParents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public List<Bytes> getTransactionsBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public Hash getHash() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setHash(final Hash hash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(final Object o) {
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
}
