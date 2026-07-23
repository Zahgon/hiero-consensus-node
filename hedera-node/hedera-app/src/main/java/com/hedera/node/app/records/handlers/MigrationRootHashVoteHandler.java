// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.records.handlers;

import static com.hedera.node.app.hapi.utils.CommonUtils.sha384DigestOrThrow;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.block.internal.WrappedRecordFileBlockHashes;
import com.hedera.hapi.node.state.roster.RosterEntry;
import com.hedera.hapi.platform.state.NodeId;
import com.hedera.hapi.services.auxiliary.blockrecords.MigrationRootHashVoteTransactionBody;
import com.hedera.node.app.blocks.impl.IncrementalStreamingHasher;
import com.hedera.node.app.records.BlockRecordManager;
import com.hedera.node.app.records.WritableBlockRecordStore;
import com.hedera.node.app.records.impl.BlockRecordManagerImpl;
import com.hedera.node.app.spi.workflows.HandleContext;
import com.hedera.node.app.spi.workflows.HandleException;
import com.hedera.node.app.spi.workflows.PreCheckException;
import com.hedera.node.app.spi.workflows.PreHandleContext;
import com.hedera.node.app.spi.workflows.PureChecksContext;
import com.hedera.node.app.spi.workflows.TransactionHandler;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.HashMap;
import java.util.Optional;
import java.util.stream.Collectors;
import javax.inject.Inject;
import javax.inject.Singleton;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.consensus.roster.ReadableRosterStore;

/**
 * Handles node votes for wrapped-record migration root-hash agreement.
 */
@Singleton
public class MigrationRootHashVoteHandler implements TransactionHandler {

    private static final Logger log = LogManager.getLogger(MigrationRootHashVoteHandler.class);

    private final BlockRecordManager blockRecordManager;

    @Inject
    public MigrationRootHashVoteHandler(@Nullable final BlockRecordManager blockRecordManager) {
        this.blockRecordManager = blockRecordManager;
    }

    @Override
    public void pureChecks(@NonNull final PureChecksContext context) throws PreCheckException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void preHandle(@NonNull final PreHandleContext context) throws PreCheckException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void handle(@NonNull final HandleContext context) throws HandleException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
