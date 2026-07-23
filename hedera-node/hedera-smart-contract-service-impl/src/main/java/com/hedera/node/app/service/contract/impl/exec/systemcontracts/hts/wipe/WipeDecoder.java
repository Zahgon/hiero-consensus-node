// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.systemcontracts.hts.wipe;

import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.asTokenId;
import com.esaulpaugh.headlong.abi.Address;
import com.hedera.hapi.node.token.TokenWipeAccountTransactionBody;
import com.hedera.hapi.node.transaction.TransactionBody;
import com.hedera.node.app.service.contract.impl.exec.systemcontracts.hts.HtsCallAttempt;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Arrays;
import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * Provides help in decoding an {@link HtsCallAttempt} representing an pause or unpause call into a synthetic
 * {@link TransactionBody}.
 */
@Singleton
public class WipeDecoder {

    @Inject
    public WipeDecoder() {
        // Dagger2
    }

    public TransactionBody decodeWipeFungibleV1(@NonNull final HtsCallAttempt attempt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TransactionBody decodeWipeFungibleV2(@NonNull final HtsCallAttempt attempt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TransactionBody decodeWipeNonFungible(@NonNull final HtsCallAttempt attempt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private TokenWipeAccountTransactionBody wipeFungible(@NonNull final HtsCallAttempt attempt, @NonNull final Address tokenAddress, @NonNull final Address accountAddress, final long amount) {
        return TokenWipeAccountTransactionBody.newBuilder().token(asTokenId(attempt.nativeOperations().entityIdFactory(), tokenAddress)).account(attempt.addressIdConverter().convert(accountAddress)).amount(amount).build();
    }

    private TokenWipeAccountTransactionBody wipeNonFungible(@NonNull final HtsCallAttempt attempt, @NonNull final Address tokenAddress, @NonNull final Address accountAddress, @NonNull final long[] serialNumbers) {
        return TokenWipeAccountTransactionBody.newBuilder().token(asTokenId(attempt.nativeOperations().entityIdFactory(), tokenAddress)).account(attempt.addressIdConverter().convert(accountAddress)).serialNumbers(Arrays.stream(serialNumbers).boxed().toList()).build();
    }

    private TransactionBody bodyOf(@NonNull final TokenWipeAccountTransactionBody wipeAccountTransactionBody) {
        return TransactionBody.newBuilder().tokenWipe(wipeAccountTransactionBody).build();
    }
}
