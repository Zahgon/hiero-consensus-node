// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.state.snapshot;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.concurrent.CountDownLatch;
import org.hiero.base.concurrent.interrupt.InterruptableRunnable;
import org.hiero.base.concurrent.interrupt.Uninterruptable;
import org.hiero.consensus.state.signed.ReservedSignedState;

/**
 * A request to dump a signed state to disk because of an unexpected occurrence.
 *
 * @param reservedSignedState the reserved signed state to be written to disk
 * @param finishedCallback    called after state writing is complete
 * @param waitForFinished     called to wait for state writing to complete
 */
public record StateDumpRequest(@NonNull ReservedSignedState reservedSignedState, @NonNull Runnable finishedCallback, @NonNull Runnable waitForFinished) {

    @NonNull
    public static StateDumpRequest create(@NonNull final ReservedSignedState reservedSignedState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
