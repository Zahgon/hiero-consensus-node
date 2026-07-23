// SPDX-License-Identifier: Apache-2.0
package com.hedera.statevalidation.validator.listener;

import com.hedera.statevalidation.validator.util.ValidationException;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * A {@link ValidationListener} implementation that logs validation lifecycle events
 * and tracks overall validation failure status.
 */
public class ValidationExecutionListener implements ValidationListener {

    private static final Logger log = LogManager.getLogger(ValidationExecutionListener.class);

    /**
     * Keyed by validator name, value is the validation exception encountered
     */
    private final Map<String, ValidationException> failedValidations = new ConcurrentHashMap<>();

    @Override
    public void onValidationStarted(@NonNull final String validatorName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onValidationCompleted(@NonNull final String validatorName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onValidationFailed(@NonNull final ValidationException error) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isFailed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Collection<ValidationException> getFailedValidations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
