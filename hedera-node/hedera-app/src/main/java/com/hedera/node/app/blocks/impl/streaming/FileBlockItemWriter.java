// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.blocks.impl.streaming;

import static com.hedera.hapi.util.HapiUtils.asAccountString;
import static com.hedera.node.app.blocks.BlockStreamManager.NUM_SIBLINGS_PER_BLOCK;
import static java.util.Objects.requireNonNull;
import static org.hiero.base.file.FileUtils.getAbsolutePath;
import com.hedera.hapi.block.stream.Block;
import com.hedera.hapi.block.stream.BlockItem;
import com.hedera.hapi.block.stream.BlockProof;
import com.hedera.hapi.block.stream.MerkleSiblingHash;
import com.hedera.hapi.block.stream.schema.BlockSchema;
import com.hedera.hapi.node.base.Timestamp;
import com.hedera.node.app.blocks.BlockItemWriter;
import com.hedera.node.app.spi.records.SelfNodeAccountIdManager;
import com.hedera.node.config.ConfigProvider;
import com.hedera.node.config.data.BlockStreamConfig;
import com.hedera.node.internal.network.PendingProof;
import com.hedera.pbj.runtime.ParseException;
import com.hedera.pbj.runtime.ProtoConstants;
import com.hedera.pbj.runtime.ProtoWriterTools;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.hedera.pbj.runtime.io.stream.ReadableStreamingData;
import com.hedera.pbj.runtime.io.stream.WritableStreamingData;
import com.swirlds.config.api.Configuration;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UncheckedIOException;
import java.math.BigInteger;
import java.nio.file.FileSystem;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.function.ToLongFunction;
import java.util.function.UnaryOperator;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Writes serialized block items to files, one per block number.
 */
public class FileBlockItemWriter implements BlockItemWriter {

    private static final Logger logger = LogManager.getLogger(FileBlockItemWriter.class);

    private static final ToLongFunction<File> PROOF_JSON_BLOCK_NUMBER_FN = f -> Long.parseLong(f.getName().substring(0, f.getName().length() - ".pnd.json".length()));

    private static final Comparator<File> PROOF_JSON_FILE_COMPARATOR = Comparator.comparingLong(PROOF_JSON_BLOCK_NUMBER_FN);

    /**
     * The file extension for complete block files.
     */
    private static final String COMPLETE_BLOCK_EXTENSION = ".blk";

    /**
     * The suffix added to RECORD_EXTENSION when they are compressed.
     */
    private static final String COMPRESSION_ALGORITHM_EXTENSION = ".gz";

    /**
     * Number of bytes in a single kilobyte.
     */
    private static final int ONE_KB_BYTES = 1024;

    /**
     * The node-specific path to the directory where block files are written
     */
    private final Path nodeScopedBlockDir;

    /**
     * Converts a base block number file name to the name of a complete block file.
     */
    private final UnaryOperator<String> completeFileName;

    /**
     * Converts a base block number file name to the name of a pending block file.
     */
    private final UnaryOperator<String> pendingFileName;

    /**
     * The file output stream we are writing to, which writes to the configured block file path
     */
    private WritableStreamingData writableStreamingData;

    /**
     * The state of this writer
     */
    private State state;

    /**
     * The block number for the file we are writing. Each file corresponds to one, and only one, block. Once it is
     * set in {@link #openBlock}, it is never changed.
     */
    private long blockNumber;

    /**
     * Buffer size to use for the outer file writer - in bytes.
     */
    private final int blockFileBufferOuterSizeBytes;

    /**
     * Buffer size to use for the inner file writer - in bytes.
     */
    private final int blockFileBufferInnerSizeBytes;

    /**
     * Buffer size to use for the GZIP file writer - in bytes.
     */
    private final int blockFileBufferGzipSizeBytes;

    private enum State {

        UNINITIALIZED, OPEN, CLOSED
    }

    /**
     * Construct a new FileBlockItemWriter.
     *
     * @param configProvider configuration provider
     * @param selfNodeAccountIdManager information about the current node
     * @param fileSystem the file system to use for writing block files
     */
    public FileBlockItemWriter(@NonNull final ConfigProvider configProvider, @NonNull final SelfNodeAccountIdManager selfNodeAccountIdManager, @NonNull final FileSystem fileSystem) {
        requireNonNull(configProvider, "The supplied argument 'configProvider' cannot be null!");
        requireNonNull(selfNodeAccountIdManager, "The supplied argument 'nodeInfo' cannot be null!");
        requireNonNull(fileSystem, "The supplied argument 'fileSystem' cannot be null!");
        this.state = State.UNINITIALIZED;
        final var config = configProvider.getConfiguration();
        final var blockStreamConfig = config.getConfigData(BlockStreamConfig.class);
        blockFileBufferOuterSizeBytes = ONE_KB_BYTES * blockStreamConfig.blockFileBufferOuterSizeKb();
        blockFileBufferInnerSizeBytes = ONE_KB_BYTES * blockStreamConfig.blockFileBufferInnerSizeKb();
        blockFileBufferGzipSizeBytes = ONE_KB_BYTES * blockStreamConfig.blockFileBufferGzipSizeKb();
        // Compute directory for block files
        final Path blockDir = fileSystem.getPath(blockStreamConfig.blockFileDir());
        nodeScopedBlockDir = blockDir.resolve("block-" + asAccountString(selfNodeAccountIdManager.getSelfNodeAccountId()));
        this.completeFileName = name -> name + COMPLETE_BLOCK_EXTENSION + COMPRESSION_ALGORITHM_EXTENSION;
        this.pendingFileName = name -> name + ".pnd" + COMPRESSION_ALGORITHM_EXTENSION;
    }

    /**
     * The on-disk contents of a pending block that could not get a signature before the network froze.
     * @param items the items in the block
     * @param pendingProof the pending proof for the block
     */
    public record OnDiskPendingBlock(@NonNull List<BlockItem> items, @NonNull PendingProof pendingProof, @NonNull Path proofJsonPath, @NonNull Path contentsPath) {

        public OnDiskPendingBlock {
            requireNonNull(items);
            requireNonNull(pendingProof);
            requireNonNull(proofJsonPath);
            requireNonNull(contentsPath);
        }

        public long number() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Bytes blockHash() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public BlockProof.Builder proofBuilder() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public MerkleSiblingHash[] siblingHashesIfUseful() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static Path blockDirFor(@NonNull final Configuration config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<OnDiskPendingBlock> loadContiguousPendingBlocks(@NonNull final Path blockDirPath, final long followingBlockNumber, final int maxReadDepth, final int maxReadSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Block parseBlock(final byte[] bytes, final int maxReadDepth, final int maxReadSize) throws ParseException {
        // parseStrict shorthand omitted: we also need to validate max depth, requiring the multi-arg overload.
        return Block.PROTOBUF.parse(Bytes.wrap(bytes).toReadableSequentialData(), false, false, maxReadDepth, maxReadSize);
    }

    public static void cleanUpPendingBlock(@NonNull final Path contentsPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void openBlock(final long blockNumber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void writeItem(@NonNull final byte[] bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writePbjItemAndBytes(@NonNull final BlockItem item, @NonNull final Bytes bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writePbjItem(@NonNull BlockItem item) {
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

    /**
     * Get the path for a block file with the block number.
     *
     * @param blockNumber the block number for the block file
     * @return Path to a block file for that block number
     */
    @NonNull
    private Path pathOf(final long blockNumber, @NonNull final UnaryOperator<String> nameFn) {
        return nodeScopedBlockDir.resolve(nameFn.apply(longToFileName(blockNumber)));
    }

    @NonNull
    public static String longToFileName(final long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
