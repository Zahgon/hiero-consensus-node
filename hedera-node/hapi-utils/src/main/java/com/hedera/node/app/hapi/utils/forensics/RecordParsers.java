// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.utils.forensics;

import static com.hedera.node.app.hapi.utils.CommonUtils.timestampToInstant;
import static com.hedera.node.app.hapi.utils.exports.recordstreaming.RecordStreamingUtils.readMaybeCompressedRecordStreamFile;
import com.hedera.node.app.hapi.utils.exports.recordstreaming.RecordStreamingUtils;
import com.hedera.services.stream.proto.TransactionSidecarRecord;
import java.io.IOException;
import java.nio.file.Path;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Predicate;

/**
 * Provides a helper to parse the <i>.rcd.gz</i> files in a directory into a list of {@link
 * RecordStreamEntry} objects.
 *
 * <p><b>NOTE:</b> This class is only for offline analysis and debugging; it is not used at node
 * runtime.
 */
public class RecordParsers {

    private RecordParsers() {
        throw new UnsupportedOperationException("Utility Class");
    }

    @SuppressWarnings("java:S3655")
    public static List<RecordStreamEntry> parseV6RecordStreamEntriesIn(final String streamDir) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<RecordStreamEntry> parseV6RecordStreamEntriesIn(final String streamDir, final Predicate<String> inclusionTest) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("java:S3655")
    public static Map<Instant, List<TransactionSidecarRecord>> parseV6SidecarRecordsByConsTimeIn(final String streamDir) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void visitWithSidecars(final List<RecordStreamEntry> entries, final Map<Instant, List<TransactionSidecarRecord>> sidecarRecords, final BiConsumer<RecordStreamEntry, List<TransactionSidecarRecord>> observer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
