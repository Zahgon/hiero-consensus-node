// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.event;

import static org.hiero.consensus.model.hashgraph.ConsensusConstants.ROUND_FIRST;
import com.swirlds.metrics.api.LongGauge;
import com.swirlds.metrics.api.LongGauge.Config;
import com.swirlds.metrics.api.Metrics;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Function;
import org.hiero.consensus.metrics.FunctionGauge;
import org.hiero.consensus.model.event.PlatformEvent;
import org.hiero.consensus.model.hashgraph.EventWindow;
import org.hiero.consensus.model.sequence.map.SequenceMap;
import org.hiero.consensus.model.sequence.map.StandardSequenceMap;

/**
 * Buffers events from the future (i.e. events with a birth round that is greater than the configured round). It is
 * important to note that the future event buffer is only used to store events from the near future that can be fully
 * validated. Events from beyond the event horizon (i.e. far future events that cannot be immediately validated) are
 * never stored by any part of the system.
 * <p>
 * Output from the future event buffer is guaranteed to preserve topological ordering, as long as the input to the
 * buffer is topologically ordered.
 */
public class FutureEventBuffer {

    /**
     * A little lambda that builds a new array list. Cache this here so we don't have to create a new lambda each time
     * we buffer a future event.
     */
    private static final Function<Long, List<PlatformEvent>> BUILD_LIST = x -> new ArrayList<>();

    private final FutureEventBufferingOption bufferingOption;

    private EventWindow eventWindow;

    private final SequenceMap<Long, List<PlatformEvent>> /* birth round */
    futureEvents = new StandardSequenceMap<>(ROUND_FIRST, 8, true, x -> x);

    /**
     * The total number of events in the buffer
     */
    private final AtomicLong bufferedEventCount = new AtomicLong(0);

    /**
     * The maximum birth round of events in the buffer
     */
    final LongGauge maxBufferedBirthRoundMetric;

    /**
     * Constructor.
     *
     * @param metrics the metrics instance to use for tracking the number of buffered events
     * @param bufferingOption the buffering option that defines how future events are buffered
     * @param name the name of the future event buffer, used for metrics
     */
    public FutureEventBuffer(@NonNull final Metrics metrics, @NonNull final FutureEventBufferingOption bufferingOption, @NonNull final String name) {
        this.bufferingOption = bufferingOption;
        eventWindow = EventWindow.getGenesisEventWindow();
        metrics.getOrCreate(new FunctionGauge.Config<>("platform", "futureEventBuffer_%s_count".formatted(name), Long.class, bufferedEventCount::get).withDescription(String.format("the number of events sitting in the %s future event buffer", name)).withUnit("count"));
        maxBufferedBirthRoundMetric = metrics.getOrCreate(new Config("platform", "futureEventBuffer_%s_maxBR".formatted(name)).withDescription("the maximum birth round of events in the future event buffer").withUnit("BR"));
    }

    @Nullable
    public PlatformEvent addEvent(@NonNull final PlatformEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public List<PlatformEvent> updateEventWindow(@NonNull final EventWindow eventWindow) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
