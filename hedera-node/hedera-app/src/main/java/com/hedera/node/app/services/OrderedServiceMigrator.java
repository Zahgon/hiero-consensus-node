// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.services;

import static java.util.Objects.requireNonNull;
import com.hedera.hapi.block.stream.output.StateChanges;
import com.hedera.hapi.node.base.SemanticVersion;
import com.hedera.node.app.config.ConfigProviderImpl;
import com.hedera.node.app.metrics.StoreMetricsServiceImpl;
import com.hedera.node.app.service.entityid.EntityIdService;
import com.hedera.node.app.spi.migrate.StartupNetworks;
import com.hedera.node.app.state.merkle.MerkleSchemaRegistry;
import com.swirlds.config.api.Configuration;
import com.swirlds.platform.system.InitTrigger;
import com.swirlds.state.State;
import com.swirlds.state.lifecycle.SchemaRegistry;
import com.swirlds.state.lifecycle.Service;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * The entire purpose of this class is to ensure that inter-service dependencies are respected between
 * migrations. The only required dependency right now is the {@link EntityIdService}, which is needed
 * for genesis blocklist accounts in the token service genesis migration. (See {@link
 * Service#registerSchemas(SchemaRegistry)}).
 *
 * <p>Note: there are only two ordering requirements to maintain: first, that the entity ID service
 * is migrated before the token service; and second, that the remaining services are migrated _in any
 * deterministic order_. In order to ensure the entity ID service is migrated before the token service,
 * we'll just migrate the entity ID service first.
 */
public class OrderedServiceMigrator implements ServiceMigrator {

    private static final Logger logger = LogManager.getLogger(OrderedServiceMigrator.class);

    @Override
    public List<StateChanges.Builder> doMigrations(@NonNull final State state, @NonNull final ServicesRegistry servicesRegistry, @Nullable final SemanticVersion previousVersion, @NonNull final SemanticVersion currentVersion, @NonNull final Configuration appConfig, @NonNull final Configuration platformConfig, @NonNull final StartupNetworks startupNetworks, @NonNull final StoreMetricsServiceImpl storeMetricsService, @NonNull final ConfigProviderImpl configProvider, @NonNull final InitTrigger trigger) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
