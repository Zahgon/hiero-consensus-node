// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.blocks.impl.streaming;

import static java.util.Objects.requireNonNull;
import com.hedera.hapi.block.stream.BlockItem;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.time.Instant;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * A "block state" is the collection of items contained with a single block and can be streamed to a block node.
 */
public class BlockState {

    /**
     * The block number associated with this instance.
     */
    private final long blockNumber;

    /**
     * Counter used to assign an index to a block item. Items are assigned a monotonically increasing integer value
     * that is used to look up the item and to get the items ordered.
     */
    private final AtomicInteger itemIndex = new AtomicInteger(-1);

    /**
     * Map that contains all items associated with this block. Each item in the map is specified by an integer key that
     * represents the order in which the item was added to the block.
     */
    private final ConcurrentMap<Integer, BlockItem> blockItems = new ConcurrentHashMap<>();

    /**
     * The timestamp associated with when this block was closed.
     */
    private volatile Instant closedTimestamp;

    /**
     * The timestamp associated with when this block was opened.
     */
    private volatile Instant openedTimestamp;

    /**
     * The size of the block in bytes.
     */
    private long sizeBytes;

    /**
     * The milliseconds from epoch when the block header was sent.
     */
    private Long headerSentMs;

    /**
     * The milliseconds from epoch when the block end was sent.
     */
    private Long blockEndSentMs;

    /**
     * Create a new block state object.
     *
     * @param blockNumber the block number associated with this block
     */
    public BlockState(final long blockNumber) {
        this.blockNumber = blockNumber;
    }

    public void addItem(@Nullable final BlockItem item) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long blockNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isClosed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long sizeBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void closeBlock() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void closeBlock(@NonNull final Instant timestamp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public Instant closedTimestamp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public Instant openedTimestamp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public BlockItem blockItem(final int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int itemCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(final Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOpenedTimestamp(@NonNull final Instant openedInstant) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setHeaderSentMs(final long headerSentMs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBlockEndSentMs(final long blockEndSentMs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public Long getHeaderSentMs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public Long getBlockEndSentMs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
