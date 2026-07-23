// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.utils.forensics;

import static com.hedera.node.app.hapi.utils.forensics.RecordParsers.parseV6RecordStreamEntriesIn;
import static java.util.Objects.requireNonNull;
import com.google.common.annotations.VisibleForTesting;
import com.hederahashgraph.api.proto.java.HederaFunctionality;
import com.hederahashgraph.api.proto.java.ResponseCodeEnum;
import com.hederahashgraph.api.proto.java.TransactionRecord;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.function.Predicate;

/**
 * Provides helpers to compare and analyze record streams.
 */
public class OrderedComparison {

    private static final Predicate<RecordStreamEntry> DEFAULT_ENTRY_INCLUSION_TEST = e -> true;

    private static final Predicate<String> DEFAULT_FILENAME_INCLUSION_TEST = filename -> true;

    private OrderedComparison() {
        throw new UnsupportedOperationException("Utility Class");
    }

    public static List<DifferingEntries> findDifferencesBetweenV6(@NonNull final String firstStreamDir, @NonNull final String secondStreamDir, @Nullable final RecordDiffSummarizer recordDiffSummarizer, @Nullable final Predicate<String> maybeInclusionTest, @Nullable final String maybeInclusionDescription) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<DifferingEntries> findDifferencesBetweenV6(@NonNull final List<RecordStreamEntry> firstEntries, @NonNull final List<RecordStreamEntry> secondEntries, @Nullable final RecordDiffSummarizer recordDiffSummarizer, @Nullable final Predicate<RecordStreamEntry> maybeInclusionTest) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    record CompareList(@NonNull List<RecordStreamEntry> firstList, @NonNull List<RecordStreamEntry> secondList) {
    }

    @NonNull
    private static CompareList getCompareList(List<RecordStreamEntry> firstEntries, List<RecordStreamEntry> secondEntries) {
        CompareList ret;
        final List<RecordStreamEntry> firstList = new ArrayList<>();
        final List<RecordStreamEntry> secondList = new ArrayList<>();
        if (secondEntries.isEmpty() || firstEntries.isEmpty()) {
            ret = new CompareList(firstEntries, secondEntries);
        } else {
            int firstIdx = 0;
            int secondIdx = 0;
            while (firstIdx < firstEntries.size() && secondIdx < secondEntries.size()) {
                if (firstEntries.get(firstIdx).consensusTime().equals(secondEntries.get(secondIdx).consensusTime())) {
                    firstList.add(firstEntries.get(firstIdx));
                    secondList.add(secondEntries.get(secondIdx));
                    firstIdx++;
                    secondIdx++;
                } else if (firstEntries.get(firstIdx).consensusTime().isBefore(secondEntries.get(secondIdx).consensusTime())) {
                    firstList.add(firstEntries.get(firstIdx));
                    secondList.add(new RecordStreamEntry(null, null, firstEntries.get(firstIdx).consensusTime()));
                    firstIdx++;
                } else {
                    firstList.add(new RecordStreamEntry(null, null, secondEntries.get(secondIdx).consensusTime()));
                    secondList.add(secondEntries.get(secondIdx));
                    secondIdx++;
                }
            }
            if (firstIdx < firstEntries.size()) {
                // j == secondEntries.size()
                for (int k = firstIdx; k < firstEntries.size(); k++) {
                    firstList.add(firstEntries.get(k));
                    secondList.add(new RecordStreamEntry(null, null, firstEntries.get(k).consensusTime()));
                }
            }
            if (secondIdx < secondEntries.size()) {
                // i == firstEntries.size()
                for (int k = secondIdx; k < secondEntries.size(); k++) {
                    firstList.add(new RecordStreamEntry(null, null, secondEntries.get(k).consensusTime()));
                    secondList.add(secondEntries.get(k));
                }
            }
            ret = new CompareList(firstList, secondList);
        }
        return ret;
    }

    public interface RecordDiffSummarizer extends BiFunction<TransactionRecord, TransactionRecord, String> {
    }

    private static class UnmatchableException extends Exception {

        UnmatchableException(@NonNull final String message) {
            super(message);
        }
    }

    @VisibleForTesting
    static List<DifferingEntries> diff(@NonNull final List<RecordStreamEntry> firstEntries, @NonNull final List<RecordStreamEntry> secondEntries, @Nullable final RecordDiffSummarizer recordDiffSummarizer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Map<HederaFunctionality, Map<ResponseCodeEnum, Integer>> statusHistograms(final List<RecordStreamEntry> entries) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<RecordStreamEntry> filterByFunction(final List<RecordStreamEntry> entries, final HederaFunctionality function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Assuming the given list of entries has a "matchable" entry at the given
     * index, returns that entry. Throws an exception if the entry at the given
     * index is not matchable; i.e., if it has a different consensus time or
     * transaction than the entry at the given index.
     *
     * @param entries a list of entries
     * @param index the index of the entry to match
     * @param entryToMatch the entry to match
     * @return the entry at the given index
     */
    @NonNull
    private static RecordStreamEntry entryWithMatchableRecord(@NonNull final List<RecordStreamEntry> entries, final int index, @NonNull final RecordStreamEntry entryToMatch) throws UnmatchableException {
        final var secondEntry = entries.get(index);
        if (!entryToMatch.consensusTime().equals(secondEntry.consensusTime())) {
            throw new UnmatchableException("Entries at position " + index + " had different consensus times (" + entryToMatch.consensusTime() + " vs " + secondEntry.consensusTime() + ")");
        }
        if (!entryToMatch.submittedTransaction().equals(secondEntry.submittedTransaction())) {
            throw new UnmatchableException("Entries at position " + index + " had different transactions (" + entryToMatch.submittedTransaction() + " vs " + secondEntry.submittedTransaction() + ")");
        }
        return secondEntry;
    }

    private static void appendExtraEntriesFrom(@NonNull final List<RecordStreamEntry> firstEntries, @NonNull final List<RecordStreamEntry> secondEntries, final int minSize, @NonNull final List<DifferingEntries> diffs) {
        final var firstHasExtra = firstEntries.size() > secondEntries.size();
        final var extraEntries = firstHasExtra ? firstEntries.subList(minSize, firstEntries.size()) : secondEntries.subList(minSize, secondEntries.size());
        final var maxSize = Math.max(firstEntries.size(), secondEntries.size());
        for (var i = minSize; i < maxSize; i++) {
            final var summary = firstHasExtra ? "Extra entry at index " + i + " from first stream" : "Extra entry at index " + i + " from second stream";
            final var extraEntry = extraEntries.get(i - minSize);
            diffs.add(new DifferingEntries(firstHasExtra ? extraEntry : null, firstHasExtra ? null : extraEntry, summary));
        }
    }
}
