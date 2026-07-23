// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.workflows.handle.stack;

import static com.hedera.hapi.node.base.HederaFunctionality.ATOMIC_BATCH;
import static com.hedera.hapi.node.base.HederaFunctionality.HOOK_DISPATCH;
import static com.hedera.hapi.node.base.ResponseCodeEnum.NO_SCHEDULING_ALLOWED_AFTER_SCHEDULED_RECURSION;
import static com.hedera.hapi.node.base.ResponseCodeEnum.RECURSIVE_SCHEDULING_LIMIT_REACHED;
import static com.hedera.hapi.node.base.ResponseCodeEnum.REVERTED_SUCCESS;
import static com.hedera.node.app.spi.workflows.HandleContext.TransactionCategory.BATCH_INNER;
import static com.hedera.node.app.spi.workflows.HandleContext.TransactionCategory.CHILD;
import static com.hedera.node.app.spi.workflows.HandleContext.TransactionCategory.NODE;
import static com.hedera.node.app.spi.workflows.HandleContext.TransactionCategory.PRECEDING;
import static com.hedera.node.app.spi.workflows.HandleContext.TransactionCategory.SCHEDULED;
import static com.hedera.node.app.spi.workflows.HandleContext.TransactionCategory.USER;
import static com.hedera.node.app.spi.workflows.record.StreamBuilder.ReversingBehavior.IRREVERSIBLE;
import static com.hedera.node.app.spi.workflows.record.StreamBuilder.ReversingBehavior.REMOVABLE;
import static com.hedera.node.app.spi.workflows.record.StreamBuilder.ReversingBehavior.REVERSIBLE;
import static com.hedera.node.app.spi.workflows.record.StreamBuilder.SignedTxCustomizer.NOOP_SIGNED_TX_CUSTOMIZER;
import static com.hedera.node.app.workflows.handle.stack.savepoints.AbstractSavepoint.SUCCESSES;
import static com.hedera.node.config.types.StreamMode.BLOCKS;
import static com.hedera.node.config.types.StreamMode.RECORDS;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.HederaFunctionality;
import com.hedera.hapi.node.base.TransactionID;
import com.hedera.hapi.node.transaction.ExchangeRateSet;
import com.hedera.node.app.blocks.impl.BlockStreamBuilder;
import com.hedera.node.app.blocks.impl.BoundaryStateChangeListener;
import com.hedera.node.app.blocks.impl.ImmediateStateChangeListener;
import com.hedera.node.app.blocks.impl.PairedStreamBuilder;
import com.hedera.node.app.spi.records.RecordSource;
import com.hedera.node.app.spi.workflows.HandleContext;
import com.hedera.node.app.spi.workflows.HandleContext.TransactionCategory;
import com.hedera.node.app.spi.workflows.HandleException;
import com.hedera.node.app.spi.workflows.record.StreamBuilder;
import com.hedera.node.app.state.ReadonlyStatesWrapper;
import com.hedera.node.app.state.SingleTransactionRecord;
import com.hedera.node.app.state.WrappedState;
import com.hedera.node.app.state.recordcache.BlockRecordSource;
import com.hedera.node.app.state.recordcache.LegacyListRecordSource;
import com.hedera.node.app.workflows.handle.HandleOutput;
import com.hedera.node.app.workflows.handle.record.RecordStreamBuilder;
import com.hedera.node.app.workflows.handle.stack.savepoints.BuilderSinkImpl;
import com.hedera.node.app.workflows.handle.stack.savepoints.FirstChildSavepoint;
import com.hedera.node.app.workflows.handle.stack.savepoints.FirstRootSavepoint;
import com.hedera.node.app.workflows.handle.stack.savepoints.FollowingSavepoint;
import com.hedera.node.config.types.StreamMode;
import com.swirlds.state.State;
import com.swirlds.state.spi.ReadableStates;
import com.swirlds.state.spi.WritableStates;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.time.Instant;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import org.hiero.base.crypto.Hash;

/**
 * A stack of savepoints scoped to a dispatch. Each savepoint captures the state of the {@link State} at the time
 * the savepoint was created and all the changes made to the state from the time savepoint was created, along with all
 * the stream builders created in the savepoint.
 */
public class SavepointStackImpl implements HandleContext.SavepointStack, State {

    private final State state;

    private final Deque<Savepoint> stack = new ArrayDeque<>();

    private final Map<String, WritableStatesStack> writableStatesMap = new HashMap<>();

    /**
     * The stream builder for the transaction whose dispatch created this stack.
     */
    private final StreamBuilder baseBuilder;

    // For the root stack of a user dispatch, the final sink of all created stream builders; otherwise null,
    // because child stacks flush their builders into the savepoint at the top of their parent stack
    @Nullable
    private final BuilderSink builderSink;

    @Nullable
    private final ImmediateStateChangeListener immediateStateChangeListener;

    @Nullable
    private final BoundaryStateChangeListener boundaryStateChangeListener;

    private final StreamMode streamMode;

    private int numPresetIds;

    private int noncesToSkipPerPresetId;

    private boolean presetIdsAllowed;

    public static SavepointStackImpl newRootStack(@NonNull final State state, final int maxBuildersBeforeUser, final int maxBuildersAfterUser, @NonNull final BoundaryStateChangeListener boundaryStateChangeListener, @NonNull final ImmediateStateChangeListener immediateStateChangeListener, @NonNull final StreamMode streamMode, final int maxSerializedTraceDataBytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SavepointStackImpl newChildStack(@NonNull final SavepointStackImpl root, @NonNull final StreamBuilder.ReversingBehavior reversingBehavior, @NonNull final TransactionCategory category, @NonNull final StreamBuilder.SignedTxCustomizer customizer, @NonNull final StreamMode streamMode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Constructs a new root {@link SavepointStackImpl} with the given root state.
     *
     * @param state                         the state
     * @param maxBuildersBeforeUser         the maximum number of preceding builders to create
     * @param maxBuildersAfterUser          the maximum number of following builders to create
     * @param boundaryStateChangeListener   the listener for the round state changes
     * @param immediateStateChangeListener  the listener for the key-value state changes
     * @param streamMode                    the stream mode
     */
    private SavepointStackImpl(@NonNull final State state, final int maxBuildersBeforeUser, final int maxBuildersAfterUser, @NonNull final BoundaryStateChangeListener boundaryStateChangeListener, @NonNull final ImmediateStateChangeListener immediateStateChangeListener, @NonNull final StreamMode streamMode, final int maxSerializedTraceDataBytes) {
        this.state = requireNonNull(state);
        this.immediateStateChangeListener = requireNonNull(immediateStateChangeListener);
        this.boundaryStateChangeListener = requireNonNull(boundaryStateChangeListener);
        this.streamMode = requireNonNull(streamMode);
        builderSink = new BuilderSinkImpl(maxBuildersBeforeUser, maxBuildersAfterUser + 1);
        presetIdsAllowed = true;
        noncesToSkipPerPresetId = maxBuildersBeforeUser + maxBuildersAfterUser;
        setupFirstSavepoint(USER);
        baseBuilder = createRootBaseBuilder(maxSerializedTraceDataBytes);
    }

    /**
     * Constructs a new child {@link SavepointStackImpl} with the given parent stack and the provided
     * characteristics of the dispatch.
     *
     * @param parent            the parent stack
     * @param reversingBehavior the reversing behavior of the dispatch
     * @param category          the category of the dispatch
     * @param customizer        the record customizer for the dispatch
     * @param streamMode        the stream mode
     */
    private SavepointStackImpl(@NonNull final SavepointStackImpl parent, @NonNull final StreamBuilder.ReversingBehavior reversingBehavior, @NonNull final TransactionCategory category, @NonNull final StreamBuilder.SignedTxCustomizer customizer, @NonNull final StreamMode streamMode) {
        requireNonNull(reversingBehavior);
        requireNonNull(customizer);
        requireNonNull(category);
        this.streamMode = requireNonNull(streamMode);
        this.state = requireNonNull(parent);
        this.builderSink = null;
        this.immediateStateChangeListener = null;
        this.boundaryStateChangeListener = null;
        setupFirstSavepoint(category);
        baseBuilder = peek().createBuilder(reversingBehavior, category, customizer, streamMode, true);
        presetIdsAllowed = false;
    }

    @Override
    public void createSavepoint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void commit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void rollback() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int depth() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void commitFullStack() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void commitTransaction(@NonNull final StreamBuilder builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void rollbackFullStack() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean permitsStakingRewards() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public ReadableStates rootStates(@NonNull final String serviceName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public ReadableStates getReadableStates(@NonNull String serviceName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public WritableStates getWritableStates(@NonNull final String serviceName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public <T extends StreamBuilder> T getBaseBuilder(@NonNull Class<T> recordBuilderClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public <T> T addChildRecordBuilder(@NonNull Class<T> recordBuilderClass, @NonNull final HederaFunctionality functionality) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public <T> T addRemovableChildRecordBuilder(@NonNull Class<T> recordBuilderClass, @NonNull final HederaFunctionality functionality) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> T castBuilder(@NonNull final StreamBuilder builder, @NonNull final Class<T> builderClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean rootHasPrecedingCapacity() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasNonBaseStreamBuilder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> void forEachNonBaseBuilder(@NonNull final Class<T> builderClass, @NonNull final Consumer<T> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TransactionID nextPresetTxnId(final boolean isLastAllowed) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TransactionCategory txnCategory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StreamBuilder createRemovableChildBuilder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StreamBuilder createReversibleChildBuilder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StreamBuilder createIrreversiblePrecedingBuilder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Savepoint peek() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HandleOutput buildHandleOutput(@NonNull final Instant consensusTime, @NonNull final ExchangeRateSet exchangeRates) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HandleOutput buildHandleOutput(@NonNull final Instant consensusTime, @NonNull final ExchangeRateSet exchangeRates, @Nullable final Long blockNumber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void setupFirstSavepoint(@NonNull final TransactionCategory category) {
        if (state instanceof SavepointStackImpl parent) {
            stack.push(new FirstChildSavepoint(new WrappedState(state), parent.peek(), category));
        } else {
            stack.push(new FirstRootSavepoint(new WrappedState(state), requireNonNull(builderSink)));
        }
    }

    private StreamBuilder createRootBaseBuilder(final int maxSerializedTraceDataBytes) {
        final var builder = switch(streamMode) {
            case RECORDS ->
                new RecordStreamBuilder(REVERSIBLE, NOOP_SIGNED_TX_CUSTOMIZER, USER, maxSerializedTraceDataBytes);
            case BLOCKS ->
                new BlockStreamBuilder(REVERSIBLE, NOOP_SIGNED_TX_CUSTOMIZER, USER, maxSerializedTraceDataBytes);
            case BOTH ->
                new PairedStreamBuilder(REVERSIBLE, NOOP_SIGNED_TX_CUSTOMIZER, USER, maxSerializedTraceDataBytes);
        };
        peek().addFollowingOrThrow(builder);
        return builder;
    }

    @Override
    public void setHash(Hash hash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
