// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.metrics.platform;

import com.swirlds.metrics.api.Metric;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.hiero.consensus.model.node.NodeId;

/**
 * With the help of a {@code MetricsKeyRegistry} we ensure, that there are no two {@link Metric}s with the same
 * metric key, but conflicting configurations.
 * <p>
 * Before a new {@code Metric} is added, we must try to {@link #register(NodeId, String, Class)} its
 * metric key. Only if that is successful, can we add the {@code Metric}. When a {@code Metric} is removed,
 * it is recommended to {@link #unregister(NodeId, String)} it, to free the key.
 * <p>
 * Two configurations are conflicting, if the {@code Metric}-class are different or if one of them is global
 * and the other one is platform-specific.
 */
public class MetricKeyRegistry {

    private record Registration(Set<NodeId> nodeIds, Class<? extends Metric> clazz) {
    }

    private final Map<String, Registration> registrations = new HashMap<>();

    public synchronized boolean register(final NodeId nodeId, final String key, final Class<? extends Metric> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized void unregister(final NodeId nodeId, final String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
