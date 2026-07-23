// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.systemcontracts.hts.rejecttokens;

import static com.hedera.hapi.node.base.ResponseCodeEnum.TOKEN_REFERENCE_LIST_SIZE_LIMIT_EXCEEDED;
import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.asTokenId;
import static com.hedera.node.app.spi.workflows.HandleException.validateFalse;
import com.esaulpaugh.headlong.abi.Address;
import com.esaulpaugh.headlong.abi.Tuple;
import com.hedera.hapi.node.base.NftID;
import com.hedera.hapi.node.token.TokenReference;
import com.hedera.hapi.node.token.TokenRejectTransactionBody;
import com.hedera.hapi.node.transaction.TransactionBody;
import com.hedera.node.app.service.contract.impl.exec.systemcontracts.hts.HtsCallAttempt;
import com.hedera.node.config.data.LedgerConfig;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.ArrayList;
import javax.inject.Inject;
import javax.inject.Singleton;

@Singleton
public class RejectTokensDecoder {

    // Tuple indexes
    // Indexes for TOKEN_REJECT
    // rejectTokens(address,address[],(address,int64)[])
    private static final int OWNER_ADDRESS_INDEX = 0;

    private static final int FUNGIBLE_ADDRESS_INDEX = 1;

    private static final int NFT_IDS_INDEX = 2;

    // Indexes for NftID struct (address,int64)
    private static final int NFT_ID_ADDRESS_INDEX = 0;

    private static final int NFT_ID_SERIAL_INDEX = 1;

    // Indexes for HRC_TOKEN_REJECT_NFT
    // rejectTokenNFTs(int64[])
    private static final int HRC_NFT_SERIAL_INDEX = 0;

    @Inject
    public RejectTokensDecoder() {
        // Dagger2
    }

    public TransactionBody decodeTokenRejects(@NonNull final HtsCallAttempt attempt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TransactionBody decodeHrcTokenRejectFT(@NonNull final HtsCallAttempt attempt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TransactionBody decodeHrcTokenRejectNFT(@NonNull final HtsCallAttempt attempt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
