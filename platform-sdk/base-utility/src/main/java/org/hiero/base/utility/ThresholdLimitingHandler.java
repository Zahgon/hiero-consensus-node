// SPDX-License-Identifier: Apache-2.0
package org.hiero.base.utility;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import java.util.function.Function;

/**
 * Provides a simple reusable thresholding mechanism to effectively apply rate limiting on arbitrary events. This
 * implementation groups the events by {@code Strings} that are extracted from the supplied elements.
 *
 * @param <E>
 * 		the type of element to be rate limited
 */
public class ThresholdLimitingHandler<E> {

    /**
     * the threshold at which to begin suppression
     */
    private final long threshold;

    /**
     * the function that extract the key from a given element
     */
    private final Function<E, String> keyExtractor;

    /**
     * the state of each threshold counter for each element type
     */
    private final Map<String, Long> state;

    /**
     * Constructor that initializes the underlying threshold.
     *
     * The {@code keyExtractor} groups the events by the underlying {@link Class} of the supplied elements.
     *
     * @param threshold
     * 		the threshold at which events are discarded
     */
    public ThresholdLimitingHandler(final long threshold) {
        this(threshold, ThresholdLimitingHandler::resolveElementClass);
    }

    /**
     * Constructor that initializes the underlying threshold.
     *
     * @param threshold
     * 		the threshold at which events are discarded
     * @param keyExtractor
     * 		function that extracts the key
     */
    public ThresholdLimitingHandler(final long threshold, final Function<E, String> keyExtractor) {
        this.threshold = threshold;
        this.keyExtractor = keyExtractor;
        this.state = new ConcurrentHashMap<>();
    }

    public void handle(final E element, final Consumer<E> callback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getCurrentThreshold(final E element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void reset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void reset(final E element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static <E> String resolveElementClass(final E element) {
        @SuppressWarnings("unchecked")
        final Class<E> elClass = (element != null) ? (Class<E>) element.getClass() : null;
        return "" + elClass;
    }
}
