// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.pces.impl.writer;

import static java.util.Objects.requireNonNull;
import com.swirlds.base.time.Time;
import com.swirlds.config.api.Configuration;
import com.swirlds.metrics.api.Metrics;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.IOException;
import java.io.UncheckedIOException;
import org.hiero.consensus.model.event.PlatformEvent;
import org.hiero.consensus.model.hashgraph.EventWindow;
import org.hiero.consensus.model.node.NodeId;
import org.hiero.consensus.pces.config.FileSyncOption;
import org.hiero.consensus.pces.config.PcesConfig;
import org.hiero.consensus.pces.impl.common.CommonPcesWriter;

public class DefaultInlinePcesWriter implements InlinePcesWriter {

    private final CommonPcesWriter commonPcesWriter;

    private final NodeId selfId;

    private final FileSyncOption fileSyncOption;

    private final PcesWriterPerEventMetrics pcesWriterPerEventMetrics;

    /**
     * Constructor
     *
     * @param configuration    the configuration of the platform
     * @param metrics          the metrics system of the platform
     * @param time             the time source of the platform
     * @param commonPcesWriter the common writer that manages file I/O
     * @param selfId           the ID of this node
     */
    public DefaultInlinePcesWriter(@NonNull final Configuration configuration, @NonNull final Metrics metrics, @NonNull final Time time, @NonNull final CommonPcesWriter commonPcesWriter, @NonNull final NodeId selfId) {
        this.commonPcesWriter = requireNonNull(commonPcesWriter, "commonPcesWriter is required");
        this.selfId = requireNonNull(selfId, "selfId is required");
        this.fileSyncOption = configuration.getConfigData(PcesConfig.class).inlinePcesSyncOption();
        this.pcesWriterPerEventMetrics = new PcesWriterPerEventMetrics(metrics, time);
    }

    @Override
    public void beginStreamingNewEvents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public PlatformEvent writeEvent(@NonNull final PlatformEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void registerDiscontinuity(@NonNull Long newOriginRound) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void updateNonAncientEventBoundary(@NonNull EventWindow nonAncientBoundary) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setMinimumBirthRoundToStore(@NonNull final Long minimumBirthRoundToStore) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
