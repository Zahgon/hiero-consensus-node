// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.gossip.impl.gossip.sync.protocol;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Collection;
import java.util.Set;
import org.hiero.consensus.model.status.PlatformStatus;

/**
 * A utility class for checking if a platform status permits syncing
 */
public class SyncStatusChecker {

    /**
     * The platform statuses that permit syncing. If the platform isn't in one of these statuses, no syncs will be
     * initiated or accepted
     */
    public static final Collection<PlatformStatus> STATUSES_THAT_PERMIT_SYNC = Set.of(PlatformStatus.ACTIVE, PlatformStatus.FREEZING, PlatformStatus.FREEZE_COMPLETE, PlatformStatus.OBSERVING, PlatformStatus.CHECKING, PlatformStatus.RECONNECT_COMPLETE);

    /**
     * Hidden constructor
     */
    private SyncStatusChecker() {
    }

    public static boolean doesStatusPermitSync(@NonNull final PlatformStatus status) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
