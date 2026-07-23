// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.history.impl;

import static com.hedera.hapi.util.HapiUtils.asInstant;
import static com.hedera.node.app.history.ReadableHistoryStore.WrapsMessagePublication.allFromHistory;
import static com.hedera.node.app.history.schemas.V071HistorySchema.ACTIVE_PROOF_CONSTRUCTION_STATE_ID;
import static com.hedera.node.app.history.schemas.V071HistorySchema.LEDGER_ID_STATE_ID;
import static com.hedera.node.app.history.schemas.V071HistorySchema.NEXT_PROOF_CONSTRUCTION_STATE_ID;
import static com.hedera.node.app.history.schemas.V071HistorySchema.PROOF_KEY_SETS_STATE_ID;
import static com.hedera.node.app.history.schemas.V071HistorySchema.PROOF_VOTES_STATE_ID;
import static com.hedera.node.app.history.schemas.V071HistorySchema.WRAPS_MESSAGE_HISTORIES_STATE_ID;
import static com.hedera.node.app.history.schemas.V0730HistorySchema.WRAPS_PROVING_KEY_HASH_STATE_ID;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.state.history.ConstructionNodeId;
import com.hedera.hapi.node.state.history.HistoryProofConstruction;
import com.hedera.hapi.node.state.history.HistoryProofVote;
import com.hedera.hapi.node.state.history.ProofKeySet;
import com.hedera.hapi.node.state.history.WrapsMessageHistory;
import com.hedera.hapi.node.state.primitives.ProtoBytes;
import com.hedera.hapi.platform.state.NodeId;
import com.hedera.node.app.history.ReadableHistoryStore;
import com.hedera.node.app.service.roster.impl.ActiveRosters;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.swirlds.state.spi.ReadableKVState;
import com.swirlds.state.spi.ReadableSingletonState;
import com.swirlds.state.spi.ReadableStates;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Default implementation of {@link ReadableHistoryStore}.
 */
public class ReadableHistoryStoreImpl implements ReadableHistoryStore {

    private final ReadableSingletonState<ProtoBytes> ledgerId;

    private final ReadableSingletonState<ProtoBytes> expectedWrapsProvingKeyHash;

    private final ReadableSingletonState<HistoryProofConstruction> nextConstruction;

    private final ReadableSingletonState<HistoryProofConstruction> activeConstruction;

    private final ReadableKVState<NodeId, ProofKeySet> proofKeySets;

    private final ReadableKVState<ConstructionNodeId, HistoryProofVote> votes;

    private final ReadableKVState<ConstructionNodeId, WrapsMessageHistory> wrapsMessageHistories;

    public ReadableHistoryStoreImpl(@NonNull final ReadableStates states) {
        requireNonNull(states);
        this.ledgerId = states.getSingleton(LEDGER_ID_STATE_ID);
        this.expectedWrapsProvingKeyHash = states.getSingleton(WRAPS_PROVING_KEY_HASH_STATE_ID);
        this.nextConstruction = states.getSingleton(NEXT_PROOF_CONSTRUCTION_STATE_ID);
        this.activeConstruction = states.getSingleton(ACTIVE_PROOF_CONSTRUCTION_STATE_ID);
        this.proofKeySets = states.get(PROOF_KEY_SETS_STATE_ID);
        this.votes = states.get(PROOF_VOTES_STATE_ID);
        this.wrapsMessageHistories = states.get(WRAPS_MESSAGE_HISTORIES_STATE_ID);
    }

    @Override
    @Nullable
    public Bytes getLedgerId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public Bytes getWrapsProvingKeyHash() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public HistoryProofConstruction getActiveConstruction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public HistoryProofConstruction getNextConstruction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public HistoryProofConstruction getConstructionOrThrow(final long constructionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public HistoryProofConstruction getConstructionFor(@NonNull final ActiveRosters activeRosters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public Map<Long, HistoryProofVote> getVotes(final long constructionId, @NonNull final Set<Long> nodeIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public List<ProofKeyPublication> getProofKeyPublications(@NonNull final Set<Long> nodeIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public List<WrapsMessagePublication> getWrapsMessagePublications(final long constructionId, @NonNull final Set<Long> nodeIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean constructionIsFor(@NonNull final HistoryProofConstruction construction, @NonNull final ActiveRosters activeRosters) {
        return activeRosters.sourceRosterHash().equals(construction.sourceRosterHash()) && activeRosters.targetRosterHash().equals(construction.targetRosterHash());
    }
}
