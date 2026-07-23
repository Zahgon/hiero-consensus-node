// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hints.impl;

import static com.hedera.hapi.node.state.hints.CRSStage.COMPLETED;
import static com.hedera.hapi.node.state.hints.CRSStage.GATHERING_CONTRIBUTIONS;
import static com.hedera.node.app.hints.schemas.V059HintsSchema.ACTIVE_HINTS_CONSTRUCTION_STATE_ID;
import static com.hedera.node.app.hints.schemas.V059HintsSchema.NEXT_HINTS_CONSTRUCTION_STATE_ID;
import static com.hedera.node.app.hints.schemas.V060HintsSchema.CRS_STATE_STATE_ID;
import static java.util.Objects.requireNonNull;
import com.google.common.annotations.VisibleForTesting;
import com.hedera.cryptography.hints.HintsLibraryBridge;
import com.hedera.hapi.node.state.hints.CRSState;
import com.hedera.hapi.node.state.hints.HintsConstruction;
import com.hedera.hapi.node.state.roster.Roster;
import com.hedera.node.app.hints.HintsLibrary;
import com.hedera.node.app.hints.HintsService;
import com.hedera.node.app.hints.WritableHintsStore;
import com.hedera.node.app.hints.handlers.HintsHandlers;
import com.hedera.node.app.hints.schemas.V059HintsSchema;
import com.hedera.node.app.hints.schemas.V060HintsSchema;
import com.hedera.node.app.hints.schemas.V073HintsSchema;
import com.hedera.node.app.service.roster.impl.ActiveRosters;
import com.hedera.node.app.spi.AppContext;
import com.hedera.node.app.spi.info.NetworkInfo;
import com.hedera.node.app.tss.TssSubmissions;
import com.hedera.node.config.data.TssConfig;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.swirlds.config.api.Configuration;
import com.swirlds.metrics.api.Metrics;
import com.swirlds.state.lifecycle.SchemaRegistry;
import com.swirlds.state.spi.WritableStates;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.time.Duration;
import java.time.Instant;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.Executor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Default implementation of the {@link HintsService}.
 */
public class HintsServiceImpl implements HintsService, OnHintsFinished {

    private static final Logger logger = LogManager.getLogger(HintsServiceImpl.class);

    private final HintsServiceComponent component;

    private final HintsLibrary library;

    @Nullable
    private OnHintsFinished cb;

    public HintsServiceImpl(@NonNull final Metrics metrics, @NonNull final Executor executor, @NonNull final AppContext appContext, @NonNull final HintsLibrary library, @NonNull final Duration blockPeriod, @NonNull final RsaContext rsaContext, @NonNull final ConcurrentMap<Bytes, BlockHashSigning> rsaSignings) {
        this.library = requireNonNull(library);
        // Fully qualified for benefit of javadoc
        this.component = com.hedera.node.app.hints.impl.DaggerHintsServiceComponent.factory().create(library, appContext, executor, metrics, blockPeriod, this, rsaContext, rsaSignings);
    }

    @VisibleForTesting
    HintsServiceImpl(@NonNull final HintsServiceComponent component, @NonNull final HintsLibrary library) {
        this.component = requireNonNull(component);
        this.library = requireNonNull(library);
    }

    @Override
    public void onFinishedConstruction(@Nullable final OnHintsFinished cb) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void accept(@NonNull final WritableHintsStore hintsStore, @NonNull final HintsConstruction construction, @NonNull final HintsContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isReady() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Bytes verificationKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public SigningResult sign(@NonNull final Bytes blockHash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public TssSubmissions submissions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public HintsConstruction activeConstruction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void handoff(@NonNull final WritableHintsStore hintsStore, @NonNull final Roster previousRoster, @NonNull final Roster adoptedRoster, @NonNull final Bytes adoptedRosterHash, final boolean forceHandoff) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void reconcile(@NonNull final ActiveRosters activeRosters, @NonNull final WritableHintsStore hintsStore, @NonNull final Instant now, @NonNull final TssConfig tssConfig, final boolean isActive) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void executeCrsWork(@NonNull final WritableHintsStore hintsStore, @NonNull final Instant now, final boolean isActive, @NonNull final NetworkInfo networkInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public Bytes activeVerificationKeyOrThrow() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HintsHandlers handlers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void registerSchemas(@NonNull final SchemaRegistry registry) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean doGenesisSetup(@NonNull final WritableStates writableStates, @NonNull final Configuration configuration, final int networkSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void stop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates the initial CRS state for the given number of parties.
     * @param initialCrsParties the number of parties in the initial CRS scheme
     * @return the initial CRS state
     */
    private CRSState initialCrsState(final short initialCrsParties) {
        final var initialCrs = library.newCrs(initialCrsParties);
        return CRSState.newBuilder().stage(GATHERING_CONTRIBUTIONS).nextContributingNodeId(0L).crs(initialCrs).build();
    }
}
