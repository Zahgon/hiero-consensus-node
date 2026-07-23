// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.utils;

import static com.hedera.node.app.service.contract.impl.hevm.HevmPropagatedCallFailure.NONE;
import static java.util.Objects.requireNonNull;
import com.hedera.node.app.service.contract.impl.hevm.HevmPropagatedCallFailure;
import edu.umd.cs.findbugs.annotations.NonNull;

/**
 * Wrapper that holds a reference to a {@link HevmPropagatedCallFailure} value. Added to the
 * {@link org.hyperledger.besu.evm.frame.MessageFrame} context so that such failures can be
 * propagated up the call stack.
 */
public class PropagatedCallFailureRef {

    private HevmPropagatedCallFailure failure = NONE;

    public void set(@NonNull final HevmPropagatedCallFailure failure) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public HevmPropagatedCallFailure getAndClear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
