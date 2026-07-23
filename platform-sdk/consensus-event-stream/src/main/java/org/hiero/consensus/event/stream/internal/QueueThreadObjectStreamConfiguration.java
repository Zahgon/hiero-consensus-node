// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.event.stream.internal;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Objects;
import org.hiero.base.crypto.RunningHashable;
import org.hiero.consensus.concurrent.framework.config.QueueThreadConfiguration;
import org.hiero.consensus.concurrent.manager.ThreadManager;
import org.hiero.consensus.event.stream.LinkedObjectStream;
import org.hiero.consensus.model.node.NodeId;

/**
 * Configures and builds {@link QueueThreadObjectStream} instances.
 *
 * @param <T>
 * 		the type of the object in the stream
 */
public class QueueThreadObjectStreamConfiguration<T extends RunningHashable> {

    private final QueueThreadConfiguration<T> queueThreadConfiguration;

    private LinkedObjectStream<T> forwardTo;

    /**
     * @param threadManager
     * 		responsible for managing thread lifecycles
     */
    public QueueThreadObjectStreamConfiguration(final ThreadManager threadManager) {
        queueThreadConfiguration = new QueueThreadConfiguration<>(threadManager);
    }

    public QueueThreadObjectStream<T> build() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LinkedObjectStream<T> getForwardTo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QueueThreadObjectStreamConfiguration<T> setForwardTo(final LinkedObjectStream<T> forwardTo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getCapacity() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QueueThreadObjectStreamConfiguration<T> setCapacity(final int capacity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMaxBufferSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QueueThreadObjectStreamConfiguration<T> setMaxBufferSize(final int maxBufferSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ThreadGroup getThreadGroup() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QueueThreadObjectStreamConfiguration<T> setThreadGroup(final ThreadGroup threadGroup) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isDaemon() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QueueThreadObjectStreamConfiguration<T> setDaemon(final boolean daemon) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getPriority() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QueueThreadObjectStreamConfiguration<T> setPriority(final int priority) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClassLoader getContextClassLoader() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QueueThreadObjectStreamConfiguration<T> setContextClassLoader(final ClassLoader contextClassLoader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Thread.UncaughtExceptionHandler getExceptionHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QueueThreadObjectStreamConfiguration<T> setExceptionHandler(final Thread.UncaughtExceptionHandler exceptionHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public NodeId getNodeId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public QueueThreadObjectStreamConfiguration<T> setNodeId(@NonNull final NodeId nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getComponent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QueueThreadObjectStreamConfiguration<T> setComponent(final String component) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getThreadName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QueueThreadObjectStreamConfiguration<T> setThreadName(final String threadName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public NodeId getOtherNodeId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QueueThreadObjectStreamConfiguration<T> setOtherNodeId(@NonNull final NodeId otherNodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    QueueThreadConfiguration<T> getQueueThreadConfiguration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
