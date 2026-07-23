// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.systemcontracts.hts.grantapproval;

import com.esaulpaugh.headlong.abi.Address;
import com.hedera.hapi.node.base.TransactionID;
import com.hedera.hapi.node.token.CryptoApproveAllowanceTransactionBody;
import com.hedera.hapi.node.token.NftAllowance;
import com.hedera.hapi.node.token.TokenAllowance;
import com.hedera.hapi.node.transaction.TransactionBody;
import com.hedera.node.app.service.contract.impl.exec.systemcontracts.hts.HtsCallAttempt;
import com.hedera.node.app.service.contract.impl.utils.ConversionUtils;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.math.BigInteger;
import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * Provides help in decoding an {@link HtsCallAttempt} representing an approval into a synthetic {@link TransactionBody}.
 */
@Singleton
public class GrantApprovalDecoder {

    /**
     * Default constructor for injection.
     */
    @Inject
    public GrantApprovalDecoder() {
        // Dagger2
    }

    public TransactionBody decodeGrantApproval(@NonNull final HtsCallAttempt attempt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TransactionBody decodeGrantApprovalNFT(@NonNull final HtsCallAttempt attempt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private CryptoApproveAllowanceTransactionBody grantApproval(@NonNull final HtsCallAttempt attempt, @NonNull final Address token, @NonNull final Address spender, @NonNull final BigInteger amount) {
        return CryptoApproveAllowanceTransactionBody.newBuilder().tokenAllowances(TokenAllowance.newBuilder().tokenId(ConversionUtils.asTokenId(attempt.nativeOperations().entityIdFactory(), token)).spender(attempt.addressIdConverter().convert(spender)).amount(amount.longValueExact()).build()).build();
    }

    private CryptoApproveAllowanceTransactionBody grantApprovalNFT(@NonNull final HtsCallAttempt attempt, @NonNull final Address token, @NonNull final Address spender, @NonNull final BigInteger serialNumber) {
        return CryptoApproveAllowanceTransactionBody.newBuilder().nftAllowances(NftAllowance.newBuilder().tokenId(ConversionUtils.asTokenId(attempt.nativeOperations().entityIdFactory(), token)).spender(attempt.addressIdConverter().convert(spender)).serialNumbers(serialNumber.longValue()).build()).build();
    }
}
