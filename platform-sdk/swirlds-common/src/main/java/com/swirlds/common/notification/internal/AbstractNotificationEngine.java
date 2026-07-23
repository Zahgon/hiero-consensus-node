// SPDX-License-Identifier: Apache-2.0
package com.swirlds.common.notification.internal;

import com.swirlds.common.notification.DispatchMode;
import com.swirlds.common.notification.DispatchModel;
import com.swirlds.common.notification.DispatchOrder;
import com.swirlds.common.notification.Listener;
import com.swirlds.common.notification.NotificationEngine;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import org.hiero.consensus.model.notification.Notification;

public abstract class AbstractNotificationEngine implements NotificationEngine {

    private Map<Class<? extends Listener>, DispatchMode> listenerModeCache;

    private Map<Class<? extends Listener>, DispatchOrder> listenerOrderCache;

    private AtomicLong sequence;

    public AbstractNotificationEngine() {
        this.listenerModeCache = new HashMap<>();
        this.listenerOrderCache = new HashMap<>();
        this.sequence = new AtomicLong(0);
    }

    protected synchronized <L extends Listener> DispatchMode dispatchMode(final Class<L> listenerClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected synchronized <L extends Listener> DispatchOrder dispatchOrder(final Class<L> listenerClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected <N extends Notification> void assignSequence(final N notification) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
