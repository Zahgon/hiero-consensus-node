// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.records;

import com.hedera.node.app.blocks.BlockHashSigner;
import com.hedera.node.app.blocks.BlockItemWriter;
import com.hedera.node.app.quiescence.QuiescedHeartbeat;
import com.hedera.node.app.quiescence.QuiescenceController;
import com.hedera.node.app.records.impl.BlockRecordManagerImpl;
import com.hedera.node.app.records.impl.BlockRecordStreamProducer;
import com.hedera.node.app.records.impl.WrappedRecordBlockHashMigration;
import com.hedera.node.app.records.impl.WrappedRecordFileBlockHashesDiskWriter;
import com.hedera.node.app.records.impl.producers.BlockRecordFormat;
import com.hedera.node.app.records.impl.producers.BlockRecordWriterFactory;
import com.hedera.node.app.records.impl.producers.StreamFileProducerConcurrent;
import com.hedera.node.app.records.impl.producers.StreamFileProducerSingleThreaded;
import com.hedera.node.app.records.impl.producers.formats.BlockRecordWriterFactoryImpl;
import com.hedera.node.app.records.impl.producers.formats.v6.BlockRecordFormatV6;
import com.hedera.node.app.records.impl.producers.formats.v7.BlockRecordFormatV7;
import com.hedera.node.app.services.NodeFeeManager;
import com.hedera.node.app.state.WorkingStateAccessor;
import com.hedera.node.config.ConfigProvider;
import com.hedera.node.config.data.BlockRecordStreamConfig;
import com.swirlds.platform.system.InitTrigger;
import com.swirlds.platform.system.Platform;
import com.swirlds.state.State;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.util.function.Supplier;
import javax.inject.Named;
import javax.inject.Singleton;

/**
 * A Dagger module for facilities in the {@link com.hedera.node.app.records} package.
 */
@Module
public abstract class BlockRecordInjectionModule {

    protected BlockRecordInjectionModule() {
        /* Nothing to do */
    }

    @Provides
    @Singleton
    static FileSystem provideFileSystem() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @Singleton
    public static BlockRecordStreamProducer provideStreamFileProducer(@NonNull final ConfigProvider configProvider, @NonNull final StreamFileProducerConcurrent concurrent, @NonNull final StreamFileProducerSingleThreaded serial) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @Singleton
    public static BlockRecordManager provideBlockRecordManager(@NonNull final InitTrigger initTrigger, @NonNull final ConfigProvider configProvider, @NonNull final WorkingStateAccessor state, @NonNull final BlockRecordStreamProducer streamFileProducer, @NonNull final QuiescenceController quiescenceController, @NonNull final QuiescedHeartbeat quiescedHeartbeat, @NonNull final Platform platform, @NonNull final WrappedRecordFileBlockHashesDiskWriter wrappedRecordHashesDiskWriter, @NonNull final BlockHashSigner blockHashSigner, @NonNull final WrappedRecordBlockHashMigration wrappedRecordBlockHashMigration, @NonNull final BlockRecordManager.Lifecycle blockLifecycle, @NonNull @Named("wrb") final Supplier<BlockItemWriter> wrbWriterSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @Singleton
    public static BlockRecordManager.Lifecycle provideBlockRecordManagerLifecycle(@NonNull final NodeFeeManager nodeFeeManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @Singleton
    public static BlockRecordFormat provideBlockRecordFormat(@NonNull final ConfigProvider configProvider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Binds
    @Singleton
    public abstract BlockRecordWriterFactory provideBlockRecordWriterFactory(@NonNull BlockRecordWriterFactoryImpl impl);
}
