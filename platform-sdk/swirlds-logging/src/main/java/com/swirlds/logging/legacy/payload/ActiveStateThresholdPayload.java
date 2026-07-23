// SPDX-License-Identifier: Apache-2.0
package com.swirlds.logging.legacy.payload;

/**
 * This payload is used when the active states in memory exceed one of the configured thresholds.
 */
public class ActiveStateThresholdPayload extends AbstractLogPayload {

    private String thresholdCategory;

    private double currentValue;

    private double maximumAllowable;

    public ActiveStateThresholdPayload() {
    }

    public enum ThresholdCategory {

        /**
         * A limit on the total number of State objects in memory.
         */
        TOTAL_NUMBER_OF_STATES,
        /**
         * A limit on the maximum age of a State in memory.
         */
        MAXIMUM_STATE_AGE
    }

    /**
     * @param message
     * 		a human readable message
     * @param thresholdCategory
     * 		a string describing the threshold that was violated
     * @param currentValue
     * 		the value of the metric that exceeded its threshold
     * @param maximumAllowable
     * 		the value of the threshold that was violated
     */
    public ActiveStateThresholdPayload(final String message, final String thresholdCategory, final double currentValue, final double maximumAllowable) {
        super(message);
        this.thresholdCategory = thresholdCategory;
        this.currentValue = currentValue;
        this.maximumAllowable = maximumAllowable;
    }

    public String getThresholdCategory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setThresholdCategory(final String thresholdCategory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getCurrentValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCurrentValue(final double currentValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getMaximumAllowable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMaximumAllowable(final double maximumAllowable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
