// SPDX-License-Identifier: Apache-2.0
package com.hedera.statevalidation.report;

import com.hedera.statevalidation.validator.util.ValidationException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Collection;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Helper class to write validation errors into text file.
 */
public final class ErrorsFileReport {

    private static final Logger log = LogManager.getLogger(ErrorsFileReport.class);

    private static final String REPORT_FILE = "validation_errors.txt";

    private ErrorsFileReport() {
    }

    public static void writeErrorsToFile(final Collection<ValidationException> exceptions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
