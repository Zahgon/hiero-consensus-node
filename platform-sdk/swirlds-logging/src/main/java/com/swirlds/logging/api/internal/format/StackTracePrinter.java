// SPDX-License-Identifier: Apache-2.0
package com.swirlds.logging.api.internal.format;

import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.io.IOException;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

/**
 * This class is responsible for printing stack traces of exceptions to a specified Appendable object. It includes
 * functionality to avoid printing circular references and to handle cases where certain parts of the trace have already
 * been printed. It also includes emergency logging for null references.
 */
public class StackTracePrinter {

    private static final int MAX_STACK_TRACE_DEPTH = -1;

    public static final String LINE_SEPARATOR = System.lineSeparator();

    public static void print(@NonNull final StringBuilder writer, @Nullable final Throwable throwable) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
