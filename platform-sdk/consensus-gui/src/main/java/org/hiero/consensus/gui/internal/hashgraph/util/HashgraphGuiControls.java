// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.gui.internal.hashgraph.util;

import static org.hiero.consensus.gui.internal.GuiUtils.wrap;
import static org.hiero.consensus.gui.internal.hashgraph.HashgraphGuiConstants.DEFAULT_GENERATIONS_TO_DISPLAY;
import java.awt.Checkbox;
import java.awt.Color;
import java.awt.Component;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Label;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;
import org.hiero.consensus.gui.internal.GuiUtils;
import org.hiero.consensus.gui.internal.hashgraph.HashgraphPictureOptions;
import org.hiero.consensus.model.event.EventConstants;

/**
 * GUI controls for changing display options for the {@link HashgraphPicture}
 */
public class HashgraphGuiControls implements HashgraphPictureOptions {

    /**
     * if checked, freeze the display (don't update it)
     */
    private final Checkbox freezeCheckbox;

    /**
     * if checked, color vertices only green (non-consensus) or blue (consensus)
     */
    private final Checkbox simpleColorsCheckbox;

    // the following control which labels to print on each vertex
    /**
     * the round number for the event
     */
    private final Checkbox labelRoundCheckbox;

    /**
     * votes for the witnesses
     */
    private final Checkbox labelVoteCheckbox;

    /**
     * the hash for the event
     */
    private final Checkbox labelEventHashCheckbox;

    /**
     * the consensus round received for the event
     */
    private final Checkbox labelRoundRecCheckbox;

    /**
     * the consensus order number for the event
     */
    private final Checkbox labelConsOrderCheckbox;

    /**
     * the consensus time stamp for the event
     */
    private final Checkbox labelConsTimestampCheckbox;

    /**
     * the Ngen number for the event
     */
    private final Checkbox labelNGenCheckbox;

    /**
     * the birth round number for the event
     */
    private final Checkbox labelBirthroundCheckbox;

    /**
     * the branch number for the event
     */
    private final Checkbox labelBranchNumberCheckbox;

    /**
     * the DeGen value for the event
     */
    private final Checkbox labelDeGenCheckbox;

    /**
     * check to display the latest events available
     */
    private final Checkbox displayLatestEvents;

    private final Component[] comps;

    /**
     * only draw this many generations, at most
     */
    private final JSpinner numGenerations;

    private final JSpinner startGeneration;

    public HashgraphGuiControls(final ItemListener freezeListener) {
        freezeCheckbox = new Checkbox("Freeze: don't change this window");
        freezeCheckbox.addItemListener(freezeListener);
        simpleColorsCheckbox = new Checkbox("Colors: blue=consensus, green=not");
        labelRoundCheckbox = new Checkbox("Labels: Round created");
        labelVoteCheckbox = new Checkbox("Labels: Vote");
        labelEventHashCheckbox = new Checkbox("Labels: Event Hash (h)");
        labelRoundRecCheckbox = new Checkbox("Labels: Round received (consensus)");
        labelConsOrderCheckbox = new Checkbox("Labels: Order (consensus)");
        labelConsTimestampCheckbox = new Checkbox("Labels: Timestamp (consensus)");
        labelNGenCheckbox = new Checkbox("Labels: NGen (non-deterministic generation)");
        labelBirthroundCheckbox = new Checkbox("Labels: Birth round");
        labelBranchNumberCheckbox = new Checkbox("Labels: Branch number");
        labelDeGenCheckbox = new Checkbox("Labels: DeGen");
        displayLatestEvents = new Checkbox("Display latest events");
        displayLatestEvents.setState(true);
        // boxing so that the JSpinner will use an int internally
        numGenerations = new JSpinner(new SpinnerNumberModel(Integer.valueOf(DEFAULT_GENERATIONS_TO_DISPLAY), Integer.valueOf(5), Integer.valueOf(1000), Integer.valueOf(1)));
        ((JSpinner.DefaultEditor) numGenerations.getEditor()).getTextField().setColumns(10);
        // boxing so that the JSpinner will use a long internally
        startGeneration = new JSpinner(new SpinnerNumberModel(Long.valueOf(EventConstants.FIRST_GENERATION), Long.valueOf(EventConstants.FIRST_GENERATION), Long.valueOf(Long.MAX_VALUE), Long.valueOf(1)));
        ((JSpinner.DefaultEditor) startGeneration.getEditor()).getTextField().setColumns(10);
        startGeneration.setEnabled(false);
        displayLatestEvents.addItemListener(e -> {
            switch(e.getStateChange()) {
                case ItemEvent.SELECTED ->
                    startGeneration.setEnabled(false);
                case ItemEvent.DESELECTED ->
                    startGeneration.setEnabled(true);
            }
        });
        comps = new Component[] { freezeCheckbox, simpleColorsCheckbox, labelRoundCheckbox, labelVoteCheckbox, labelEventHashCheckbox, labelRoundRecCheckbox, labelConsOrderCheckbox, labelConsTimestampCheckbox, labelNGenCheckbox, labelBirthroundCheckbox, labelBranchNumberCheckbox, labelDeGenCheckbox, displayLatestEvents };
    }

    public JPanel createPanel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isPictureFrozen() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean writeRoundCreated() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean writeVote() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean writeEventHash() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean writeRoundReceived() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean writeConsensusOrder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean writeConsensusTimeStamp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean writeNGen() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean writeBirthRound() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean writeDeGen() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean simpleColors() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getNumGenerationsDisplay() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getStartGeneration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean displayLatestEvents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean writeBranches() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setStartGeneration(final long startGeneration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
