// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.model.notification;

/**
 * Abstract base class provided for convenience of implementing {@link Notification} classes. Provides the basic sequence
 * support as required by the {@link Notification} interface.
 */
public abstract class AbstractNotification implements Notification {

    private long sequence;

    public AbstractNotification() {
    }

    @Override
    public long getSequence() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setSequence(final long id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
