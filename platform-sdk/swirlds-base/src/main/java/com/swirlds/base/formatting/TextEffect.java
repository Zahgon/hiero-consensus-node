// SPDX-License-Identifier: Apache-2.0
package com.swirlds.base.formatting;

import java.util.List;

/**
 * A utility for ANSI Text effects (e.g. color, underlines). <img src="TextEffect-Colors.png" alt="TextEffect">
 */
public enum TextEffect {

    RESET(0),
    BOLD(1),
    ITALIC(3),
    UNDERLINE(4),
    CROSSED_OUT(9),
    RED(31),
    GREEN(32),
    YELLOW(33),
    BLUE(34),
    PURPLE(35),
    CYAN(36),
    WHITE(37),
    GRAY(90),
    BRIGHT_RED(91),
    BRIGHT_GREEN(92),
    BRIGHT_YELLOW(93),
    BRIGHT_BLUE(94),
    BRIGHT_PURPLE(95),
    BRIGHT_CYAN(96),
    BRIGHT_WHITE(97);

    private static boolean textEffectsEnabled = false;

    public static void setTextEffectsEnabled(final boolean textEffectsEnabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean areTextEffectsEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final String FORMAT_ESCAPE = "\u001B[";

    private static final String FORMAT_SEPARATOR = ";";

    private static final String FORMAT_END = "m";

    private final int code;

    TextEffect(final int code) {
        this.code = code;
    }

    public int getCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String apply(final String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void apply(final StringBuilder sb, final String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Generate the ANSI escape sequence for zero or more text effects.
     */
    private static void generateEscapeSequence(final StringBuilder sb, TextEffect... effects) {
        if (effects == null || effects.length == 0) {
            return;
        }
        sb.append(FORMAT_ESCAPE);
        for (int index = 0; index < effects.length; index++) {
            sb.append(effects[index].getCode());
            if (index < effects.length - 1) {
                sb.append(FORMAT_SEPARATOR);
            }
        }
        sb.append(FORMAT_END);
    }

    /**
     * Generate the ANSI escape sequence for zero or more text effects.
     */
    private static void generateEscapeSequence(final StringBuilder sb, List<TextEffect> effects) {
        if (effects == null || effects.isEmpty()) {
            return;
        }
        sb.append(FORMAT_ESCAPE);
        for (int index = 0; index < effects.size(); index++) {
            sb.append(effects.get(index).getCode());
            if (index < effects.size() - 1) {
                sb.append(FORMAT_SEPARATOR);
            }
        }
        sb.append(FORMAT_END);
    }

    public static String applyEffects(final String text, final TextEffect... effects) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void applyEffects(final StringBuilder sb, final String text, final TextEffect... effects) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String applyEffects(final String text, final List<TextEffect> effects) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void applyEffects(final StringBuilder sb, final String text, final List<TextEffect> effects) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int getPrintableTextLength(final String formattedString) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
