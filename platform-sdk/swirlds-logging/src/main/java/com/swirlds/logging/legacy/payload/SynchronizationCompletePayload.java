// SPDX-License-Identifier: Apache-2.0
package com.swirlds.logging.legacy.payload;

/**
 * This message is logged by the receiving synchronizer when synchronization has completed.
 */
public class SynchronizationCompletePayload extends AbstractLogPayload {

    private double timeInSeconds;

    public SynchronizationCompletePayload() {
    }

    /**
     * @param message
     * 		the human readable message
     */
    public SynchronizationCompletePayload(final String message) {
        super(message);
    }

    public double getTimeInSeconds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SynchronizationCompletePayload setTimeInSeconds(double timeInSeconds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
