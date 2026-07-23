// SPDX-License-Identifier: Apache-2.0
package com.swirlds.component.framework.model.internal.analysis;

import static com.swirlds.logging.legacy.LogMarker.EXCEPTION;
import static com.swirlds.logging.legacy.LogMarker.STARTUP;
import com.swirlds.component.framework.schedulers.builders.TaskSchedulerType;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Collection;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * A utility for checking direct scheduler use.
 */
public final class DirectSchedulerChecks {

    private static final Logger logger = LogManager.getLogger(DirectSchedulerChecks.class);

    private DirectSchedulerChecks() {
    }

    public static boolean checkForIllegalDirectSchedulerUse(@NonNull final Collection<ModelVertex> vertices) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Collect all direct vertices that are accessed by a scheduler.
     *
     * @param scheduler the scheduler to check
     * @return the set of direct vertices accessed by the scheduler
     */
    @NonNull
    private static Set<ModelVertex> collectDirectVerticesAccessedByScheduler(@NonNull final ModelVertex scheduler) {
        final Set<ModelVertex> directSchedulersAccessed = new HashSet<>();
        final Deque<ModelVertex> stack = new LinkedList<>();
        final Set<ModelVertex> visited = new HashSet<>();
        stack.addLast(scheduler);
        visited.add(scheduler);
        while (!stack.isEmpty()) {
            final ModelVertex next = stack.removeLast();
            for (final ModelEdge edge : next.getOutgoingEdges()) {
                final ModelVertex destination = edge.getDestination();
                final TaskSchedulerType destinationType = destination.getType();
                if (destinationType != TaskSchedulerType.DIRECT && destinationType != TaskSchedulerType.DIRECT_THREADSAFE) {
                    // we don't need to traverse edges that lead into non-direct schedulers
                    continue;
                }
                if (destinationType == TaskSchedulerType.DIRECT) {
                    directSchedulersAccessed.add(destination);
                }
                if (visited.add(destination)) {
                    stack.addLast(destination);
                    visited.add(destination);
                }
            }
        }
        return directSchedulersAccessed;
    }
}
