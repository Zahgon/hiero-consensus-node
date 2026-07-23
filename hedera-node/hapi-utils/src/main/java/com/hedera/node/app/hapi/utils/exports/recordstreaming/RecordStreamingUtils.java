// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.utils.exports.recordstreaming;

import static java.util.Comparator.comparing;
import com.hedera.node.app.hapi.utils.exports.FileCompressionUtils;
import com.hedera.services.stream.proto.RecordStreamFile;
import com.hedera.services.stream.proto.SidecarFile;
import com.hedera.services.stream.proto.SignatureFile;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import org.apache.commons.lang3.tuple.Pair;

/**
 * Minimal utility to read record stream files and their corresponding signature files.
 */
public class RecordStreamingUtils {

    // A token that we can use to distinguish sidecar files with names like,
    //   2022-12-05T14_23_46.192841556Z_01.rcd.gz
    // from record stream files whose names do *not* include a _XX index
    // like _01, _02, etc.
    public static final String SIDECAR_ONLY_TOKEN = "Z_";

    public static final String V6_FILE_EXT = ".rcd";

    public static final String V6_GZ_FILE_EXT = ".rcd.gz";

    private RecordStreamingUtils() {
    }

    public static Pair<Integer, Optional<RecordStreamFile>> readMaybeCompressedRecordStreamFile(@NonNull final Path authorizedDir, @NonNull final String loc) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Pair<Integer, Optional<RecordStreamFile>> readUncompressedRecordStreamFile(final String fileLoc) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Pair<Integer, Optional<RecordStreamFile>> readRecordStreamFile(@NonNull final Path authorizedDir, @NonNull final String fileLoc) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Pair<Integer, Optional<SignatureFile>> readSignatureFile(final String fileLoc) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SidecarFile readMaybeCompressedSidecarFile(@NonNull final Path authorizedDir, final String loc) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SidecarFile readUncompressedSidecarFile(final String fileLoc) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SidecarFile readSidecarFile(@NonNull final Path authorizedDir, final String fileLoc) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Instant parseRecordFileConsensusTime(final String recordFile) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Pair<Instant, Integer> parseSidecarFileConsensusTimeAndSequenceNo(final String sidecarFile) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Instant parseInstantFrom(final String recordOrSidecarFile, final int start, final int end) {
        return Instant.parse(recordOrSidecarFile.substring(start, end).replace("_", ":"));
    }

    @SuppressWarnings("java:S2095")
    public static List<String> filteredFilesFrom(final String streamDir, final Predicate<String> criteria, final Comparator<String> order) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<String> orderedRecordFilesFrom(final String streamDir, @NonNull final Predicate<String> inclusionTest) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<String> orderedSidecarFilesFrom(final String streamDir) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isRecordFile(final String file) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isSidecarMarkerFile(final String file) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isSidecarFile(final String file) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean isRelevant(final String file) {
        return file.endsWith(V6_FILE_EXT) || file.endsWith(V6_GZ_FILE_EXT);
    }

    public static int compareSidecarFiles(final String lhs, final String rhs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static final Comparator<String> SIDECAR_FILE_COMPARATOR = comparing(RecordStreamingUtils::parseSidecarFileConsensusTimeAndSequenceNo);
}
