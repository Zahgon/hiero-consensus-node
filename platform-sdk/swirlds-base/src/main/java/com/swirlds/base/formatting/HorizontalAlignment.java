// SPDX-License-Identifier: Apache-2.0
package com.swirlds.base.formatting;

import static com.swirlds.base.formatting.StringFormattingUtils.repeatedChar;
import static com.swirlds.base.formatting.TextEffect.getPrintableTextLength;
import edu.umd.cs.findbugs.annotations.NonNull;

/**
 * This class can be used to align text.
 */
public enum HorizontalAlignment {

    ALIGNED_LEFT, ALIGNED_RIGHT, ALIGNED_CENTER;

    @NonNull
    public String pad(@NonNull final String text, final char padding, final int width, final boolean trailingPadding) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void pad(@NonNull final StringBuilder sb, @NonNull final String text, final char padding, final int width, final boolean trailingPadding) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
