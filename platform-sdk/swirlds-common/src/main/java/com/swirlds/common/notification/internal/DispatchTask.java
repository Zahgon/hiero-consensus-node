// SPDX-License-Identifier: Apache-2.0
package com.swirlds.common.notification.internal;

import com.swirlds.common.notification.Listener;
import com.swirlds.common.notification.NotificationResult;
import java.util.function.Consumer;
import org.hiero.consensus.model.notification.Notification;

public class DispatchTask<L extends Listener<N>, N extends Notification> implements Comparable<DispatchTask<L, N>> {

    private N notification;

    private Consumer<NotificationResult<N>> callback;

    public DispatchTask(final N notification, final Consumer<NotificationResult<N>> callback) {
        if (notification == null) {
            throw new IllegalArgumentException("notification");
        }
        this.notification = notification;
        this.callback = callback;
    }

    public N getNotification() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Consumer<NotificationResult<N>> getCallback() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int compareTo(final DispatchTask<L, N> that) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
