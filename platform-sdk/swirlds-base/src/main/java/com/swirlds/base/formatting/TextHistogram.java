// SPDX-License-Identifier: Apache-2.0
package com.swirlds.base.formatting;

import static com.swirlds.base.formatting.StringFormattingUtils.commaSeparatedNumber;
import static com.swirlds.base.formatting.TextEffect.BRIGHT_RED;
import static com.swirlds.base.formatting.TextEffect.BRIGHT_YELLOW;
import static com.swirlds.base.formatting.TextEffect.GRAY;
import com.swirlds.base.units.DataUnit;
import com.swirlds.base.units.Unit;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;

/**
 * This class is capable of drawing histograms using text.
 *
 * @param <T>
 * 		the type of the data being plotted
 */
public class TextHistogram<T> {

    private static final int DEFAULT_HISTOGRAM_WIDTH = 32;

    private static final String HISTOGRAM_CHARACTER = "*";

    private boolean colorEnabled = true;

    private boolean showValues = true;

    private int width = DEFAULT_HISTOGRAM_WIDTH;

    private Function<T, Object> timestampExtractor;

    private final Function<T, Long> valueExtractor;

    private Unit<?> valueUnit;

    private final List<T> data;

    /**
     * Create a new text histogram.
     *
     * @param data
     * 		the data to plot
     */
    public TextHistogram(@NonNull final List<T> data, @NonNull final Function<T, Long> valueExtractor) {
        Objects.requireNonNull(data, "data must not be null");
        Objects.requireNonNull(valueExtractor, "valueExtractor must not be null");
        this.data = data;
        this.valueExtractor = valueExtractor;
    }

    public TextHistogram<T> setColorEnabled(final boolean colorEnabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TextHistogram<T> setShowValues(final boolean showValues) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TextHistogram<T> setValueUnit(final Unit<?> valueUnit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TextHistogram<T> setWidth(final int width) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TextHistogram<T> setTimestampExtractor(final Function<T, Object> timestampExtractor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String render() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void render(final StringBuilder sb) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
