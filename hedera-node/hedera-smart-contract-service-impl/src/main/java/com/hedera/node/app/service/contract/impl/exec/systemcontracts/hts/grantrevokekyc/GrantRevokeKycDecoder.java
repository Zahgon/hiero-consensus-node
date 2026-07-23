// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.systemcontracts.hts.grantrevokekyc;

import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.asTokenId;
import com.esaulpaugh.headlong.abi.Address;
import com.hedera.hapi.node.token.TokenGrantKycTransactionBody;
import com.hedera.hapi.node.token.TokenRevokeKycTransactionBody;
import com.hedera.hapi.node.transaction.TransactionBody;
import com.hedera.node.app.service.contract.impl.exec.systemcontracts.hts.HtsCallAttempt;
import edu.umd.cs.findbugs.annotations.NonNull;
import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * Provides help in decoding an {@link HtsCallAttempt} representing a grantKyc or revokeKyc call into
 * a synthetic {@link TransactionBody}.
 */
@Singleton
public class GrantRevokeKycDecoder {

    /**
     * Default constructor for injection.
     */
    @Inject
    public GrantRevokeKycDecoder() {
        // Dagger2
    }

    public TransactionBody decodeGrantKyc(@NonNull final HtsCallAttempt attempt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private TokenGrantKycTransactionBody grantKyc(@NonNull final Address tokenAddress, @NonNull final Address accountAddress, @NonNull final HtsCallAttempt attempt) {
        return TokenGrantKycTransactionBody.newBuilder().token(asTokenId(attempt.nativeOperations().entityIdFactory(), tokenAddress)).account(attempt.addressIdConverter().convert(accountAddress)).build();
    }

    public TransactionBody decodeRevokeKyc(@NonNull final HtsCallAttempt attempt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private TokenRevokeKycTransactionBody revokeKyc(@NonNull final Address tokenAddress, @NonNull final Address accountAddress, @NonNull final HtsCallAttempt attempt) {
        return TokenRevokeKycTransactionBody.newBuilder().token(asTokenId(attempt.nativeOperations().entityIdFactory(), tokenAddress)).account(attempt.addressIdConverter().convert(accountAddress)).build();
    }
}
