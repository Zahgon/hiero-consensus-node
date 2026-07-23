// SPDX-License-Identifier: Apache-2.0
package org.hiero.base.constructable;

import java.time.Duration;
import java.time.Instant;
import java.util.function.Consumer;
import org.hiero.base.Releasable;

/**
 * Keeps track of a {@link RuntimeConstructable} object. When the object is released,
 * this record will also be released.
 */
public class RuntimeObjectRecord implements Releasable {

    /**
     * Has this object been released?
     */
    private boolean released = false;

    /**
     * An action to run when this record becomes released.
     */
    private final Consumer<RuntimeObjectRecord> cleanupAction;

    /**
     * The time when this object was created.
     */
    private final Instant creationTime;

    private final Object metadata;

    /**
     * Create a new record of an object being tracked.
     *
     * @param creationTime
     * 		the creation time of the object
     * @param cleanupAction
     * 		an operation that will be performed when {@link #release()} is called
     */
    public RuntimeObjectRecord(final Instant creationTime, final Consumer<RuntimeObjectRecord> cleanupAction) {
        this(creationTime, cleanupAction, null);
    }

    /**
     * Create a new record of an object being tracked.
     *
     * @param creationTime
     * 		the creation time of the object
     * @param cleanupAction
     * 		an operation that will be performed when {@link #release()} is called
     * @param metadata
     * 		optional arbitrary metadata for debugging purposes, can be null
     */
    public RuntimeObjectRecord(final Instant creationTime, final Consumer<RuntimeObjectRecord> cleanupAction, final Object metadata) {
        this.creationTime = creationTime;
        this.cleanupAction = cleanupAction;
        this.metadata = metadata;
    }

    @Override
    public synchronized boolean release() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public synchronized boolean isDestroyed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Instant getCreationTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Duration getAge(final Instant now) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public <T> T getMetadata() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
