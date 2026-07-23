// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.gui.internal;

import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.awt.BorderLayout;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.swing.JComponent;
import javax.swing.JFrame;
import org.hiero.consensus.gui.internal.hashgraph.HashgraphGui;
import org.hiero.consensus.gui.internal.hashgraph.HashgraphGuiSource;

/**
 * Helper class to open a {@link HashgraphGui} window
 */
public final class HashgraphGuiRunner {

    private HashgraphGuiRunner() {
    }

    public static void runHashgraphGui(@NonNull final HashgraphGuiSource guiSource, @Nullable final JComponent additionalControls) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static class CloseDetector implements WindowListener {

        private final AtomicBoolean isClosed = new AtomicBoolean(false);

        public boolean isClosed() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void windowOpened(final WindowEvent e) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void windowClosing(final WindowEvent e) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void windowClosed(final WindowEvent e) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void windowIconified(final WindowEvent e) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void windowDeiconified(final WindowEvent e) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void windowActivated(final WindowEvent e) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void windowDeactivated(final WindowEvent e) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
