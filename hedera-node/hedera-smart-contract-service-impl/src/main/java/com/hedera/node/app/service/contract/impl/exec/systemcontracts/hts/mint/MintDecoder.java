// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.systemcontracts.hts.mint;

import com.esaulpaugh.headlong.abi.Address;
import com.esaulpaugh.headlong.abi.Tuple;
import com.esaulpaugh.headlong.abi.TupleType;
import com.hedera.hapi.node.token.TokenMintTransactionBody;
import com.hedera.hapi.node.transaction.TransactionBody;
import com.hedera.node.app.service.contract.impl.exec.systemcontracts.hts.DispatchForResponseCodeHtsCall;
import com.hedera.node.app.service.contract.impl.exec.systemcontracts.hts.HtsCallAttempt;
import com.hedera.node.app.service.contract.impl.utils.ConversionUtils;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;

@Singleton
public class MintDecoder {

    private static final TupleType MINT_RESULT_ENCODER = TupleType.parse("(int64,int64,int64[])");

    public static final DispatchForResponseCodeHtsCall.OutputFn MINT_OUTPUT_FN = recordBuilder -> MINT_RESULT_ENCODER.encode(Tuple.of((long) recordBuilder.status().protoOrdinal(), recordBuilder.getNewTotalSupply(), recordBuilder.serialNumbers().stream().mapToLong(Long::longValue).toArray()));

    @Inject
    public MintDecoder() {
        // Dagger2
    }

    public TransactionBody decodeMint(@NonNull final HtsCallAttempt attempt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TransactionBody decodeMintV2(@NonNull final HtsCallAttempt attempt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private TokenMintTransactionBody mint(@NonNull final HtsCallAttempt attempt, @NonNull final Address token, final long amount, @NonNull final byte[][] metadataArray) {
        final List<Bytes> metadata = new ArrayList<>();
        for (final var data : metadataArray) {
            metadata.add(Bytes.wrap(data));
        }
        return TokenMintTransactionBody.newBuilder().token(ConversionUtils.asTokenId(attempt.nativeOperations().entityIdFactory(), token)).amount(amount).metadata(metadata).build();
    }
}
