// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hints.impl;

import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.state.hints.PreprocessingVote;
import com.hedera.hapi.services.auxiliary.hints.CrsPublicationTransactionBody;
import com.hedera.node.app.hints.ReadableHintsStore;
import com.hedera.node.app.hints.WritableHintsStore;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.time.Instant;
import java.util.OptionalInt;

/**
 * A {@link HintsController} that does nothing; the right implementation if a {@link HintsControllerImpl} cannot
 * be constructed. (For example, because the current roster does have strictly greater than 2/3 weight in the
 * candidate roster.)
 */
public class InertHintsController implements HintsController {

    private final long constructionId;

    public InertHintsController(final long constructionId) {
        this.constructionId = constructionId;
    }

    @Override
    public long constructionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isStillInProgress() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasNumParties(final int numParties) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void advanceConstruction(@NonNull final Instant now, @NonNull final WritableHintsStore hintsStore, final boolean isActive) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void advanceCrsWork(@NonNull final Instant now, @NonNull final WritableHintsStore hintsStore, final boolean currentPlatformStatus) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public OptionalInt partyIdOf(final long nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addHintsKeyPublication(@NonNull final ReadableHintsStore.HintsKeyPublication publication, final Bytes crs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean addPreprocessingVote(final long nodeId, @NonNull final PreprocessingVote vote, @NonNull final WritableHintsStore hintsStore) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void cancelPendingWork() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addCrsPublication(@NonNull final CrsPublicationTransactionBody publication, @NonNull final Instant consensusTime, @NonNull final WritableHintsStore hintsStore, final long creatorId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void verifyCrsUpdate(@NonNull final CrsPublicationTransactionBody publication, @NonNull final ReadableHintsStore hintsStore, final long creatorId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
