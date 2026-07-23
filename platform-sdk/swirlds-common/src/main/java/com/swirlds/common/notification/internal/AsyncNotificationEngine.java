// SPDX-License-Identifier: Apache-2.0
package com.swirlds.common.notification.internal;

import com.swirlds.common.notification.DispatchMode;
import com.swirlds.common.notification.DispatchOrder;
import com.swirlds.common.notification.Listener;
import com.swirlds.common.notification.NoListenersAvailableException;
import com.swirlds.common.notification.NotificationResult;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Future;
import java.util.function.Consumer;
import org.hiero.base.concurrent.futures.StandardFuture;
import org.hiero.consensus.concurrent.manager.ThreadManager;
import org.hiero.consensus.model.notification.Notification;

public class AsyncNotificationEngine extends AbstractNotificationEngine {

    /**
     * the internal listener registry that associates a given type of {@link Listener} with a {@link Dispatcher}
     */
    private final Map<Class<? extends Listener<?>>, Dispatcher<? extends Listener<?>>> listenerRegistry;

    /**
     * Responsible for creating and managing threads used by this object.
     */
    private final ThreadManager threadManager;

    /**
     * Default Constructor.
     * @param threadManager
     * 		responsible for managing thread lifecycles
     */
    public AsyncNotificationEngine(final ThreadManager threadManager) {
        this.threadManager = threadManager;
        this.listenerRegistry = new ConcurrentHashMap<>();
        Runtime.getRuntime().addShutdownHook(new Thread(this::shutdown));
    }

    @Override
    public void initialize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void shutdown() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <L extends Listener<N>, N extends Notification> Future<NotificationResult<N>> dispatch(final Class<L> listenerClass, final N notification, final StandardFuture.CompletionCallback<NotificationResult<N>> notificationsCompletedCallback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <L extends Listener<?>> boolean register(final Class<L> listenerClass, final L callback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <L extends Listener<?>> boolean unregister(final Class<L> listenerClass, final L callback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void unregisterAll() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private <L extends Listener<N>, N extends Notification> void checkArguments(final Class<L> listenerClass, final N notification) {
        if (listenerClass == null) {
            throw new IllegalArgumentException("listenerClass");
        }
        if (notification == null) {
            throw new IllegalArgumentException("notification");
        }
    }

    private static <L extends Listener<?>> void checkArguments(final Class<L> listenerClass, final L callback) {
        if (listenerClass == null) {
            throw new IllegalArgumentException("listenerClass");
        }
        if (callback == null) {
            throw new IllegalArgumentException("callback");
        }
    }

    private <L extends Listener<?>> Dispatcher<L> ensureDispatcherExists(final Class<L> listenerClass) {
        @SuppressWarnings("unchecked")
        Dispatcher<L> dispatcher = (Dispatcher<L>) listenerRegistry.putIfAbsent(listenerClass, new Dispatcher<>(threadManager, listenerClass));
        if (dispatcher == null) {
            dispatcher = new Dispatcher<>(threadManager, listenerClass);
            listenerRegistry.put(listenerClass, dispatcher);
        }
        return dispatcher;
    }

    private <L extends Listener<N>, N extends Notification> void invokeWithDispatcher(final DispatchOrder order, final Class<L> listenerClass, final Consumer<Dispatcher<L>> method) throws NoListenersAvailableException {
        @SuppressWarnings("unchecked")
        final Dispatcher<L> dispatcher = (Dispatcher<L>) listenerRegistry.get(listenerClass);
        if (dispatcher == null) {
            throw new NoListenersAvailableException();
        }
        if (order == DispatchOrder.ORDERED) {
            synchronized (dispatcher.getMutex()) {
                method.accept(dispatcher);
            }
        } else {
            method.accept(dispatcher);
        }
    }
}
