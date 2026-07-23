// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.pcli.utility;

import static com.swirlds.base.formatting.TextEffect.BRIGHT_RED;
import static com.swirlds.base.formatting.TextEffect.BRIGHT_WHITE;
import static com.swirlds.base.formatting.TextEffect.BRIGHT_YELLOW;
import static com.swirlds.base.formatting.TextEffect.RED;
import static com.swirlds.base.formatting.TextEffect.YELLOW;
import com.swirlds.base.formatting.TextEffect;

/**
 * ASCII art logo for the platform CLI.
 */
public final class PlatformCliLogo {

    private PlatformCliLogo() {
    }

    /**
     * PCLI logo without ANSI colors.
     */
    public static final String LOGO = """
         .----------------.  .----------------.  .----------------.  .----------------.
        | .--------------. || .--------------. || .--------------. || .--------------. |
        | |   ______     | || |     ______   | || |   _____      | || |     _____    | |
        | |  |_   __ \\   | || |   .' ___  |  | || |  |_   _|     | || |    |_   _|   | |
        | |    | |__) |  | || |  / .'   \\_|  | || |    | |       | || |      | |     | |
        | |    |  ___/   | || |  | |         | || |    | |   _   | || |      | |     | |
        | |   _| |_      | || |  \\ `.___.'\\  | || |   _| |__/ |  | || |     _| |_    | |
        | |  |_____|     | || |   `._____.'  | || |  |________|  | || |    |_____|   | |
        | |              | || |              | || |              | || |              | |
        | '--------------' || '--------------' || '--------------' || '--------------' |
         '----------------'  '----------------'  '----------------'  '----------------'
        """;

    public static String getColorizedLogo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
