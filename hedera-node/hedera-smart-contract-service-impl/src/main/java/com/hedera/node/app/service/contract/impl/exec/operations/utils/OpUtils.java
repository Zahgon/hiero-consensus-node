// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.operations.utils;

import static com.hedera.node.app.service.contract.impl.exec.utils.FrameUtils.accessTrackerFor;
import static com.hedera.node.app.service.contract.impl.exec.utils.FrameUtils.proxyUpdaterFor;
import edu.umd.cs.findbugs.annotations.NonNull;
import org.apache.tuweni.units.bigints.UInt256;
import org.hyperledger.besu.evm.frame.MessageFrame;

public class OpUtils {

    private OpUtils() {
        throw new UnsupportedOperationException("Utility Class");
    }

    public static void maybeTrackReadIn(@NonNull final MessageFrame frame, @NonNull UInt256 key, @NonNull UInt256 value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
