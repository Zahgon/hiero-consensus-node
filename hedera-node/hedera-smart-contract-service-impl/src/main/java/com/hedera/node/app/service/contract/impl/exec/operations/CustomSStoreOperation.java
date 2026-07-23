// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.operations;

import static com.hedera.hapi.streams.SidecarType.CONTRACT_STATE_CHANGE;
import static com.hedera.node.app.service.contract.impl.exec.operations.utils.OpUtils.maybeTrackReadIn;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.streams.SidecarType;
import com.hedera.node.app.service.contract.impl.exec.FeatureFlags;
import edu.umd.cs.findbugs.annotations.NonNull;
import org.apache.tuweni.units.bigints.UInt256;
import org.hyperledger.besu.evm.EVM;
import org.hyperledger.besu.evm.frame.MessageFrame;
import org.hyperledger.besu.evm.operation.SStoreOperation;

/**
 * A wrapper around {@link SStoreOperation} that takes the extra step of tracking the overwritten storage
 * value if {@link FeatureFlags#isSidecarEnabled(MessageFrame, SidecarType)} returns true for the
 * {@link SidecarType#CONTRACT_STATE_CHANGE} type.
 */
public class CustomSStoreOperation extends DelegatingOperation {

    private final FeatureFlags featureFlags;

    /**
     * @param featureFlags current evm module feature flags
     * @param delegate the delegate operation
     */
    public CustomSStoreOperation(@NonNull final FeatureFlags featureFlags, @NonNull final SStoreOperation delegate) {
        super(delegate);
        this.featureFlags = featureFlags;
    }

    @Override
    public OperationResult execute(@NonNull final MessageFrame frame, @NonNull final EVM evm) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
