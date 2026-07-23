// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.concurrent.framework.config;

import static com.swirlds.logging.legacy.LogMarker.EXCEPTION;
import static java.util.Objects.requireNonNull;
import static org.hiero.consensus.concurrent.framework.config.ThreadConfiguration.captureThreadConfiguration;
import com.swirlds.base.state.Mutable;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.ThreadContext;
import org.hiero.base.Copyable;
import org.hiero.base.concurrent.interrupt.InterruptableRunnable;
import org.hiero.consensus.concurrent.framework.ThreadSeed;
import org.hiero.consensus.concurrent.manager.ThreadManager;
import org.hiero.consensus.model.node.NodeId;

/**
 * Boilerplate getters, setters, and configuration for basic thread configuration.
 *
 * @param <C>
 * 		the type of the class extending this class
 */
public abstract class AbstractThreadConfiguration<C extends AbstractThreadConfiguration<C>> implements Copyable, Mutable {

    private static final Logger logger = LogManager.getLogger(AbstractThreadConfiguration.class);

    /**
     * Responsible for creating and managing threads used by this object.
     */
    private final ThreadManager threadManager;

    /**
     * The ID of the node that is running the thread.
     */
    private NodeId nodeId;

    /**
     * The name of the component with which this thread is associated.
     */
    private String component;

    /**
     * A name for this thread.
     */
    private String threadName;

    /**
     * The thread's fully formatted name. This will be used for the thread name if not null. Otherwise,
     * the thread's name will be derived based on its configuration.
     */
    private String fullyFormattedThreadName;

    /**
     * The ID of the other node if this thread is responsible for a task associated with a
     * particular node.
     */
    private NodeId otherNodeId;

    /**
     * The thread group that will contain new threads.
     */
    private ThreadGroup threadGroup = defaultThreadGroup();

    /**
     * If true then use thread numbers when generating the thread name.
     */
    private boolean useThreadNumbers;

    /**
     * If thread numbers are enabled, this contains the next thread number that should be used.
     */
    private final AtomicInteger nextThreadNumber;

    /**
     * If new threads are daemons or not.
     */
    private boolean daemon = true;

    /**
     * The priority for new threads.
     */
    private int priority = Thread.NORM_PRIORITY;

    /**
     * The classloader for new threads.
     */
    private ClassLoader contextClassLoader;

    /**
     * The exception handler for new threads.
     */
    private Thread.UncaughtExceptionHandler exceptionHandler;

    /**
     * The runnable that will be executed on the thread.
     */
    private Runnable runnable;

    /**
     * Once the first thread is created, this configuration becomes immutable.
     */
    private boolean immutable;

    /**
     * Build a new thread configuration with default values.
     */
    protected AbstractThreadConfiguration(final ThreadManager threadManager) {
        this.threadManager = threadManager;
        nextThreadNumber = new AtomicInteger();
    }

    /**
     * Copy constructor.
     *
     * @param that
     * 		the configuration to copy
     */
    @SuppressWarnings("CopyConstructorMissesField")
    protected AbstractThreadConfiguration(final AbstractThreadConfiguration<C> that) {
        this.threadManager = that.threadManager;
        this.nodeId = that.nodeId;
        this.component = that.component;
        this.threadName = that.threadName;
        this.fullyFormattedThreadName = that.fullyFormattedThreadName;
        this.otherNodeId = that.otherNodeId;
        this.threadGroup = that.threadGroup;
        this.daemon = that.daemon;
        this.priority = that.priority;
        this.contextClassLoader = that.contextClassLoader;
        this.exceptionHandler = that.exceptionHandler;
        this.runnable = that.runnable;
        this.nextThreadNumber = that.nextThreadNumber;
        this.useThreadNumbers = that.useThreadNumbers;
    }

    protected ThreadManager getThreadManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get a copy of this configuration. New copy is always mutable,
     * and the mutability status of the original is unchanged.
     *
     * @return a copy of this configuration
     */
    @SuppressWarnings("unchecked")
    @Override
    public abstract AbstractThreadConfiguration<C> copy();

    protected void becomeImmutable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void copyThreadConfiguration(final Thread thread) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Thread buildThread(final boolean start) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ThreadSeed buildThreadSeed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the default thread group that will be used if there is no user provided thread group
     */
    private static ThreadGroup defaultThreadGroup() {
        final SecurityManager securityManager = System.getSecurityManager();
        if (System.getSecurityManager() == null) {
            return Thread.currentThread().getThreadGroup();
        } else {
            return securityManager.getThreadGroup();
        }
    }

    /**
     * <p>
     * Construct a thread name. Format is as follows:
     * </p>
     *
     * <pre>
     *  &lt;COMPONENT: NAME NODE_ID to OTHER_ID #THREAD_NUM&gt;
     *   |________| |__| |________| |______| |_________|
     *       |       |         |        |            |
     *       |   "unnamed"     |        |            |
     *       |    if unset     |  omitted if unset   |
     *       |                 |                     |
     * omitted if unset        |           omitted if unset
     *                         |
     * omitted if both self and other node ID is unset,
     * "? to" if only this node's ID is unset
     * </pre>
     *
     * <p>
     * If the fully formatted thread name has been set, then use that thread name instead of the standard format.
     * </p>
     */
    private String buildThreadName() {
        if (fullyFormattedThreadName != null) {
            return fullyFormattedThreadName;
        }
        // The parts are joined together with a space in-between each.
        final List<String> parts = new LinkedList<>();
        final boolean hasComponent = component != null && !component.isBlank();
        final boolean hasName = threadName != null && !threadName.isBlank();
        final boolean hasNode = nodeId != null;
        final boolean hasOtherNode = otherNodeId != null;
        if (hasComponent) {
            parts.add(component + ":");
        }
        if (hasName) {
            parts.add(threadName);
        } else {
            parts.add("unnamed");
        }
        if (hasNode) {
            parts.add(nodeId.toString());
        }
        if (hasOtherNode) {
            if (hasNode) {
                parts.add("to");
            } else {
                parts.add("? to");
            }
            parts.add(otherNodeId.toString());
        }
        if (useThreadNumbers) {
            parts.add("#" + nextThreadNumber.getAndIncrement());
        }
        final StringBuilder sb = new StringBuilder();
        sb.append("<");
        for (int index = 0; index < parts.size(); index++) {
            sb.append(parts.get(index));
            if (index + 1 < parts.size()) {
                sb.append(" ");
            }
        }
        sb.append(">");
        return sb.toString();
    }

    /**
     * Builds a default uncaught exception handler.
     */
    private static Thread.UncaughtExceptionHandler buildDefaultExceptionHandler() {
        return (Thread t, Throwable e) -> logger.error(EXCEPTION.getMarker(), "exception on thread {}", t.getName(), e);
    }

    protected void configureThread(final Thread thread) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ThreadGroup getThreadGroup() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public C setThreadGroup(final ThreadGroup threadGroup) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isDaemon() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public C setDaemon(final boolean daemon) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getPriority() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public C setPriority(final int priority) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClassLoader getContextClassLoader() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public C setContextClassLoader(final ClassLoader contextClassLoader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Thread.UncaughtExceptionHandler getExceptionHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public C setExceptionHandler(final Thread.UncaughtExceptionHandler exceptionHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public NodeId getNodeId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public C setNodeId(@NonNull final NodeId nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getComponent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public C setComponent(final String component) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getThreadName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public C setThreadName(final String threadName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getFullyFormattedThreadName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public C setFullyFormattedThreadName(final String fullyFormattedThreadName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public NodeId getOtherNodeId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public C setOtherNodeId(@NonNull final NodeId otherNodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Runnable getRunnable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    protected C setRunnable(final Runnable runnable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public C setInterruptableRunnable(final InterruptableRunnable runnable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isImmutable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void enableThreadNumbering() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ContextSnapshot captureContextSnapshot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Runnable wrapRunnableWithSnapshot(@NonNull final Runnable runnable, @NonNull final ContextSnapshot snapshot) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void applyContextSnapshot(@NonNull final ContextSnapshot snapshot) {
        ThreadContext.clearMap();
        if (!snapshot.map().isEmpty()) {
            ThreadContext.putAll(snapshot.map());
        }
        ThreadContext.clearStack();
        final List<String> stack = snapshot.stack();
        for (int i = stack.size() - 1; i >= 0; i--) {
            ThreadContext.push(stack.get(i));
        }
    }

    /**
     * Captured Log4j MDC state consisting of the context map and stack at the moment a task is wrapped.
     * Each executor worker restores this snapshot before running a task and reinstates the previous
     * values afterwards so diagnostic context survives thread hops.
     */
    protected record ContextSnapshot(@NonNull Map<String, String> map, @NonNull List<String> stack) {
    }
}
