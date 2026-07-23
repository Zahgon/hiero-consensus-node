// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.gui.internal.components;

import javax.swing.JScrollPane;

/**
 * A JScrollPane containing the given UpdatableJPanel.
 *
 * @author Leemon
 */
public class ScrollableJPanel extends JScrollPane {

    private static final long serialVersionUID = 1L;

    private final PrePaintableJPanel contents;

    /**
     * Wrap the given panel in scroll bars, and remember it so that calls to prePaint() can be passed on to it.
     */
    public ScrollableJPanel(PrePaintableJPanel contents) {
        super(contents);
        this.contents = contents;
        contents.setVisible(true);
    }

    public void prePaint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PrePaintableJPanel getContents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
