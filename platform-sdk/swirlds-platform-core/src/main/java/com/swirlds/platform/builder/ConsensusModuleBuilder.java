// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.builder;

import static com.swirlds.logging.legacy.LogMarker.ERROR;
import static com.swirlds.logging.legacy.LogMarker.STARTUP;
import com.swirlds.config.api.Configuration;
import com.swirlds.platform.reconnect.ReconnectModule;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.List;
import java.util.ServiceLoader;
import java.util.ServiceLoader.Provider;
import java.util.stream.Collectors;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.consensus.event.creator.EventCreatorModule;
import org.hiero.consensus.event.intake.EventIntakeModule;
import org.hiero.consensus.gossip.GossipModule;
import org.hiero.consensus.hashgraph.HashgraphModule;
import org.hiero.consensus.pces.PcesModule;

/**
 * A builder for consensus modules using the ServiceLoader mechanism.
 *
 * <p>Module selection is driven by {@link ModulesConfig}. When a config property is set, the
 * provider whose JPMS module name matches the property value is selected. When the property is
 * empty and only one provider exists, that provider is used. When the property is empty but
 * multiple providers exist, an {@link IllegalStateException} is thrown to prevent
 * non-deterministic selection across nodes.
 */
public class ConsensusModuleBuilder {

    private static final Logger log = LogManager.getLogger(ConsensusModuleBuilder.class);

    private ConsensusModuleBuilder() {
    }

    public static <T> T createModule(@NonNull final Class<T> moduleClass, @NonNull final Configuration configuration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static <T> T createModule(@NonNull final Class<T> moduleClass, final String selectedModule) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static <T> String getSelectedModule(@NonNull final Class<T> moduleClass, @NonNull final Configuration configuration) {
        final ModulesConfig modulesConfig = configuration.getConfigData(ModulesConfig.class);
        if (moduleClass.equals(EventCreatorModule.class))
            return modulesConfig.eventCreator();
        if (moduleClass.equals(EventIntakeModule.class))
            return modulesConfig.eventIntake();
        if (moduleClass.equals(GossipModule.class))
            return modulesConfig.gossip();
        if (moduleClass.equals(HashgraphModule.class))
            return modulesConfig.hashgraph();
        if (moduleClass.equals(ReconnectModule.class))
            return modulesConfig.reconnect();
        if (moduleClass.equals(PcesModule.class))
            return modulesConfig.pces();
        throw new IllegalStateException("Module:" + moduleClass.getSimpleName() + " not recognized");
    }

    static <T> List<Provider<T>> loadProviders(@NonNull final Class<T> moduleClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get a stable identifier for a ServiceLoader provider. Uses the JPMS module name when
     * available; falls back to the provider class's package name for classpath (unnamed module)
     * environments such as containers.
     */
    private static <T> String providerModuleName(@NonNull final Provider<T> provider) {
        final String jpmsName = provider.type().getModule().getName();
        return jpmsName != null ? jpmsName : provider.type().getPackageName();
    }
}
