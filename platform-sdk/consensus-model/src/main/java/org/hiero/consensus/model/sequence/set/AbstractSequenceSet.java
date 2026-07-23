// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.model.sequence.set;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.ToLongFunction;
import org.hiero.consensus.model.sequence.map.SequenceMap;

/**
 * Boilerplate implementation for {@link SequenceSet}.
 *
 * @param <T> the type of the element contained within this set
 */
public abstract class AbstractSequenceSet<T> implements SequenceSet<T> {

    /**
     * Used to implement the set.
     */
    private final SequenceMap<T, Boolean> map;

    /**
     * Create a new abstract sequence set.
     *
     * @param lowestAllowedSequenceNumber the initial lowest permitted sequence in the set
     * @param sequenceNumberCapacity      the number of sequence numbers permitted to exist in this data structure. E.g.
     *                                    if the lowest allowed sequence number is 100 and the capacity is 10, then
     *                                    values with a sequence number between 100 and 109 (inclusive) will be allowed,
     *                                    and any value with a sequence number outside that range will be rejected.
     * @param allowExpansion              if true, then instead of rejecting elements with a sequence number higher than
     *                                    the allowed by the current capacity, increase capacity and then insert the
     *                                    element.
     * @param getSequenceNumberFromEntry  given an entry, extract the sequence number
     */
    protected AbstractSequenceSet(final long lowestAllowedSequenceNumber, final int sequenceNumberCapacity, final boolean allowExpansion, @NonNull final ToLongFunction<T> getSequenceNumberFromEntry) {
        Objects.requireNonNull(getSequenceNumberFromEntry);
        map = buildMap(lowestAllowedSequenceNumber, sequenceNumberCapacity, allowExpansion, getSequenceNumberFromEntry);
    }

    /**
     * Build a map that is used to implement the set.
     *
     * @param lowestAllowedSequenceNumber the initial lowest permitted sequence in the set
     * @param sequenceNumberCapacity      the number of sequence numbers permitted to exist in this data structure. E.g.
     *                                    if the lowest allowed sequence number is 100 and the capacity is 10, then
     *                                    values with a sequence number between 100 and 109 (inclusive) will be allowed,
     *                                    and any value with a sequence number outside that range will be rejected.
     * @param allowExpansion              if true, then instead of rejecting elements with a sequence number higher than
     *                                    the allowed by the current capacity, increase capacity and then insert the
     *                                    element.
     * @param getSequenceNumberFromEntry  given an entry, extract the sequence number
     * @return a sequence map
     */
    @NonNull
    protected abstract SequenceMap<T, Boolean> buildMap(final long lowestAllowedSequenceNumber, final int sequenceNumberCapacity, final boolean allowExpansion, @NonNull final ToLongFunction<T> getSequenceNumberFromEntry);

    @Override
    public boolean add(@NonNull final T element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean remove(@NonNull final T element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean contains(final T element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void removeSequenceNumber(final long sequenceNumber, final Consumer<T> removedElementHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<T> getEntriesWithSequenceNumber(final long sequenceNumber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void shiftWindow(final long lowestAllowedSequenceNumber, final Consumer<T> removedElementHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getSequenceNumberCapacity() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getFirstSequenceNumberInWindow() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getLastSequenceNumberInWindow() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
