// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.blocks.schemas;

import static com.hedera.hapi.util.HapiUtils.SEMANTIC_VERSION_COMPARATOR;
import static com.hedera.node.app.blocks.BlockStreamManager.HASH_OF_ZERO;
import static com.hedera.node.app.blocks.impl.BlockImplUtils.appendHash;
import static com.hedera.node.app.blocks.impl.streaming.FileBlockItemWriter.blockDirFor;
import static com.hedera.node.app.blocks.schemas.V0560BlockStreamSchema.BLOCK_STREAM_INFO_STATE_ID;
import static com.hedera.node.app.records.impl.BlockRecordInfoUtils.HASH_SIZE;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.SemanticVersion;
import com.hedera.hapi.node.state.blockrecords.BlockInfo;
import com.hedera.hapi.node.state.blockrecords.RunningHashes;
import com.hedera.hapi.node.state.blockstream.BlockStreamInfo;
import com.hedera.node.config.data.BlockStreamConfig;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.swirlds.state.lifecycle.MigrationContext;
import com.swirlds.state.lifecycle.Schema;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Schema that executes the block stream cutover during migration. Reads the final record-stream
 * {@link BlockInfo} and {@link RunningHashes} from shared values (populated by
 * {@code V0560BlockRecordSchema}), reshapes them into the block stream format, and overwrites
 * the {@link BlockStreamInfo} singleton in state.
 */
public class V0740BlockStreamSchema extends Schema<SemanticVersion> {

    private static final Logger log = LogManager.getLogger(V0740BlockStreamSchema.class);

    private static final String SHARED_BLOCK_RECORD_INFO = "SHARED_BLOCK_RECORD_INFO";

    private static final String SHARED_RUNNING_HASHES = "SHARED_RUNNING_HASHES";

    private static final SemanticVersion VERSION = SemanticVersion.newBuilder().major(0).minor(74).patch(0).build();

    private final Runnable previewStreamOverwrittenMarker;

    /**
     * @param previewStreamOverwrittenMarker called when the preview block stream info has been overwritten
     *                                       with cutover data, with the express purpose of marking
     *                                       {@code BlockInfo.previewStreamOverwritten} as true.
     */
    public V0740BlockStreamSchema(@NonNull final Runnable previewStreamOverwrittenMarker) {
        super(VERSION, SEMANTIC_VERSION_COMPARATOR);
        this.previewStreamOverwrittenMarker = requireNonNull(previewStreamOverwrittenMarker);
    }

    @Override
    public void restart(@NonNull final MigrationContext<SemanticVersion> ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
