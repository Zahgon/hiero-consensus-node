// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.state;

import com.swirlds.common.context.PlatformContext;
import com.swirlds.config.api.Configuration;
import com.swirlds.platform.state.snapshot.SavedStateMetadata;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import org.hiero.base.file.FileUtils;
import org.hiero.consensus.model.event.PlatformEvent;
import org.hiero.consensus.pces.config.PcesConfig;
import org.hiero.consensus.pces.impl.common.CommonPcesWriter;
import org.hiero.consensus.pces.impl.common.PcesFileManager;
import org.hiero.consensus.pces.impl.common.PcesFileReader;
import org.hiero.consensus.pces.impl.common.PcesFileTracker;
import org.hiero.consensus.pces.impl.common.PcesMultiFileIterator;

public final class SavedStateUtils {

    /**
     * The temporary directory to move PCES files to while there are being filtered out
     */
    private static final String PCES_TEMPORARY_DIR = "pces-tmp";

    private SavedStateUtils() {
        // prevent instantiation
    }

    public static int prepareStateForTransplant(@NonNull final Path statePath, @NonNull final PlatformContext platformContext) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
