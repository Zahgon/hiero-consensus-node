// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.metrics.config;

import com.swirlds.config.api.ConfigurationExtension;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Set;
import org.hiero.consensus.metrics.platform.prometheus.PrometheusConfig;

/**
 * Registers configuration types for the metrics module.
 */
public class MetricsConfigurationExtension implements ConfigurationExtension {

    @NonNull
    public Set<Class<? extends Record>> getConfigDataTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
