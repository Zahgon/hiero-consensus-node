// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.blocks;

import com.hedera.node.app.blocks.impl.BlockStreamManagerImpl;
import com.hedera.node.app.blocks.impl.BoundaryStateChangeListener;
import com.hedera.node.app.blocks.impl.streaming.BlockBufferService;
import com.hedera.node.app.blocks.impl.streaming.BlockNodeConfigService;
import com.hedera.node.app.blocks.impl.streaming.BlockNodeConnectionManager;
import com.hedera.node.app.blocks.impl.streaming.FileAndGrpcBlockItemWriter;
import com.hedera.node.app.blocks.impl.streaming.FileBlockItemWriter;
import com.hedera.node.app.blocks.impl.streaming.GrpcBlockItemWriter;
import com.hedera.node.app.metrics.BlockStreamMetrics;
import com.hedera.node.app.services.NodeFeeManager;
import com.hedera.node.app.services.NodeRewardManager;
import com.hedera.node.app.spi.info.NetworkInfo;
import com.hedera.node.app.spi.records.SelfNodeAccountIdManager;
import com.hedera.node.config.ConfigProvider;
import com.hedera.node.config.data.BlockStreamConfig;
import com.swirlds.metrics.api.Metrics;
import com.swirlds.state.State;
import dagger.Module;
import dagger.Provides;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.nio.file.FileSystem;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Supplier;
import javax.inject.Named;
import javax.inject.Singleton;

@Module
public interface BlockStreamModule {

    @Provides
    @Singleton
    static BlockBufferService provideBlockBufferService(@NonNull final ConfigProvider configProvider, @NonNull final BlockStreamMetrics blockStreamMetrics) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @Singleton
    static BlockNodeConfigService provideBlockNodeConfigService(@NonNull final ConfigProvider configProvider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @Singleton
    static BlockNodeConnectionManager provideBlockNodeConnectionManager(@NonNull final ConfigProvider configProvider, @NonNull final BlockBufferService blockBufferService, @NonNull final BlockStreamMetrics blockStreamMetrics, @NonNull final NetworkInfo networkInfo, @NonNull @Named("bn-blockingio-exec") final Supplier<ExecutorService> blockingIoExecutorSupplier, @NonNull final BlockNodeConfigService blockNodeConfigService) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @Named("bn-blockingio-exec")
    static Supplier<ExecutorService> provideBlockingIoExecutorSupplier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @Singleton
    static BlockStreamMetrics provideBlockStreamMetrics(@NonNull final Metrics metrics) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @Singleton
    static BlockStreamManager provideBlockStreamManager(@NonNull final BlockStreamManagerImpl impl) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @Singleton
    static Supplier<BlockItemWriter> bindBlockItemWriterSupplier(@NonNull final ConfigProvider configProvider, @NonNull final SelfNodeAccountIdManager selfNodeAccountIdManager, @NonNull final FileSystem fileSystem, @NonNull final BlockBufferService blockBufferService) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @Singleton
    @Named("wrb")
    static Supplier<BlockItemWriter> bindWrbBlockItemWriterSupplier(@NonNull final ConfigProvider configProvider, @NonNull final SelfNodeAccountIdManager selfNodeAccountIdManager, @NonNull final FileSystem fileSystem, @NonNull final BlockBufferService blockBufferService) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @Singleton
    static BlockStreamManager.Lifecycle provideBlockStreamManagerLifecycle(@NonNull final NodeRewardManager nodeRewardManager, @NonNull final BoundaryStateChangeListener listener, @NonNull final NodeFeeManager nodeFeeManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
