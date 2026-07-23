// SPDX-License-Identifier: Apache-2.0
package com.swirlds.merkledb.files;

import static com.swirlds.base.formatting.HorizontalAlignment.ALIGNED_RIGHT;
import static com.swirlds.base.units.UnitConstants.GIBIBYTES_TO_BYTES;
import static com.swirlds.base.units.UnitConstants.KIBIBYTES_TO_BYTES;
import static com.swirlds.base.units.UnitConstants.MEBIBYTES_TO_BYTES;
import static com.swirlds.logging.legacy.LogMarker.EXCEPTION;
import static com.swirlds.logging.legacy.LogMarker.MERKLE_DB;
import static java.util.stream.Collectors.joining;
import com.hedera.pbj.runtime.FieldDefinition;
import com.hedera.pbj.runtime.FieldType;
import com.swirlds.merkledb.KeyRange;
import com.swirlds.merkledb.collections.IndexedObject;
import com.swirlds.merkledb.collections.LongList;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentMap;
import java.util.stream.Collectors;
import java.util.stream.LongStream;
import java.util.stream.Stream;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Common static content for data files. As much as possible is package protected but some is used
 * outside.
 */
public final class DataFileCommon {

    private static final Logger logger = LogManager.getLogger(DataFileCommon.class);

    /**
     * The inverse of the minimum decimal value to be reflected in rounding (that is, 0.01).
     */
    private static final int ROUNDING_SCALE_FACTOR = 100;

    /**
     * Size of right-justified field to use when printing indexes.
     */
    private static final int PRINTED_INDEX_FIELD_WIDTH = 10;

    /**
     * Nominal value to indicate a non-existent data location. This was carefully crafted to be 0 so
     * that a new long array of data location pointers will be initialized to be all non-existent.
     */
    public static final long NON_EXISTENT_DATA_LOCATION = 0;

    /**
     * The data item byte offset is packed into lower 40 bits and file index upper 24 bits. This
     * allows for 16 million files 1 trillion bytes of data. So at one file per minute we have 30
     * years of 1Tb files.
     */
    /* FUTURE WORK - https://github.com/swirlds/swirlds-platform/issues/3927 */
    private static final int DATA_ITEM_OFFSET_BITS = 40;

    /**
     * The maximum size a data file can be, 1Tb with DATA_ITEM_OFFSET_BITS = 40
     */
    private static final long MAX_ADDRESSABLE_DATA_FILE_SIZE_BYTES = 1L << DATA_ITEM_OFFSET_BITS;

    /**
     * Bit mask to remove file index from data location long
     */
    private static final long ITEM_OFFSET_MASK = MAX_ADDRESSABLE_DATA_FILE_SIZE_BYTES - 1;

    /**
     * Date formatter for dates used in data file names
     */
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss-SSS").withZone(ZoneId.of("Z"));

    /**
     * Extension to use for Merkle DB data files in protobuf format
     */
    public static final String FILE_EXTENSION = ".pbj";

    /**
     * System page size used in calculations, could be read from system but for linux we are pretty
     * safe assuming 4k
     */
    public static final int PAGE_SIZE = 4096;

    // Data file protobuf fields
    public static final FieldDefinition FIELD_DATAFILE_METADATA = new FieldDefinition("metadata", FieldType.MESSAGE, false, false, false, 1);

    public static final FieldDefinition FIELD_DATAFILE_ITEMS = new FieldDefinition("items", FieldType.MESSAGE, true, true, false, 11);

    private DataFileCommon() {
        throw new IllegalStateException("Utility class; should not be instantiated.");
    }

    static Path createDataFilePath(final String filePrefix, final Path dataFileDir, final int index, final Instant creationInstant, final int compactionLevel, final String extension) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long dataLocation(final int fileIndex, final long byteOffset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String dataLocationToString(final long dataLocation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int fileIndexFromDataLocation(final long dataLocation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static long byteOffsetFromDataLocation(final long dataLocation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean isFullyWrittenDataFile(final String filePrefix, final Path path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <D> void printDataLinkValidation(final String storeName, final LongList index, final Set<Integer> newFileIndexes, final List<DataFileReader> fileList, final KeyRange validKeyRange) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long getSizeOfFilesByPath(final Iterable<Path> filePaths) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long getSizeOfFiles(final Iterable<? extends DataFileReader> fileReaders) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String formatSizeBytes(final long numOfBytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String formatLargeDenomBytes(final long numOfBytes) {
        if (numOfBytes > GIBIBYTES_TO_BYTES) {
            final double numOfGb = numOfBytes / (double) GIBIBYTES_TO_BYTES;
            return roundTwoDecimals(numOfGb) + " GB";
        } else if (numOfBytes > MEBIBYTES_TO_BYTES) {
            final double numOfMb = numOfBytes / (double) MEBIBYTES_TO_BYTES;
            return roundTwoDecimals(numOfMb) + " MB";
        } else {
            final double numOfKb = numOfBytes / (double) KIBIBYTES_TO_BYTES;
            return roundTwoDecimals(numOfKb) + " KB";
        }
    }

    public static double roundTwoDecimals(final double d) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void logCompactStats(final String storeName, final double tookMillis, final Collection<? extends DataFileReader> filesToMerge, final long filesToMergeSize, final List<Path> mergedFiles, int targetCompactionLevel, final DataFileCollection fileCollection) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void deleteDirectoryAndContents(final Path dir) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
