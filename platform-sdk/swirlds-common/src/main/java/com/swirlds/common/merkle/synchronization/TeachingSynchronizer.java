// SPDX-License-Identifier: Apache-2.0
package com.swirlds.common.merkle.synchronization;

import static com.swirlds.logging.legacy.LogMarker.RECONNECT;
import com.swirlds.base.time.Time;
import com.swirlds.common.merkle.synchronization.streams.AsyncInputStream;
import com.swirlds.common.merkle.synchronization.streams.AsyncOutputStream;
import com.swirlds.common.merkle.synchronization.utility.MerkleSynchronizationException;
import com.swirlds.common.merkle.synchronization.views.TeacherTreeView;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.SocketException;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.consensus.concurrent.manager.ThreadManager;
import org.hiero.consensus.concurrent.pool.StandardWorkGroup;
import org.hiero.consensus.reconnect.config.ReconnectConfig;

/**
 * Performs reconnect in the role of the teacher.
 */
public class TeachingSynchronizer {

    private static final Logger logger = LogManager.getLogger(TeachingSynchronizer.class);

    private static final String WORK_GROUP_NAME = "reconnect-teacher";

    private final Time time;

    private final DataInputStream inputStream;

    private final DataOutputStream outputStream;

    private final TeacherTreeView view;

    private final ReconnectConfig reconnectConfig;

    private final StandardWorkGroup workGroup;

    private final AtomicReference<Throwable> firstReconnectException = new AtomicReference<>();

    /**
     * Constructs a new teaching synchronizer.
     *
     * @param time the wall clock time
     * @param threadManager responsible for managing thread lifecycles
     * @param in the input stream for receiving data from the learner
     * @param out the output stream for sending data to the learner
     * @param view the teacher's view into the merkle tree being synchronized
     * @param breakConnection a callback to disconnect the connection on failure
     * @param reconnectConfig the reconnect configuration
     */
    public TeachingSynchronizer(@NonNull final Time time, @NonNull final ThreadManager threadManager, @NonNull final DataInputStream in, @NonNull final DataOutputStream out, @NonNull final TeacherTreeView view, @NonNull final Runnable breakConnection, @NonNull final ReconnectConfig reconnectConfig) {
        this.time = Objects.requireNonNull(time, "time is null");
        this.inputStream = Objects.requireNonNull(in, "inputStream is null");
        this.outputStream = Objects.requireNonNull(out, "outputStream is null");
        this.view = Objects.requireNonNull(view, "view is null");
        this.reconnectConfig = Objects.requireNonNull(reconnectConfig, "reconnectConfig is null");
        final Function<Throwable, Boolean> reconnectExceptionListener = e -> {
            Throwable cause = e;
            while (cause != null) {
                if (cause instanceof SocketException socketEx) {
                    if (socketEx.getMessage().equalsIgnoreCase("Connection reset by peer")) {
                        // Connection issues during reconnects are expected and recoverable, just
                        // log them as info. All other exceptions should be treated as real errors
                        logger.info(RECONNECT.getMarker(), "Connection reset while sending tree. Aborting");
                        return true;
                    }
                }
                cause = cause.getCause();
            }
            firstReconnectException.compareAndSet(null, e);
            // Let StandardWorkGroup log it as an error using the EXCEPTION marker
            return false;
        };
        workGroup = createStandardWorkGroup(threadManager, breakConnection, reconnectExceptionListener);
    }

    public void synchronize() throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected StandardWorkGroup createStandardWorkGroup(@NonNull final ThreadManager threadManager, @NonNull final Runnable breakConnection, @Nullable final Function<Throwable, Boolean> exceptionListener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected AsyncOutputStream buildOutputStream(@NonNull final StandardWorkGroup workGroup, @NonNull final DataOutputStream out, @NonNull final ReconnectConfig reconnectConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
