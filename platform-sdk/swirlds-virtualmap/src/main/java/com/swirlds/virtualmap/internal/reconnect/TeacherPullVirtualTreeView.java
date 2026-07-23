// SPDX-License-Identifier: Apache-2.0
package com.swirlds.virtualmap.internal.reconnect;

import static com.swirlds.logging.legacy.LogMarker.EXCEPTION;
import static com.swirlds.logging.legacy.LogMarker.RECONNECT;
import com.hedera.pbj.runtime.io.buffer.BufferedData;
import com.swirlds.base.time.Time;
import com.swirlds.common.merkle.synchronization.streams.AsyncInputStream;
import com.swirlds.common.merkle.synchronization.streams.AsyncOutputStream;
import com.swirlds.common.merkle.synchronization.utility.MerkleSynchronizationException;
import com.swirlds.common.merkle.synchronization.views.TeacherTreeView;
import com.swirlds.virtualmap.VirtualMap;
import com.swirlds.virtualmap.datasource.VirtualLeafBytes;
import com.swirlds.virtualmap.internal.Path;
import com.swirlds.virtualmap.internal.RecordAccessor;
import com.swirlds.virtualmap.internal.merkle.VirtualMapMetadata;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.base.crypto.Hash;
import org.hiero.consensus.concurrent.pool.StandardWorkGroup;
import org.hiero.consensus.reconnect.config.ReconnectConfig;

/**
 * A teacher tree view for virtual map reconnect.
 */
public final class TeacherPullVirtualTreeView implements TeacherTreeView {

    private static final Logger logger = LogManager.getLogger(TeacherPullVirtualTreeView.class);

    /**
     * The state representing the tree being reconnected. For the teacher, this corresponds to the saved state.
     * For the learner, this is the state of the tree being serialized into.
     */
    private final VirtualMapMetadata reconnectState;

    private final ReconnectConfig reconnectConfig;

    /**
     * The {@link RecordAccessor} used for accessing the original map state.
     */
    private final RecordAccessor records;

    /**
     * Create a new {@link TeacherPullVirtualTreeView}.
     *
     * @param map
     * 		The map node on the teacher side of the saved state that we are going to reconnect.
     */
    public TeacherPullVirtualTreeView(final ReconnectConfig reconnectConfig, final VirtualMap map) {
        this.reconnectConfig = reconnectConfig;
        this.records = map.detach();
        this.reconnectState = map.getMetadata();
    }

    @Override
    public void startTeacherTasks(final Time time, final StandardWorkGroup workGroup, final AsyncInputStream in, final AsyncOutputStream out) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Synchronously reads the root node request from the learner, then sends back the root
     * response containing the teacher's first/last leaf path range. This must complete before
     * any parallel tasks are forked so the learner can initialize its traversal order and begin
     * sending non-root requests.
     *
     * @param in  the async input stream to read the root request from
     * @param out the async output stream to send the root response to
     * @throws MerkleSynchronizationException if the exchange fails, times out, or is interrupted
     */
    private void exchangeRootNode(final AsyncInputStream in, final AsyncOutputStream out) {
        final byte[] rootRequestBytes = in.readAnticipatedMessageSync();
        if (rootRequestBytes == null) {
            throw new MerkleSynchronizationException("Stream closed before root node request was received");
        }
        final PullVirtualTreeRequest rootRequest = PullVirtualTreeRequest.parseFrom(BufferedData.wrap(rootRequestBytes));
        if (rootRequest.path() != Path.ROOT_PATH) {
            throw new MerkleSynchronizationException("Expected root request (path 0), got path " + rootRequest.path());
        }
        final Hash teacherRootHash = loadHash(Path.ROOT_PATH);
        final boolean isClean = (teacherRootHash == null) || teacherRootHash.equals(rootRequest.hash());
        final long firstLeafPath = reconnectState.getFirstLeafPath();
        final long lastLeafPath = reconnectState.getLastLeafPath();
        final PullVirtualTreeResponse rootResponse = new PullVirtualTreeResponse(Path.ROOT_PATH, isClean, firstLeafPath, lastLeafPath, null);
        logger.info(RECONNECT.getMarker(), "Teacher sending root node response: firstLeafPath={}, lastLeafPath={}", firstLeafPath, lastLeafPath);
        final byte[] responseBytes = new byte[rootResponse.getSizeInBytes()];
        rootResponse.writeTo(BufferedData.wrap(responseBytes));
        try {
            out.sendAsync(responseBytes);
        } catch (final InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new MerkleSynchronizationException("Interrupted while sending root node response", e);
        }
    }

    public boolean isLeaf(final long path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Hash loadHash(final long path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public VirtualLeafBytes<?> loadLeaf(final long path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public VirtualMapMetadata getReconnectState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
