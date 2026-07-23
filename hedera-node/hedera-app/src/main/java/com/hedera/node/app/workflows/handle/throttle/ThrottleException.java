// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.workflows.handle.throttle;

import static com.hedera.hapi.node.base.ResponseCodeEnum.CONSENSUS_GAS_EXHAUSTED;
import static com.hedera.hapi.node.base.ResponseCodeEnum.THROTTLED_AT_CONSENSUS;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.ResponseCodeEnum;
import edu.umd.cs.findbugs.annotations.NonNull;

/**
 * A custom exception to be thrown when a request is throttled at consensus.
 */
public class ThrottleException extends Exception {

    private final ResponseCodeEnum status;

    public static ThrottleException newGasThrottleException() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ThrottleException newNativeThrottleException() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private ThrottleException(@NonNull final ResponseCodeEnum status) {
        this.status = requireNonNull(status);
    }

    public ResponseCodeEnum getStatus() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
