// SPDX-License-Identifier: Apache-2.0
package com.swirlds.logging.io;

import static com.swirlds.logging.api.extensions.handler.LogHandler.PROPERTY_HANDLER;
import com.swirlds.config.api.Configuration;
import com.swirlds.logging.utils.ConfigUtils;
import com.swirlds.logging.utils.FileUtils;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Path;
import java.util.Objects;

/**
 * A factory for {@link OutputStream} instances based on {@link Configuration} values.
 */
public class OutputStreamFactory {

    private static final String FILE_NAME_PROPERTY = ".file";

    private static final String APPEND_PROPERTY = ".append";

    private static final String SIZE_PROPERTY = ".file-rolling.maxFileSize";

    private static final String MAX_ROLLOVER = ".file-rolling.maxFiles";

    private static final String DEFAULT_FILE_NAME = "swirlds-log.log";

    private static final int DEFAULT_MAX_ROLLOVER_FILES = 1;

    private static final int BUFFER_CAPACITY = 8192 * 8;

    private static final class InstanceHolder {

        private static final OutputStreamFactory INSTANCE = new OutputStreamFactory();
    }

    public static OutputStreamFactory getInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public OutputStream outputStream(@NonNull final Configuration configuration, @NonNull final String handlerName) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public OutputStream bufferedOutputStream(@NonNull final Configuration configuration, @NonNull final String handlerName) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
