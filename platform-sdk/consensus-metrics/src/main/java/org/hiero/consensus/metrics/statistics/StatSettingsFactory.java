// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.metrics.statistics;

/**
 * This object is used to configure general statistics settings.
 */
public final class StatSettingsFactory {

    private static StatSettings settings;

    private StatSettingsFactory() {
    }

    public static synchronized void configure(StatSettings settings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static synchronized StatSettings get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get default statistic settings. Useful for testing.
     */
    private static StatSettings getDefaultSettings() {
        return new StatSettings() {

            @Override
            public int getBufferSize() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public double getRecentSeconds() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public double getSkipSeconds() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        };
    }
}
