// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.systemcontracts.hts.pauses;

import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.asTokenId;
import com.esaulpaugh.headlong.abi.Address;
import com.hedera.hapi.node.token.TokenPauseTransactionBody;
import com.hedera.hapi.node.token.TokenUnpauseTransactionBody;
import com.hedera.hapi.node.transaction.TransactionBody;
import com.hedera.node.app.service.contract.impl.exec.systemcontracts.hts.HtsCallAttempt;
import edu.umd.cs.findbugs.annotations.NonNull;
import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * Provides help in decoding an {@link HtsCallAttempt} representing an pause or unpause call into
 * a synthetic {@link TransactionBody}.
 */
@Singleton
public class PausesDecoder {

    @Inject
    public PausesDecoder() {
        // Dagger2
    }

    public TransactionBody decodePause(@NonNull final HtsCallAttempt attempt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private TokenPauseTransactionBody pause(@NonNull final HtsCallAttempt attempt, @NonNull final Address tokenAddress) {
        return TokenPauseTransactionBody.newBuilder().token(asTokenId(attempt.nativeOperations().entityIdFactory(), tokenAddress)).build();
    }

    public TransactionBody decodeUnpause(@NonNull final HtsCallAttempt attempt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private TokenUnpauseTransactionBody unpause(@NonNull final HtsCallAttempt attempt, @NonNull final Address tokenAddress) {
        return TokenUnpauseTransactionBody.newBuilder().token(asTokenId(attempt.nativeOperations().entityIdFactory(), tokenAddress)).build();
    }
}
