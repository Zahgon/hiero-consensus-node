// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hints.impl;

import static com.hedera.hapi.util.HapiUtils.asInstant;
import static com.hedera.node.app.hints.schemas.V059HintsSchema.ACTIVE_HINTS_CONSTRUCTION_STATE_ID;
import static com.hedera.node.app.hints.schemas.V059HintsSchema.HINTS_KEY_SETS_STATE_ID;
import static com.hedera.node.app.hints.schemas.V059HintsSchema.NEXT_HINTS_CONSTRUCTION_STATE_ID;
import static com.hedera.node.app.hints.schemas.V059HintsSchema.PREPROCESSING_VOTES_STATE_ID;
import static com.hedera.node.app.hints.schemas.V060HintsSchema.CRS_PUBLICATIONS_STATE_ID;
import static com.hedera.node.app.hints.schemas.V060HintsSchema.CRS_STATE_STATE_ID;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.state.hints.CRSState;
import com.hedera.hapi.node.state.hints.HintsConstruction;
import com.hedera.hapi.node.state.hints.HintsKeySet;
import com.hedera.hapi.node.state.hints.HintsPartyId;
import com.hedera.hapi.node.state.hints.PreprocessingVote;
import com.hedera.hapi.node.state.hints.PreprocessingVoteId;
import com.hedera.hapi.platform.state.NodeId;
import com.hedera.hapi.services.auxiliary.hints.CrsPublicationTransactionBody;
import com.hedera.node.app.hints.ReadableHintsStore;
import com.hedera.node.app.service.entityid.ReadableEntityIdStore;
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
 * Provides read access to the {@link HintsConstruction} and {@link PreprocessingVote} instances in state.
 */
public class ReadableHintsStoreImpl implements ReadableHintsStore {

    private final ReadableKVState<HintsPartyId, HintsKeySet> hintsKeys;

    private final ReadableSingletonState<HintsConstruction> nextConstruction;

    private final ReadableSingletonState<HintsConstruction> activeConstruction;

    private final ReadableKVState<PreprocessingVoteId, PreprocessingVote> votes;

    private final ReadableSingletonState<CRSState> crs;

    private final ReadableKVState<NodeId, CrsPublicationTransactionBody> crsPublications;

    private final ReadableEntityIdStore readableEntityIdStore;

    public ReadableHintsStoreImpl(@NonNull final ReadableStates states, final ReadableEntityIdStore readableEntityIdStore) {
        requireNonNull(states);
        this.hintsKeys = states.get(HINTS_KEY_SETS_STATE_ID);
        this.nextConstruction = states.getSingleton(NEXT_HINTS_CONSTRUCTION_STATE_ID);
        this.activeConstruction = states.getSingleton(ACTIVE_HINTS_CONSTRUCTION_STATE_ID);
        this.votes = states.get(PREPROCESSING_VOTES_STATE_ID);
        this.crs = states.getSingleton(CRS_STATE_STATE_ID);
        this.crsPublications = states.get(CRS_PUBLICATIONS_STATE_ID);
        this.readableEntityIdStore = requireNonNull(readableEntityIdStore);
    }

    @Override
    @Nullable
    public Bytes getActiveVerificationKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public HintsConstruction getActiveConstruction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public HintsConstruction getNextConstruction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public HintsConstruction getConstructionFor(@NonNull final ActiveRosters activeRosters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public Map<Long, PreprocessingVote> getVotes(final long constructionId, @NonNull final Set<Long> nodeIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public List<HintsKeyPublication> getHintsKeyPublications(@NonNull final Set<Long> nodeIds, final int numParties) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public CRSState getCrsState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<CrsPublicationTransactionBody> getCrsPublications() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<Long, CrsPublicationTransactionBody> getOrderedCrsPublications(@NonNull final Set<Long> nodeIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean constructionIsFor(@NonNull final HintsConstruction construction, @NonNull final ActiveRosters activeRosters) {
        return activeRosters.sourceRosterHash().equals(construction.sourceRosterHash()) && activeRosters.targetRosterHash().equals(construction.targetRosterHash());
    }
}
