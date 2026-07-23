// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.event.report;

import static com.swirlds.base.formatting.TextEffect.BRIGHT_RED;
import static com.swirlds.base.formatting.TextEffect.BRIGHT_YELLOW;
import com.swirlds.base.formatting.TextTable;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.nio.file.Path;
import java.time.Instant;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Objects;

/**
 * A report summarizing a collection of event stream files from multiple nodes
 */
public class EventStreamMultiNodeReport {

    /**
     * A map from a directory to an {@link EventStreamInfo} which summarizes that event stream files in that directory
     */
    private final Map<String, EventStreamInfo> individualReports = new HashMap<>();

    public void addIndividualReport(@NonNull final Path directory, @NonNull final EventStreamReport individualReport) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
