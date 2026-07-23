// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.utils;

import com.hederahashgraph.api.proto.java.ResponseCodeEnum;
import org.apache.tuweni.bytes.Bytes;

/**
 * Captures a failure in transaction processing to be captured by the {TransitionRunner} and used to
 * set the final resolved status of the transaction.
 *
 * <p>Unless the contained {@link ResponseCodeEnum} is exactly {@code FAIL_INVALID}, this represents
 * some form of user error. The {@code FAIL_INVALID} code indicates an internal system error; and it
 * is usually desirable in that case to include a detail message in the constructor.
 */
public class InvalidTransactionException extends RuntimeException {

    private final ResponseCodeEnum responseCode;

    private final boolean reverting;

    public InvalidTransactionException(final ResponseCodeEnum responseCode) {
        this(responseCode.name(), responseCode, false);
    }

    public InvalidTransactionException(final ResponseCodeEnum responseCode, boolean reverting) {
        this(responseCode.name(), responseCode, reverting);
    }

    public InvalidTransactionException(final String detailMessage, final ResponseCodeEnum responseCode) {
        this(detailMessage, responseCode, false);
    }

    public InvalidTransactionException(final String detailMessage, final ResponseCodeEnum responseCode, boolean reverting) {
        super(detailMessage);
        this.responseCode = responseCode;
        this.reverting = reverting;
    }

    public ResponseCodeEnum getResponseCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isReverting() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Bytes getRevertReason() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Bytes messageBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
