// SPDX-License-Identifier: Apache-2.0
package com.swirlds.base.internal.observe;

import com.swirlds.base.internal.BaseTask;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Callable;

/**
 * A task definition that contains the id and type of the task.
 *
 * @param id   the id
 * @param type the type
 */
public record BaseTaskDefinition(@NonNull UUID id, @NonNull String type) {

    /**
     * Constructs a new task definition.
     *
     * @param id   the id
     * @param type the type
     */
    public BaseTaskDefinition {
        Objects.requireNonNull(id, "id must not be null");
        Objects.requireNonNull(type, "type must not be null");
    }

    @NonNull
    public static BaseTaskDefinition of(@NonNull final Runnable runnable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static <V> BaseTaskDefinition of(@NonNull final Callable<V> callable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
