// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.systemcontracts.hts.setapproval;

import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.asTokenId;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.TokenID;
import com.hedera.hapi.node.token.CryptoApproveAllowanceTransactionBody;
import com.hedera.hapi.node.token.NftAllowance;
import com.hedera.hapi.node.transaction.TransactionBody;
import com.hedera.node.app.service.contract.impl.exec.systemcontracts.hts.HtsCallAttempt;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Objects;
import javax.inject.Inject;
import javax.inject.Singleton;

@Singleton
public class SetApprovalForAllDecoder {

    @Inject
    public SetApprovalForAllDecoder() {
        // Dagger 2 constructor
    }

    public TransactionBody decodeSetApprovalForAll(@NonNull final HtsCallAttempt attempt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TransactionBody decodeSetApprovalForAllERC(@NonNull final HtsCallAttempt attempt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private CryptoApproveAllowanceTransactionBody approveAllAllowanceNFTBody(@NonNull final AccountID senderId, @NonNull final TokenID tokenID, @NonNull final AccountID operatorId, final boolean approved) {
        return CryptoApproveAllowanceTransactionBody.newBuilder().nftAllowances(NftAllowance.newBuilder().tokenId(tokenID).owner(senderId).spender(operatorId).approvedForAll(approved).build()).build();
    }

    private TransactionBody bodyOf(@NonNull final CryptoApproveAllowanceTransactionBody approveAllowanceTransactionBody) {
        return TransactionBody.newBuilder().cryptoApproveAllowance(approveAllowanceTransactionBody).build();
    }
}
