// SPDX-License-Identifier: Apache-2.0
package com.hedera.statevalidation.util;

import static com.swirlds.merkledb.files.DataFileCommon.dataLocationToString;
import com.hedera.statevalidation.validator.model.DiskDataItem;
import edu.umd.cs.findbugs.annotations.NonNull;
import org.apache.logging.log4j.Logger;

// Misc log ops
public final class LogUtils {

    private LogUtils() {
    }

    public static void printFileDataLocationError(@NonNull final Logger logger, @NonNull final String message, long dataLocation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void printFileDataLocationError(@NonNull final Logger logger, @NonNull final String message, @NonNull final DiskDataItem diskDataItem) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
