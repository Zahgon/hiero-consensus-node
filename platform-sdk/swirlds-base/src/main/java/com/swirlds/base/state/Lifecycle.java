// SPDX-License-Identifier: Apache-2.0
package com.swirlds.base.state;

import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.Objects;

/**
 * An object with a well-defined start/stop lifecycle.
 */
public interface Lifecycle extends Startable, Stoppable {

    /**
     * Get the current phase of this object.
     *
     * @return the object's current lifecycle phase
     */
    @NonNull
    LifecyclePhase getLifecyclePhase();

    default void throwIfNotInPhase(@NonNull final LifecyclePhase phase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void throwIfNotInPhase(@NonNull final LifecyclePhase phase, @Nullable final String errorMessage) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
