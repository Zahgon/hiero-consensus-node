// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.io;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.IOException;
import java.nio.file.Path;
import org.hiero.base.file.FileUtils;

/**
 * A simple implementation of a recycle bin that deletes files permanently immediately.
 */
public class SimpleRecycleBin implements RecycleBin {

    @Override
    public void recycle(@NonNull final Path path) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void start() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void stop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
