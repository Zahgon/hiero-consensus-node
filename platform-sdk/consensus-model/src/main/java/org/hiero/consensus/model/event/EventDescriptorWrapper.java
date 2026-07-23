// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.model.event;

import com.hedera.hapi.platform.event.EventDescriptor;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Objects;
import org.hiero.base.crypto.Hash;
import org.hiero.consensus.model.node.NodeId;

/**
 * A wrapper class for {@link EventDescriptor} that includes the hash of the event descriptor.
 */
public record EventDescriptorWrapper(@NonNull EventDescriptor eventDescriptor, @NonNull Hash hash, @NonNull NodeId creator) {

    public static final long CLASS_ID = 0x825e17f25c6e2566L;

    public EventDescriptorWrapper(@NonNull final EventDescriptor eventDescriptor) {
        this(eventDescriptor, new Hash(eventDescriptor.hash()), NodeId.of(eventDescriptor.creatorNodeId()));
    }

    public long birthRound() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public String shortString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public StringBuilder shortString(@NonNull final StringBuilder sb) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
