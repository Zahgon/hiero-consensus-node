// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.state.listeners;

import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.SemanticVersion;
import com.hedera.node.app.service.addressbook.ReadableNodeStore;
import com.hedera.node.app.service.entityid.EntityIdFactory;
import com.hedera.node.app.service.file.ReadableUpgradeFileStore;
import com.hedera.node.app.service.networkadmin.ReadableFreezeStore;
import com.hedera.node.app.service.networkadmin.impl.handlers.ReadableFreezeUpgradeActions;
import com.hedera.node.app.service.token.ReadableStakingInfoStore;
import com.hedera.node.app.store.ReadableStoreFactoryImpl;
import com.hedera.node.config.ConfigProvider;
import com.swirlds.platform.listeners.ReconnectCompleteListener;
import com.swirlds.platform.listeners.ReconnectCompleteNotification;
import com.swirlds.state.State;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.concurrent.Executor;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Singleton;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.consensus.platformstate.ReadablePlatformStateStore;

/**
 * A {@link ReconnectCompleteListener} that catches up on missed upgrade side effects after a reconnect.
 */
@Singleton
public class ReconnectListener implements ReconnectCompleteListener {

    private static final Logger log = LogManager.getLogger(ReconnectListener.class);

    private final Executor executor;

    private final ConfigProvider configProvider;

    private final EntityIdFactory entityIdFactory;

    @NonNull
    private final SemanticVersion softwareVersionFactory;

    @Inject
    public ReconnectListener(@NonNull @Named("FreezeService") final Executor executor, @NonNull final ConfigProvider configProvider, @NonNull final SemanticVersion softwareVersionFactory, @NonNull final EntityIdFactory entityIdFactory) {
        this.executor = requireNonNull(executor);
        this.configProvider = requireNonNull(configProvider);
        this.softwareVersionFactory = softwareVersionFactory;
        this.entityIdFactory = entityIdFactory;
    }

    @Override
    public void notify(@NonNull final ReconnectCompleteNotification notification) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
