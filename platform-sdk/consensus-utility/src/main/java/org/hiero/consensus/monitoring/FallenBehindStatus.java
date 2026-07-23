// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.monitoring;

import edu.umd.cs.findbugs.annotations.NonNull;
import org.hiero.consensus.model.hashgraph.EventWindow;

public enum FallenBehindStatus {

    NONE_FALLEN_BEHIND, SELF_FALLEN_BEHIND, OTHER_FALLEN_BEHIND;

    @NonNull
    public static FallenBehindStatus getStatus(@NonNull final EventWindow self, @NonNull final EventWindow other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
