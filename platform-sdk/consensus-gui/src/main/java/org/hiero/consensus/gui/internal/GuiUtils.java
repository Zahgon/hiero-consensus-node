// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.gui.internal;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.GraphicsEnvironment;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Rectangle;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.WindowConstants;
import javax.swing.text.DefaultCaret;
import org.hiero.consensus.gui.internal.components.PrePaintableJPanel;
import org.hiero.consensus.gui.internal.components.ScrollableJPanel;

/**
 * Miscellaneous GUI utility methods.
 */
public final class GuiUtils {

    private static final boolean IS_WINDOWS = System.getProperty("os.name").toLowerCase().contains("win");

    private GuiUtils() {
    }

    public static String wrap(final int len, final String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JTextArea newJTextArea(final String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Rectangle winRect(final int winCount, final int winNum) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static WindowAdapter stopper() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ScrollableJPanel makeScrollableJPanel(PrePaintableJPanel comp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JPanel createPairPanel(final JPanel controls, final JPanel picture) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JFrame createBasicWindow(final String name, final Rectangle winRect, final boolean visible) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Console createBasicConsole(final String name, final Rectangle winRect, final boolean visible) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
