// SPDX-License-Identifier: Apache-2.0
package com.swirlds.component.framework.model.internal.analysis;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Manages the styles in a mermaid flowchart.
 */
public class MermaidStyleManager {

    private final Map<String, String> /* full style string */
    /* style name */
    styleToStyleName = new HashMap<>();

    private final Map<String, String> /* style name */
    /* full style string */
    styleNameToStyle = new HashMap<>();

    private final Map<String, List<String>> /* style name */
    /* classes with style */
    styleNameToClasses = new HashMap<>();

    public void registerStyle(@NonNull final String name, @NonNull final String style) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Generate a name for a style.
     *
     * @param style the style string
     * @return the name that should be used for a style
     */
    @NonNull
    private String generateShortStyleName(@NonNull final String style) {
        return "s" + styleToStyleName.size();
    }

    public void render(@NonNull final StringBuilder sb) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
