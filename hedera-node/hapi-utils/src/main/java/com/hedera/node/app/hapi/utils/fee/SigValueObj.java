// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.utils.fee;

public class SigValueObj {

    public SigValueObj(int totalSigCount, int payerAcctSigCount, int signatureSize) {
        this.totalSigCount = totalSigCount;
        this.payerAcctSigCount = payerAcctSigCount;
        this.signatureSize = signatureSize;
    }

    private int totalSigCount;

    private int payerAcctSigCount;

    private int signatureSize;

    public int getTotalSigCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getPayerAcctSigCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getSignatureSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
