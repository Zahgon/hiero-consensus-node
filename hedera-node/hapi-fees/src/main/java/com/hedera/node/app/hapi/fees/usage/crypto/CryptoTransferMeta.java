// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.fees.usage.crypto;

import com.hederahashgraph.api.proto.java.SubType;

public class CryptoTransferMeta {

    private int tokenMultiplier = 1;

    private final int numTokensInvolved;

    private final int numFungibleTokenTransfers;

    private final int numNftOwnershipChanges;

    private int customFeeTokensInvolved;

    private int customFeeHbarTransfers;

    private int customFeeTokenTransfers;

    private int numHookInvocations;

    public CryptoTransferMeta(int tokenMultiplier, int numTokensInvolved, int numFungibleTokenTransfers, int numNftOwnershipChanges) {
        this.tokenMultiplier = tokenMultiplier;
        this.numTokensInvolved = numTokensInvolved;
        this.numFungibleTokenTransfers = numFungibleTokenTransfers;
        this.numNftOwnershipChanges = numNftOwnershipChanges;
    }

    public int getTokenMultiplier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getNumTokensInvolved() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getNumFungibleTokenTransfers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTokenMultiplier(int tokenMultiplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCustomFeeTokensInvolved(final int customFeeTokensInvolved) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getCustomFeeTokensInvolved() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCustomFeeTokenTransfers(final int customFeeTokenTransfers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getCustomFeeTokenTransfers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCustomFeeHbarTransfers(final int customFeeHbarTransfers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getCustomFeeHbarTransfers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getNumNftOwnershipChanges() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getNumHookInvocations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNumHookInvocations(final int numHookInvocations) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SubType getSubType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
