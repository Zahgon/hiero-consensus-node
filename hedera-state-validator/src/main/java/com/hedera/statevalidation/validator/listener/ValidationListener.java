// SPDX-License-Identifier: Apache-2.0
package com.hedera.statevalidation.validator.listener;

import com.hedera.statevalidation.validator.util.ValidationException;
import edu.umd.cs.findbugs.annotations.NonNull;

/**
 * Listener interface for receiving notifications about validation lifecycle events.
 *
 * <p>This interface enables observers to track the progress and outcome of validators
 * during state validation. Listeners are registered with the validation command and
 * receive callbacks at key points in each validator's lifecycle:
 * <ul>
 *     <li>When a validator starts initialization</li>
 *     <li>When a validator successfully completes validation</li>
 *     <li>When a validator fails during initialization or validation</li>
 * </ul>
 *
 * <p><b>Thread Safety:</b> Implementations must be thread-safe as callbacks
 * may be invoked concurrently from multiple processor threads. The validation
 * pipeline processes data items in parallel, and validators may fail at any
 * point during concurrent processing.
 *
 * <p><b>Lifecycle:</b> Listeners are notified in the following order for each validator:
 * <ol>
 *     <li>{@link #onValidationStarted(String)} - Called before validator initialization</li>
 *     <li>Either {@link #onValidationCompleted(String)} on success, or
 *         {@link #onValidationFailed(ValidationException)} on failure</li>
 * </ol>
 *
 * @see ValidationException
 */
public interface ValidationListener {

    default void onValidationStarted(@NonNull String validatorName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void onValidationCompleted(@NonNull String validatorName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void onValidationFailed(@NonNull ValidationException error) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
