// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.utils.blocks;

import static com.hedera.node.app.hapi.utils.CommonPbjConverters.MAX_PBJ_RECORD_SIZE;
import static com.hedera.node.app.hapi.utils.exports.recordstreaming.RecordStreamingUtils.SIDECAR_ONLY_TOKEN;
import static com.hedera.pbj.runtime.Codec.DEFAULT_MAX_DEPTH;
import static java.util.Comparator.comparing;
import com.hedera.hapi.block.stream.Block;
import com.hedera.hapi.block.stream.BlockItem;
import com.hedera.hapi.block.stream.output.MapChangeKey;
import com.hedera.hapi.block.stream.output.MapDeleteChange;
import com.hedera.hapi.block.stream.output.MapUpdateChange;
import com.hedera.hapi.block.stream.output.SingletonUpdateChange;
import com.hedera.hapi.block.stream.output.StateChange;
import com.hedera.hapi.block.stream.output.StateChanges;
import com.hedera.pbj.runtime.ParseException;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.io.File;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.zip.GZIPInputStream;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Central utility for accessing blocks.
 */
public enum BlockStreamAccess {

    BLOCK_STREAM_ACCESS;

    private static final Logger log = LogManager.getLogger(BlockStreamAccess.class);

    public List<Block> readBlocks(@NonNull final Path path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Block> readBlocksIgnoringMarkers(@NonNull final Path path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Stream<Block> readBlocks(@NonNull final Path path, boolean checkForMarkerFiles) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Set<Long> getAllMarkerFileNumbers(@NonNull final Path path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public static <V> V computeSingletonValueFromUpdates(@NonNull final List<Block> blocks, @NonNull final Function<SingletonUpdateChange, V> extractFn, final int stateId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <K, V> Map<K, V> computeMapFromUpdates(@NonNull final List<Block> blocks, @NonNull final Function<MapChangeKey, K> deleteFn, @NonNull final Function<MapUpdateChange, Map.Entry<K, V>> updateFn, final int stateId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block blockFrom(@NonNull final Path path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Stream<StateChange> stateChangesForState(@NonNull final List<Block> blocks, final int stateId) {
        return blocks.stream().flatMap(block -> block.items().stream().filter(BlockItem::hasStateChanges).flatMap(item -> item.stateChangesOrThrow().stateChanges().stream()).filter(change -> change.stateId() == stateId));
    }

    private static List<Path> orderedBlocksFrom(@NonNull final Path path, boolean checkForMarkerFiles) throws IOException {
        try (final var stream = Files.walk(path)) {
            return stream.filter(p -> isBlockFile(p, checkForMarkerFiles)).sorted(comparing(BlockStreamAccess::extractBlockNumber)).toList();
        }
    }

    public static boolean isBlockFile(@NonNull final Path path, boolean checkForMarkerFiles) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long extractBlockNumber(@NonNull final Path path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isBlockFile(@NonNull final File file) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long extractBlockNumber(@NonNull final String fileName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Extracts the number from the given marker file.
     *
     * @param path the file name
     * @return the block number, or -1 if it cannot be extracted
     */
    private static long extractMarkerFileNumber(@NonNull final Path path) {
        final var fileName = path.getFileName().toString();
        if (!fileName.endsWith(".mf")) {
            return -1;
        }
        try {
            int i = fileName.indexOf(".mf");
            return Long.parseLong(fileName.substring(0, i));
        } catch (Exception ignore) {
        }
        return -1;
    }

    public static boolean isBlockMarkerFile(@NonNull final File file) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
