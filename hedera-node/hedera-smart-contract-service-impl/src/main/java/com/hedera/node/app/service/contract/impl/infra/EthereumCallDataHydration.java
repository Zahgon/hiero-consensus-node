// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.infra;

import static com.hedera.hapi.node.base.ResponseCodeEnum.CONTRACT_FILE_EMPTY;
import static com.hedera.hapi.node.base.ResponseCodeEnum.FILE_DELETED;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_ETHEREUM_TRANSACTION;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_FILE_ID;
import static com.hedera.node.app.hapi.utils.ethereum.EthTxData.populateEthTxData;
import static com.hedera.node.app.service.contract.impl.hevm.HydratedEthTxData.failureFrom;
import static com.hedera.node.app.service.contract.impl.hevm.HydratedEthTxData.successFrom;
import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.removeIfAnyLeading0x;
import com.hedera.hapi.node.contract.EthereumTransactionBody;
import com.hedera.node.app.hapi.utils.ethereum.EthTxData;
import com.hedera.node.app.service.contract.impl.hevm.HydratedEthTxData;
import com.hedera.node.app.service.file.ReadableFileStore;
import edu.umd.cs.findbugs.annotations.NonNull;
import javax.inject.Inject;
import javax.inject.Singleton;
import org.bouncycastle.util.encoders.DecoderException;
import org.bouncycastle.util.encoders.Hex;

/**
 * A utility that hydrates {@link EthTxData} from a {@link EthereumTransactionBody} and a {@link ReadableFileStore}.
 */
@Singleton
public class EthereumCallDataHydration {

    /**
     * Default constructor for injection.
     */
    @Inject
    public EthereumCallDataHydration() {
        // Dagger2
    }

    public HydratedEthTxData tryToHydrate(@NonNull final EthereumTransactionBody body, @NonNull final ReadableFileStore fileStore, final long firstUserEntityNum) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean requiresHydration(@NonNull final EthereumTransactionBody body, @NonNull final EthTxData ethTxData) {
        return body.hasCallData() && !ethTxData.hasCallData();
    }
}
