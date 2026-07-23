// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.workflows.handle;

import static com.hedera.node.app.info.DiskStartupNetworks.tryToExport;
import com.hedera.hapi.node.state.roster.Roster;
import com.hedera.node.app.hints.HintsService;
import com.hedera.node.app.hints.handlers.HintsHandlers;
import com.hedera.node.app.history.HistoryService;
import com.hedera.node.app.history.handlers.HistoryHandlers;
import com.hedera.node.app.records.handlers.MigrationRootHashVoteHandler;
import com.hedera.node.app.service.addressbook.impl.handlers.AddressBookHandlers;
import com.hedera.node.app.service.consensus.impl.handlers.ConsensusHandlers;
import com.hedera.node.app.service.contract.impl.ContractServiceImpl;
import com.hedera.node.app.service.contract.impl.handlers.ContractHandlers;
import com.hedera.node.app.service.contract.impl.handlers.EthereumTransactionHandler;
import com.hedera.node.app.service.entityid.EntityIdFactory;
import com.hedera.node.app.service.file.impl.handlers.FileHandlers;
import com.hedera.node.app.service.networkadmin.impl.handlers.NetworkAdminHandlers;
import com.hedera.node.app.service.schedule.impl.ScheduleServiceImpl;
import com.hedera.node.app.service.schedule.impl.handlers.ScheduleHandlers;
import com.hedera.node.app.service.token.impl.handlers.TokenHandlers;
import com.hedera.node.app.service.util.impl.UtilServiceImpl;
import com.hedera.node.app.service.util.impl.handlers.UtilHandlers;
import com.hedera.node.app.spi.AppContext;
import com.hedera.node.app.state.WorkingStateAccessor;
import com.hedera.node.app.workflows.dispatcher.TransactionHandlers;
import com.hedera.node.config.ConfigProvider;
import com.hedera.node.config.data.CacheConfig;
import com.hedera.node.internal.network.Network;
import com.hedera.node.internal.network.NodeMetadata;
import com.swirlds.common.utility.AutoCloseableWrapper;
import com.swirlds.state.State;
import dagger.Module;
import dagger.Provides;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.nio.file.Path;
import java.util.concurrent.Executor;
import java.util.concurrent.ForkJoinPool;
import java.util.function.BiConsumer;
import java.util.function.Supplier;
import javax.inject.Named;
import javax.inject.Singleton;

@Module
public interface HandleWorkflowModule {

    @Provides
    @Singleton
    static EntityIdFactory provideEntityIdFactory(@NonNull final AppContext appContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @Singleton
    static Supplier<ContractHandlers> provideContractHandlers(@NonNull final ContractServiceImpl contractService) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @Singleton
    static ScheduleHandlers provideScheduleHandlers(@NonNull final ScheduleServiceImpl scheduleService) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @Singleton
    static UtilHandlers provideUtilHandlers(@NonNull final UtilServiceImpl utilService) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @Singleton
    static HintsHandlers provideHintsHandlers(@NonNull final HintsService hintsService) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @Singleton
    static HistoryHandlers provideHistoryHandlers(@NonNull final HistoryService historyService) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @Singleton
    static EthereumTransactionHandler provideEthereumTransactionHandler(@NonNull final ContractServiceImpl contractService) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @Singleton
    static BiConsumer<Roster, Path> provideRosterExportHelper() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Runnable NO_OP = () -> {
    };

    @Provides
    static Supplier<AutoCloseableWrapper<State>> provideStateSupplier(@NonNull final WorkingStateAccessor workingStateAccessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @Named("CacheWarmer")
    static Executor provideCacheWarmerExecutor(@NonNull final ConfigProvider configProvider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @Named("FreezeService")
    static Executor provideFreezeServiceExecutor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @Singleton
    static TransactionHandlers provideTransactionHandlers(@NonNull final NetworkAdminHandlers networkAdminHandlers, @NonNull final ConsensusHandlers consensusHandlers, @NonNull final FileHandlers fileHandlers, @NonNull final Supplier<ContractHandlers> contractHandlers, @NonNull final ScheduleHandlers scheduleHandlers, @NonNull final TokenHandlers tokenHandlers, @NonNull final UtilHandlers utilHandlers, @NonNull final AddressBookHandlers addressBookHandlers, @NonNull final HintsHandlers hintsHandlers, @NonNull final HistoryHandlers historyHandlers, @NonNull final MigrationRootHashVoteHandler migrationRootHashVoteHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
