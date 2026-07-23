// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.systemcontracts.hts.update.address_0x16c;

import com.esaulpaugh.headlong.abi.Tuple;
import com.google.common.primitives.Longs;
import com.hedera.hapi.node.token.TokenUpdateNftsTransactionBody;
import com.hedera.hapi.node.token.TokenUpdateTransactionBody;
import com.hedera.hapi.node.transaction.TransactionBody;
import com.hedera.node.app.service.contract.impl.exec.scope.HederaNativeOperations;
import com.hedera.node.app.service.contract.impl.exec.systemcontracts.hts.AddressIdConverter;
import com.hedera.node.app.service.contract.impl.exec.systemcontracts.hts.HtsCallAttempt;
import com.hedera.node.app.service.contract.impl.exec.systemcontracts.hts.update.UpdateCommonDecoder;
import com.hedera.node.app.service.contract.impl.exec.utils.TokenKeyWrapper;
import com.hedera.node.app.service.contract.impl.utils.ConversionUtils;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;

@Singleton
public class UpdateDecoder extends UpdateCommonDecoder {

    /**
     * Default constructor for injection.
     */
    @Inject
    public UpdateDecoder() {
        // Dagger2
    }

    public TransactionBody decodeTokenUpdateWithMetadata(@NonNull final HtsCallAttempt attempt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Tuple decodeCall(@NonNull final HtsCallAttempt attempt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenUpdateTransactionBody.Builder decodeUpdateWithMeta(@NonNull final Tuple call, @NonNull final AddressIdConverter addressIdConverter, @NonNull final HederaNativeOperations nativeOperation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TransactionBody decodeUpdateNFTsMetadata(@NonNull final HtsCallAttempt attempt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public TransactionBody decodeTokenUpdateKeys(@NonNull final HtsCallAttempt attempt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void addMetaKey(final List<TokenKeyWrapper> tokenKeys, final TokenUpdateTransactionBody.Builder builder) {
        tokenKeys.forEach(tokenKeyWrapper -> {
            final var key = tokenKeyWrapper.key().asGrpc();
            if (tokenKeyWrapper.isUsedForMetadataKey()) {
                builder.metadataKey(key);
            }
        });
    }
}
