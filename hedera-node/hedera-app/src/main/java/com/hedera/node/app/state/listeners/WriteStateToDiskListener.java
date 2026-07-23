// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.state.listeners;

import static java.util.Objects.requireNonNull;
import com.hedera.node.app.blocks.impl.streaming.BlockBufferService;
import com.hedera.node.app.service.addressbook.ReadableNodeStore;
import com.hedera.node.app.service.entityid.EntityIdFactory;
import com.hedera.node.app.service.file.ReadableUpgradeFileStore;
import com.hedera.node.app.service.networkadmin.ReadableFreezeStore;
import com.hedera.node.app.service.networkadmin.impl.handlers.ReadableFreezeUpgradeActions;
import com.hedera.node.app.service.token.ReadableStakingInfoStore;
import com.hedera.node.app.spi.migrate.StartupNetworks;
import com.hedera.node.app.store.ReadableStoreFactoryImpl;
import com.hedera.node.config.ConfigProvider;
import com.swirlds.common.utility.AutoCloseableWrapper;
import com.swirlds.platform.listeners.StateWriteToDiskCompleteListener;
import com.swirlds.platform.listeners.StateWriteToDiskCompleteNotification;
import com.swirlds.state.State;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.concurrent.Executor;
import java.util.function.Supplier;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Singleton;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Listener that will be notified with {@link StateWriteToDiskCompleteNotification} when state is
 * written to disk. This writes {@code NOW_FROZEN_MARKER} to disk when upgrade is pending
 */
@Singleton
public class WriteStateToDiskListener implements StateWriteToDiskCompleteListener {

    private static final Logger log = LogManager.getLogger(WriteStateToDiskListener.class);

    private final Supplier<AutoCloseableWrapper<State>> stateAccessor;

    private final Executor executor;

    private final ConfigProvider configProvider;

    private final StartupNetworks startupNetworks;

    private final EntityIdFactory entityIdFactory;

    private final BlockBufferService blockBufferService;

    @Inject
    public WriteStateToDiskListener(@NonNull final Supplier<AutoCloseableWrapper<State>> stateAccessor, @NonNull @Named("FreezeService") final Executor executor, @NonNull final ConfigProvider configProvider, @NonNull final StartupNetworks startupNetworks, @NonNull final EntityIdFactory entityIdFactory, @NonNull final BlockBufferService blockBufferService) {
        this.stateAccessor = requireNonNull(stateAccessor);
        this.executor = requireNonNull(executor);
        this.configProvider = requireNonNull(configProvider);
        this.startupNetworks = requireNonNull(startupNetworks);
        this.entityIdFactory = requireNonNull(entityIdFactory);
        this.blockBufferService = requireNonNull(blockBufferService);
    }

    @Override
    public void notify(@NonNull final StateWriteToDiskCompleteNotification notification) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void externalizeFreezeIfUpgradePending() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
