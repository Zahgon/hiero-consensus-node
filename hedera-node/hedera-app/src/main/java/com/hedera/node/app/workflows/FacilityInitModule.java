// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.workflows;

import static com.hedera.hapi.node.base.ResponseCodeEnum.SUCCESS;
import static com.hedera.node.app.blocks.schemas.V0560BlockStreamSchema.BLOCK_STREAM_INFO_STATE_ID;
import static com.hedera.node.app.records.BlockRecordService.EPOCH;
import static com.hedera.node.app.records.schemas.V0490BlockRecordSchema.BLOCKS_STATE_ID;
import static com.hedera.node.app.service.token.impl.api.TokenServiceApiProvider.TOKEN_SERVICE_API_PROVIDER;
import static com.hedera.node.app.util.FileUtilities.createFileID;
import static com.hedera.node.app.util.FileUtilities.getFileContent;
import static com.hedera.node.app.util.FileUtilities.observePropertiesAndPermissions;
import static com.hedera.node.config.types.StreamMode.RECORDS;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.FileID;
import com.hedera.hapi.node.state.blockrecords.BlockInfo;
import com.hedera.hapi.node.state.blockstream.BlockStreamInfo;
import com.hedera.hapi.node.state.file.File;
import com.hedera.hapi.node.transaction.ExchangeRateSet;
import com.hedera.node.app.blocks.BlockStreamService;
import com.hedera.node.app.config.BootstrapConfigProviderImpl;
import com.hedera.node.app.config.ConfigProviderImpl;
import com.hedera.node.app.fees.ExchangeRateManager;
import com.hedera.node.app.fees.FeeManager;
import com.hedera.node.app.fees.FeeService;
import com.hedera.node.app.fees.schemas.V0490FeeSchema;
import com.hedera.node.app.records.BlockRecordService;
import com.hedera.node.app.service.addressbook.impl.AddressBookServiceImpl;
import com.hedera.node.app.service.consensus.impl.ConsensusServiceImpl;
import com.hedera.node.app.service.contract.impl.ContractServiceImpl;
import com.hedera.node.app.service.file.ReadableFileStore;
import com.hedera.node.app.service.file.impl.FileServiceImpl;
import com.hedera.node.app.service.networkadmin.impl.NetworkServiceImpl;
import com.hedera.node.app.service.schedule.ScheduleService;
import com.hedera.node.app.service.schedule.ScheduleServiceApi;
import com.hedera.node.app.service.schedule.impl.ScheduleServiceImpl;
import com.hedera.node.app.service.token.api.TokenServiceApi;
import com.hedera.node.app.service.token.impl.TokenServiceImpl;
import com.hedera.node.app.service.util.impl.UtilServiceImpl;
import com.hedera.node.app.spi.AppContext;
import com.hedera.node.app.spi.api.ServiceApiProvider;
import com.hedera.node.app.spi.fees.FeeCharging;
import com.hedera.node.app.spi.fees.QueryFeeCalculator;
import com.hedera.node.app.spi.fees.ServiceFeeCalculator;
import com.hedera.node.app.state.WorkingStateAccessor;
import com.hedera.node.app.store.ReadableStoreFactoryImpl;
import com.hedera.node.app.throttle.ThrottleServiceManager;
import com.hedera.node.config.ConfigProvider;
import com.hedera.node.config.data.FilesConfig;
import com.hedera.node.config.data.HederaConfig;
import com.hedera.node.config.types.StreamMode;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.swirlds.state.State;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.ElementsIntoSet;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Supplier;
import javax.inject.Singleton;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Module that provides initialization for the state-dependent facilities used to execute transactions.
 * These include the fees, exchange rates, and throttling facilities; as well as the {@link WorkingStateAccessor}.
 */
@Module
public interface FacilityInitModule {

    Logger log = LogManager.getLogger(FacilityInitModule.class);

    @FunctionalInterface
    interface FacilityInitializer {

        void initialize(@NonNull State state, @NonNull StreamMode streamMode);
    }

    @Provides
    @Singleton
    static Supplier<FeeCharging> provideBaseFeeCharging(@NonNull final AppContext appContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @ElementsIntoSet
    @Singleton
    static Set<ServiceFeeCalculator> provideTokenServiceFeeCalculators(TokenServiceImpl tokenService) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @ElementsIntoSet
    @Singleton
    static Set<ServiceFeeCalculator> provideConsensusServiceFeeCalculators(ConsensusServiceImpl consensusService) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @ElementsIntoSet
    @Singleton
    static Set<QueryFeeCalculator> provideConsensusQueryFeeCalculators(ConsensusServiceImpl consensusService) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @ElementsIntoSet
    @Singleton
    static Set<QueryFeeCalculator> provideTokenQueryFeeCalculators(TokenServiceImpl tokenService) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @ElementsIntoSet
    @Singleton
    static Set<ServiceFeeCalculator> provideScheduleServiceFeeCalculators(ScheduleServiceImpl scheduleService) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @ElementsIntoSet
    @Singleton
    static Set<QueryFeeCalculator> provideScheduleQueryFeeCalculators(ScheduleServiceImpl scheduleService) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @ElementsIntoSet
    @Singleton
    static Set<ServiceFeeCalculator> provideFileServiceFeeCalculators(FileServiceImpl fileService) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @ElementsIntoSet
    @Singleton
    static Set<QueryFeeCalculator> provideFileQueryFeeCalculators(FileServiceImpl fileService) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @ElementsIntoSet
    @Singleton
    static Set<ServiceFeeCalculator> provideContractServiceFeeCalculators(ContractServiceImpl contractService) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @ElementsIntoSet
    @Singleton
    static Set<ServiceFeeCalculator> provideUtilServiceFeeCalculators(UtilServiceImpl utilService) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @ElementsIntoSet
    @Singleton
    static Set<QueryFeeCalculator> provideNetworkQueryFeeCalculators(NetworkServiceImpl networkService) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @ElementsIntoSet
    @Singleton
    static Set<ServiceFeeCalculator> provideAddressBookFeeCalculators(AddressBookServiceImpl addressBookService) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @ElementsIntoSet
    @Singleton
    static Set<QueryFeeCalculator> provideContractQueryFeeCalculators(ContractServiceImpl contractService) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @Singleton
    static Map<Class<?>, ServiceApiProvider<?>> provideApiProviders(@NonNull final ScheduleService scheduleService) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Binds
    @Singleton
    ConfigProvider bindConfigProvider(@NonNull ConfigProviderImpl configProvider);

    @Provides
    @Singleton
    static FacilityInitializer initFacilities(@NonNull final FeeManager feeManager, @NonNull final FileServiceImpl fileService, @NonNull final ConfigProviderImpl configProvider, @NonNull final BootstrapConfigProviderImpl bootstrapConfigProvider, @NonNull final ExchangeRateManager exchangeRateManager, @NonNull final ThrottleServiceManager throttleServiceManager, @NonNull final WorkingStateAccessor workingStateAccessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void initializeExchangeRateManager(@NonNull final State state, @NonNull final ConfigProvider configProvider, @NonNull final ExchangeRateManager exchangeRateManager) {
        final var filesConfig = configProvider.getConfiguration().getConfigData(FilesConfig.class);
        final var fileNum = filesConfig.exchangeRates();
        final var file = requireNonNull(getFileFromStorage(state, configProvider, fileNum), "The initialized state had no exchange rates file 0.0." + fileNum);
        final var midnightRates = requireNonNull(state.getReadableStates(FeeService.NAME).<ExchangeRateSet>getSingleton(V0490FeeSchema.MIDNIGHT_RATES_STATE_ID).get(), "The initialized state had no midnight rates");
        exchangeRateManager.init(state, file.contents(), midnightRates);
    }

    private static void initializeFeeManager(@NonNull final State state, @NonNull final FileServiceImpl fileService, @NonNull final ConfigProvider configProvider, @NonNull final FeeManager feeManager) {
        log.info("Initializing fee schedules");
        final var filesConfig = configProvider.getConfiguration().getConfigData(FilesConfig.class);
        final var fileNum = filesConfig.feeSchedules();
        final var file = requireNonNull(getFileFromStorage(state, configProvider, fileNum), "The initialized state had no fee schedule file 0.0." + fileNum);
        final var status = feeManager.update(file.contents());
        if (status != SUCCESS) {
            // (FUTURE) Ideally this would be a fatal error, but unlike the exchange rates file, it
            // is possible with the current design for state to include a partial fee schedules file,
            // so we cannot fail hard here
            log.error("State file 0.0.{} did not contain parseable fee schedules ({})", fileNum, status);
        }
        final var simpleFeesFileNum = filesConfig.simpleFeesSchedules();
        final var simpleFeesFile = getFileFromStorage(state, configProvider, simpleFeesFileNum);
        final Bytes simpleFeesContents;
        if (simpleFeesFile == null) {
            log.warn("The initialized state had no simple fee schedule file 0.0.{}, using bootstrap genesis schedules", simpleFeesFileNum);
            simpleFeesContents = fileService.fileSchema().genesisSimpleFeesSchedules(configProvider.getConfiguration());
        } else {
            simpleFeesContents = simpleFeesFile.contents();
        }
        final var simpleStatus = feeManager.updateSimpleFees(simpleFeesContents);
        if (simpleStatus != SUCCESS) {
            log.error("State file 0.0.{} did not contain parseable simple fee schedules ({})", simpleFeesFileNum, status);
        }
    }

    private static boolean hasHandledGenesisTxn(@NonNull final State state, @NonNull final StreamMode streamMode) {
        if (streamMode == RECORDS) {
            final var blockInfo = state.getReadableStates(BlockRecordService.NAME).<BlockInfo>getSingleton(BLOCKS_STATE_ID).get();
            return !EPOCH.equals(Optional.ofNullable(blockInfo).map(BlockInfo::consTimeOfLastHandledTxn).orElse(EPOCH));
        } else {
            final var blockStreamInfo = state.getReadableStates(BlockStreamService.NAME).<BlockStreamInfo>getSingleton(BLOCK_STREAM_INFO_STATE_ID).get();
            return !EPOCH.equals(Optional.ofNullable(blockStreamInfo).map(BlockStreamInfo::lastHandleTime).orElse(EPOCH));
        }
    }

    @Nullable
    private static File getFileFromStorage(@NonNull final State state, @NonNull final ConfigProvider configProvider, final long fileNum) {
        final var readableFileStore = new ReadableStoreFactoryImpl(state).readableStore(ReadableFileStore.class);
        final var hederaConfig = configProvider.getConfiguration().getConfigData(HederaConfig.class);
        final var fileId = FileID.newBuilder().fileNum(fileNum).shardNum(hederaConfig.shard()).realmNum(hederaConfig.realm()).build();
        return readableFileStore.getFileLeaf(fileId);
    }

    private static Bytes throttleDefinitionsFrom(@NonNull final State state, @NonNull final ConfigProvider configProvider) {
        final var config = configProvider.getConfiguration();
        final var filesConfig = config.getConfigData(FilesConfig.class);
        final var throttleDefinitionsId = createFileID(filesConfig.throttleDefinitions(), config);
        return getFileContent(state, throttleDefinitionsId);
    }
}
