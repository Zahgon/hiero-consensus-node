// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.history.impl;

import static com.hedera.node.app.history.HistoryService.isCompleted;
import static com.hedera.node.app.history.schemas.V071HistorySchema.ACTIVE_PROOF_CONSTRUCTION_STATE_ID;
import static com.hedera.node.app.history.schemas.V071HistorySchema.LEDGER_ID_STATE_ID;
import static com.hedera.node.app.history.schemas.V071HistorySchema.NEXT_PROOF_CONSTRUCTION_STATE_ID;
import static com.hedera.node.app.history.schemas.V0730HistorySchema.WRAPS_PROVING_KEY_HASH_STATE_ID;
import static java.util.Objects.requireNonNull;
import com.google.common.annotations.VisibleForTesting;
import com.hedera.hapi.node.state.hints.HintsConstruction;
import com.hedera.hapi.node.state.history.ChainOfTrustProof;
import com.hedera.hapi.node.state.history.HistoryProof;
import com.hedera.hapi.node.state.history.HistoryProofConstruction;
import com.hedera.hapi.node.state.primitives.ProtoBytes;
import com.hedera.node.app.history.HistoryLibrary;
import com.hedera.node.app.history.HistoryService;
import com.hedera.node.app.history.WritableHistoryStore;
import com.hedera.node.app.history.handlers.HistoryHandlers;
import com.hedera.node.app.history.schemas.V071HistorySchema;
import com.hedera.node.app.history.schemas.V0730HistorySchema;
import com.hedera.node.app.service.roster.impl.ActiveRosters;
import com.hedera.node.app.spi.AppContext;
import com.hedera.node.config.data.TssConfig;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.swirlds.config.api.Configuration;
import com.swirlds.metrics.api.Metrics;
import com.swirlds.state.lifecycle.SchemaRegistry;
import com.swirlds.state.spi.WritableStates;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.time.Instant;
import java.util.SortedMap;
import java.util.concurrent.Executor;

/**
 * Default implementation of the {@link HistoryService}.
 */
public class HistoryServiceImpl implements HistoryService {

    private final HistoryServiceComponent component;

    /**
     * If not null, the proof of the history ending at the current roster.
     */
    @Nullable
    private HistoryProof historyProof;

    @Nullable
    private OnProofFinished cb;

    public HistoryServiceImpl(@NonNull final Metrics metrics, @NonNull final Executor executor, @NonNull final AppContext appContext, @NonNull final HistoryLibrary library) {
        this.component = DaggerHistoryServiceComponent.factory().create(library, appContext, executor, metrics, this);
    }

    @VisibleForTesting
    public HistoryServiceImpl(@NonNull final HistoryServiceComponent component) {
        this.component = requireNonNull(component);
    }

    @Override
    public HistoryHandlers handlers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Bytes historyProofVerificationKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void reconcile(@NonNull final ActiveRosters activeRosters, @Nullable final Bytes metadata, @NonNull final WritableHistoryStore historyStore, @NonNull final Instant now, @NonNull final TssConfig tssConfig, final boolean isActive, @Nullable final HintsConstruction activeHintsConstruction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onFinishedConstruction(@Nullable final OnProofFinished cb) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onFinished(@NonNull final WritableHistoryStore historyStore, @NonNull final HistoryProofConstruction construction, @NonNull final SortedMap<Long, Long> targetNodeWeights) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setLatestHistoryProof(@NonNull final HistoryProof historyProof) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isReady() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public ChainOfTrustProof getCurrentChainOfTrustProof(@NonNull final Bytes metadata) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void registerSchemas(@NonNull final SchemaRegistry registry) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean doGenesisSetup(@NonNull final WritableStates writableStates, @NonNull final Configuration configuration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
