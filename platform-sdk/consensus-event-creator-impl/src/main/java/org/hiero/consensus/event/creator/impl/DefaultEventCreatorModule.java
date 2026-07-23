// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.event.creator.impl;

import static com.swirlds.component.framework.wires.SolderType.OFFER;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.state.roster.Roster;
import com.swirlds.base.time.Time;
import com.swirlds.component.framework.component.ComponentWiring;
import com.swirlds.component.framework.model.WiringModel;
import com.swirlds.component.framework.wires.input.InputWire;
import com.swirlds.component.framework.wires.output.OutputWire;
import com.swirlds.config.api.Configuration;
import com.swirlds.metrics.api.Metrics;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.security.SecureRandom;
import java.time.Duration;
import org.hiero.base.crypto.BytesSigner;
import org.hiero.consensus.crypto.PlatformSigner;
import org.hiero.consensus.event.creator.EventCreatorModule;
import org.hiero.consensus.event.creator.config.EventCreationConfig;
import org.hiero.consensus.event.creator.config.EventCreationWiringConfig;
import org.hiero.consensus.event.creator.impl.tipset.TipsetEventCreator;
import org.hiero.consensus.model.event.PlatformEvent;
import org.hiero.consensus.model.gossip.SyncProgress;
import org.hiero.consensus.model.hashgraph.EventWindow;
import org.hiero.consensus.model.node.KeysAndCerts;
import org.hiero.consensus.model.node.NodeId;
import org.hiero.consensus.model.quiescence.QuiescenceCommand;
import org.hiero.consensus.model.status.PlatformStatus;
import org.hiero.consensus.model.transaction.EventTransactionSupplier;
import org.hiero.consensus.model.transaction.SignatureTransactionCheck;

/**
 * Default implementation of the {@link EventCreatorModule}.
 */
public class DefaultEventCreatorModule implements EventCreatorModule {

    @Nullable
    private ComponentWiring<EventCreationManager, PlatformEvent> eventCreationManagerWiring;

    @Override
    public void initialize(@NonNull final WiringModel model, @NonNull final Configuration configuration, @NonNull final Metrics metrics, @NonNull final Time time, @NonNull final SecureRandom random, @NonNull final KeysAndCerts keysAndCerts, @NonNull final Roster roster, @NonNull final NodeId selfId, @NonNull final EventTransactionSupplier transactionSupplier, @NonNull final SignatureTransactionCheck signatureTransactionCheck) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public OutputWire<PlatformEvent> createdEventOutputWire() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public InputWire<PlatformEvent> orderedEventInputWire() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public InputWire<EventWindow> eventWindowInputWire() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public InputWire<PlatformStatus> platformStatusInputWire() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public InputWire<Duration> healthStatusInputWire() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public InputWire<SyncProgress> syncProgressInputWire() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public InputWire<QuiescenceCommand> quiescenceCommandInputWire() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void destroy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // *****************************************************************
    // Temporary workaround to allow reuse of the EventCreator component
    // *****************************************************************
    @Override
    public void startSquelching() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void flush() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void stopSquelching() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public InputWire<Object> clearCreationMangerInputWire() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
