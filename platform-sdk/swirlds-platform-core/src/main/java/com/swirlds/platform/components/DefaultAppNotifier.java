// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.components;

import com.swirlds.common.notification.NotificationEngine;
import com.swirlds.platform.listeners.PlatformStatusChangeListener;
import com.swirlds.platform.listeners.PlatformStatusChangeNotification;
import com.swirlds.platform.listeners.ReconnectCompleteListener;
import com.swirlds.platform.listeners.ReconnectCompleteNotification;
import com.swirlds.platform.listeners.StateWriteToDiskCompleteListener;
import com.swirlds.platform.listeners.StateWriteToDiskCompleteNotification;
import com.swirlds.platform.system.state.notifications.AsyncFatalIssListener;
import com.swirlds.platform.system.state.notifications.IssListener;
import com.swirlds.platform.system.state.notifications.StateHashedListener;
import com.swirlds.platform.system.state.notifications.StateHashedNotification;
import edu.umd.cs.findbugs.annotations.NonNull;
import org.hiero.consensus.model.notification.IssNotification;
import org.hiero.consensus.model.notification.IssNotification.IssType;
import org.hiero.consensus.model.status.PlatformStatus;

/**
 * The default implementation of the AppNotifier interface.
 */
public record DefaultAppNotifier(@NonNull NotificationEngine notificationEngine) implements AppNotifier {

    @Override
    public void sendStateWrittenToDiskNotification(@NonNull final StateWriteToDiskCompleteNotification notification) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void sendStateHashedNotification(@NonNull final StateHashedNotification notification) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void sendReconnectCompleteNotification(@NonNull final ReconnectCompleteNotification notification) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void sendPlatformStatusChangeNotification(@NonNull final PlatformStatus newStatus) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void sendIssNotification(@NonNull final IssNotification notification) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
