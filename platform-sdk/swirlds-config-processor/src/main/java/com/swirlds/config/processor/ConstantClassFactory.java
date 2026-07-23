// SPDX-License-Identifier: Apache-2.0
package com.swirlds.config.processor;

import com.squareup.javapoet.FieldSpec;
import com.squareup.javapoet.JavaFile;
import com.squareup.javapoet.TypeSpec;
import com.swirlds.config.api.ConfigProperty;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.IOException;
import java.io.Writer;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;
import javax.lang.model.element.Modifier;
import javax.tools.JavaFileObject;

/**
 * Utilities for creating constant class files from {@link ConfigDataRecordDefinition} instances.
 * Its methods should be accessed statically, and it should not be instantiated.
 */
public final class ConstantClassFactory {

    /**
     * Property name of:
     * {@link ConfigProperty#defaultValue()}
     */
    public static final String DEFAULT_VALUE = "defaultValue";

    /**
     * private constructor to prevent instantiation
     */
    private ConstantClassFactory() {
    }

    public static void doWork(@NonNull final ConfigDataRecordDefinition configDataRecordDefinition, @NonNull final JavaFileObject constantsSourceFile) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static String toConstantName(@NonNull final String propertyName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
