// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.workflows.handle.record;

import static com.hedera.node.app.spi.workflows.HandleContext.TransactionCategory.SCHEDULED;
import static com.hedera.node.app.workflows.handle.stack.SavepointStackImpl.castBuilder;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.HederaFunctionality;
import com.hedera.node.app.service.entityid.WritableEntityIdStore;
import com.hedera.node.app.service.token.ReadableStakingInfoStore;
import com.hedera.node.app.service.token.TokenService;
import com.hedera.node.app.service.token.records.FinalizeContext;
import com.hedera.node.app.service.token.records.TokenContext;
import com.hedera.node.app.spi.store.ReadableStoreFactory;
import com.hedera.node.app.spi.workflows.record.StreamBuilder;
import com.hedera.node.app.store.ReadableStoreFactoryImpl;
import com.hedera.node.app.store.WritableStoreFactory;
import com.hedera.node.app.workflows.handle.stack.SavepointStackImpl;
import com.swirlds.config.api.Configuration;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.time.Instant;
import java.util.Set;
import java.util.function.Consumer;

public class TokenContextImpl implements TokenContext, FinalizeContext {

    private final Configuration configuration;

    private final ReadableStoreFactory readableStoreFactory;

    private final WritableStoreFactory writableStoreFactory;

    private final Instant consensusTime;

    private final SavepointStackImpl stack;

    public TokenContextImpl(@NonNull final Configuration configuration, @NonNull final SavepointStackImpl stack, @NonNull final Instant consensusTime, @NonNull final WritableEntityIdStore writableEntityIdStore) {
        this.stack = stack;
        requireNonNull(stack, "stack must not be null");
        this.configuration = requireNonNull(configuration, "configuration must not be null");
        this.readableStoreFactory = new ReadableStoreFactoryImpl(stack);
        this.writableStoreFactory = new WritableStoreFactory(stack, TokenService.NAME, writableEntityIdStore);
        this.consensusTime = requireNonNull(consensusTime, "consensusTime must not be null");
    }

    @NonNull
    @Override
    public Instant consensusTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public Configuration configuration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public <T> T readableStore(@NonNull Class<T> storeInterface) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public <T> T writableStore(@NonNull Class<T> storeInterface) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public <T extends StreamBuilder> T userTransactionRecordBuilder(@NonNull Class<T> recordBuilderClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasChildOrPrecedingRecords() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> void forEachChildRecord(@NonNull Class<T> recordBuilderClass, @NonNull Consumer<T> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public <T extends StreamBuilder> T addPrecedingChildRecordBuilder(@NonNull final Class<T> recordBuilderClass, @NonNull final HederaFunctionality functionality) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isScheduleDispatch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<Long> knownNodeIds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
