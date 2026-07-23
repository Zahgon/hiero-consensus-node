// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.blocks.impl.streaming;

import static com.hedera.hapi.util.HapiUtils.asAccountString;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.block.stream.Block;
import com.hedera.hapi.block.stream.BlockItem;
import com.hedera.node.app.blocks.BlockItemWriter;
import com.hedera.node.app.spi.records.SelfNodeAccountIdManager;
import com.hedera.node.config.ConfigProvider;
import com.hedera.node.config.data.BlockStreamConfig;
import com.hedera.node.internal.network.PendingProof;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.IOException;
import java.nio.file.FileSystem;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.zip.GZIPOutputStream;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * A block item writer implementation that streams blocks to Block Nodes using gRPC bidirectional streaming.
 * This writer interfaces with {@link BlockBufferService} to manage block states and coordinates
 * the streaming of block items.
 * @see BlockBufferService
 * @see BlockNodeStreamingConnection
 */
public class GrpcBlockItemWriter implements BlockItemWriter {

    private static final Logger logger = LogManager.getLogger(GrpcBlockItemWriter.class);

    private static final String COMPLETE_PENDING_EXTENSION = ".pnd.gz";

    private final BlockBufferService blockBufferService;

    private final ConfigProvider configProvider;

    private final SelfNodeAccountIdManager selfNodeAccountIdManager;

    private final FileSystem fileSystem;

    private long blockNumber;

    private final Path nodeScopedBlockDir;

    /**
     * Construct a new GrpcBlockItemWriter.
     *
     * @param configProvider configuration provider
     * @param selfNodeAccountIdManager information about the current node
     * @param fileSystem the file system to use for writing block files
     * @param blockBufferService the block stream state manager that maintains the state of the block
     */
    public GrpcBlockItemWriter(@NonNull final ConfigProvider configProvider, @NonNull final SelfNodeAccountIdManager selfNodeAccountIdManager, @NonNull final FileSystem fileSystem, @NonNull final BlockBufferService blockBufferService) {
        this.configProvider = requireNonNull(configProvider, "configProvider must not be null");
        this.selfNodeAccountIdManager = requireNonNull(selfNodeAccountIdManager, "selfNodeAccountIdManager must not be null");
        this.fileSystem = requireNonNull(fileSystem, "fileSystem must not be null");
        this.blockBufferService = requireNonNull(blockBufferService, "blockBufferService must not be null");
        // Compute directory for block files
        final var blockStreamConfig = configProvider.getConfiguration().getConfigData(BlockStreamConfig.class);
        final Path blockDir = fileSystem.getPath(blockStreamConfig.blockFileDir());
        nodeScopedBlockDir = blockDir.resolve("block-" + asAccountString(selfNodeAccountIdManager.getSelfNodeAccountId()));
    }

    @Override
    public void openBlock(long blockNumber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writePbjItem(@NonNull BlockItem blockItem) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writePbjItemAndBytes(@NonNull final BlockItem item, @NonNull final Bytes bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void closeCompleteBlock() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void flushPendingBlock(@NonNull final PendingProof pendingProof) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Path pendingContentsPath(@NonNull final Path blockDir, final long blockNumber) {
        final var baseName = FileBlockItemWriter.longToFileName(blockNumber);
        return blockDir.resolve(baseName + COMPLETE_PENDING_EXTENSION);
    }
}
