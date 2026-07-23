// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.workflows.handle.stack.savepoints;

import static com.hedera.hapi.node.base.ResponseCodeEnum.MAX_CHILD_RECORDS_EXCEEDED;
import static java.util.Objects.requireNonNull;
import com.hedera.node.app.spi.workflows.HandleException;
import com.hedera.node.app.spi.workflows.record.StreamBuilder;
import com.hedera.node.app.workflows.handle.stack.BuilderSink;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/**
 * The {@link BuilderSinkImpl} supports accumulating stream item builders that are either preceding or
 * following an implicit "base builder". It supports traversing and coalescing its builders.
 * Client code is free to designate any builder as the base builder; this class is agnostic about
 * the base builder's identity.
 */
public class BuilderSinkImpl implements BuilderSink {

    protected final List<StreamBuilder> precedingBuilders = new ArrayList<>();

    protected final List<StreamBuilder> followingBuilders = new ArrayList<>();

    private final int maxPreceding;

    private final int maxFollowing;

    private final int maxTotal;

    /**
     * Constructs a {@link BuilderSinkImpl} with the given maximum number of preceding and following builders.
     * Only the {@link com.hedera.node.app.workflows.handle.stack.savepoints.FirstRootSavepoint} should use this
     * constructor, since other savepoints are limited by just a total capacity that doesn't discriminate
     * between preceding and following builders.
     * @param maxPreceding the maximum number of preceding builders
     * @param maxFollowing the maximum number of following builders
     */
    public BuilderSinkImpl(final int maxPreceding, final int maxFollowing) {
        this.maxPreceding = maxPreceding;
        this.maxFollowing = maxFollowing;
        this.maxTotal = maxPreceding == Integer.MAX_VALUE ? Integer.MAX_VALUE : maxPreceding + maxFollowing;
    }

    /**
     * Constructs a {@link BuilderSinkImpl} with the given maximum number of total builders that can be constructed
     * in the savepoint. Used for any savepoint other than the first root savepoint.
     * @param maxTotal the maximum number of total builders
     */
    public BuilderSinkImpl(final int maxTotal) {
        this.maxPreceding = maxTotal;
        this.maxFollowing = maxTotal;
        this.maxTotal = maxTotal;
    }

    @Override
    public List<StreamBuilder> allBuilders() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasBuilderOtherThan(@NonNull final StreamBuilder baseBuilder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> void forEachOtherBuilder(@NonNull final Consumer<T> consumer, @NonNull final Class<T> builderType, @NonNull final StreamBuilder baseBuilder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void flushInOrder(@NonNull final BuilderSink parentSink) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void flushPreceding(@NonNull final BuilderSink parentSink) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void flushFollowing(@NonNull final BuilderSink parentSink) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addPrecedingOrThrow(@NonNull final StreamBuilder builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addFollowingOrThrow(@NonNull final StreamBuilder builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int precedingCapacity() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int numPreceding() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int followingCapacity() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private int numBuilders() {
        return precedingBuilders.size() + followingBuilders.size();
    }
}
