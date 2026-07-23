// SPDX-License-Identifier: Apache-2.0
package com.swirlds.config.processor;

import static com.swirlds.config.processor.MarkdownSyntax.NEWLINE;
import static com.swirlds.config.processor.MarkdownSyntax.asCode;
import com.swirlds.config.api.ConfigProperty;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Objects;
import java.util.Optional;

/**
 * Utilities for generating documentation based on a given {@link ConfigDataRecordDefinition}.
 * Its methods should be accessed statically, and it should not be instantiated.
 */
public class DocumentationFactory {

    /**
     * Prevents instantiation.
     */
    private DocumentationFactory() {
    }

    public static void doWork(@NonNull final ConfigDataRecordDefinition configDataRecordDefinition, @NonNull final Path configDocumentationFile) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
