// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.model.event;

import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.List;
import java.util.Objects;
import org.hiero.base.crypto.Hash;

public class LinkedEvent<T extends LinkedEvent<T>> {

    /**
     * the event we are wrapping with links
     */
    private final PlatformEvent platformEvent;

    /**
     * the self parent of this
     */
    private T selfParent;

    /**
     * the other-parents of this
     */
    private List<T> otherParents;

    /**
     * the parents of this
     */
    private List<T> allParents;

    /**
     * Create a new linked event
     *
     * @param platformEvent
     * 		the platform event to wrap
     * @param allParents
     * 		all parents of this event, including self parent if it exists
     */
    public LinkedEvent(@NonNull final PlatformEvent platformEvent, @NonNull final List<T> allParents) {
        this.platformEvent = Objects.requireNonNull(platformEvent);
        this.allParents = Objects.requireNonNull(allParents, "allParents");
        if (!allParents.isEmpty() && allParents.getFirst().getPlatformEvent().getCreatorId().equals(platformEvent.getCreatorId())) {
            // this event DOES have a self parent that is linked
            this.selfParent = allParents.getFirst();
            this.otherParents = allParents.subList(1, allParents.size());
        } else {
            // this event DOESN'T have a self parent that is linked
            this.selfParent = null;
            this.otherParents = allParents;
        }
    }

    public PlatformEvent getPlatformEvent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public T getSelfParent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public List<T> getOtherParents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public List<T> getAllParents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Hash getBaseHash() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void clear() {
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
