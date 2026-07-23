// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.gossip.config;

import com.swirlds.component.framework.schedulers.builders.TaskSchedulerConfiguration;
import com.swirlds.config.api.ConfigurationExtension;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Set;

/**
 * Registers configuration types for the gossip module.
 */
public class GossipConfigurationExtension implements ConfigurationExtension {

    @Override
    @NonNull
    public Set<Class<? extends Record>> getConfigDataTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public Set<ConverterPair<?>> getConverters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
