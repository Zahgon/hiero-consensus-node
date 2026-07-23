// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.health.entropy;

import static com.swirlds.base.formatting.StringFormattingUtils.addLine;
import static com.swirlds.platform.health.OSHealthCheckUtils.reportHeader;
import com.swirlds.platform.health.OSHealthCheckConfig;
import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * Utility class that performs OS entropy checks and writes the report to a {@link StringBuilder}.
 */
public final class OSEntropyChecker {

    private OSEntropyChecker() {
    }

    public static boolean performEntropyChecks(final StringBuilder sb, final OSHealthCheckConfig osHealthCheckConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean performEntropyChecks(final StringBuilder sb, final OSHealthCheckConfig osHealthCheckConfig, final Iterable<EntropySource> entropySources) {
        boolean allPassed = true;
        for (final EntropySource entropySource : entropySources) {
            allPassed &= performEntropyCheck(sb, osHealthCheckConfig, entropySource);
        }
        return allPassed;
    }

    private static boolean performEntropyCheck(final StringBuilder sb, final OSHealthCheckConfig osHealthConfig, final EntropySource entropySource) {
        final long maxGenNanos = TimeUnit.MILLISECONDS.toNanos(osHealthConfig.maxRandomNumberGenerationMillis());
        try {
            final OSEntropyCheck.Report entropyReport = OSEntropyCheck.execute(osHealthConfig.entropyTimeoutMillis(), entropySource);
            return appendReport(sb, entropyReport, maxGenNanos);
        } catch (final InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Thread interrupted while performing OS entropy check", e);
        }
    }

    /**
     * Append the results of the entropy check report to the string builder.
     *
     * @param sb
     * 		the string builder to append to
     * @param entropyReport
     * 		the entropy check report
     * @param maxGenNanos
     * 		the maximum number of nanos the check may take before it is considered failed
     * @return {@code true} if the check passed, {@code false} otherwise
     */
    private static boolean appendReport(final StringBuilder sb, final OSEntropyCheck.Report entropyReport, final long maxGenNanos) {
        if (!entropyReport.success()) {
            reportHeader(sb, OSEntropyCheck.Report.name(), false);
            addLine(sb, "OS entropy check timed out.");
            return false;
        } else if (entropyReport.elapsedNanos() > maxGenNanos) {
            reportHeader(sb, OSEntropyCheck.Report.name(), false);
            addLine(sb, String.format("OS random number generation (first call, not an average) is too slow. " + "Maximum nanos allowed: %d, Took: %d", maxGenNanos, entropyReport.elapsedNanos()));
            return false;
        } else {
            reportHeader(sb, OSEntropyCheck.Report.name(), true);
            addLine(sb, entropyReport.toString());
            return true;
        }
    }
}
