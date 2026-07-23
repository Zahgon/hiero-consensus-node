// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.systemcontracts.hts.create;

import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.asNumericContractId;
import com.esaulpaugh.headlong.abi.Tuple;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.Duration;
import com.hedera.hapi.node.token.TokenCreateTransactionBody;
import com.hedera.hapi.node.transaction.TransactionBody;
import com.hedera.node.app.service.contract.impl.exec.scope.HederaNativeOperations;
import com.hedera.node.app.service.contract.impl.exec.systemcontracts.hts.AddressIdConverter;
import com.hedera.node.app.service.contract.impl.exec.utils.KeyValueWrapper;
import com.hedera.node.app.service.contract.impl.exec.utils.TokenCreateWrapper;
import com.hedera.node.app.service.contract.impl.exec.utils.TokenCreateWrapper.FixedFeeWrapper;
import com.hedera.node.app.service.contract.impl.exec.utils.TokenCreateWrapper.FractionalFeeWrapper;
import com.hedera.node.app.service.contract.impl.exec.utils.TokenCreateWrapper.RoyaltyFeeWrapper;
import com.hedera.node.app.service.contract.impl.exec.utils.TokenExpiryWrapper;
import com.hedera.node.app.service.contract.impl.exec.utils.TokenKeyWrapper;
import com.hedera.node.app.service.contract.impl.utils.ConversionUtils;
import com.hedera.node.app.service.entityid.EntityIdFactory;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

public class CreateCommonDecoder {

    // below values correspond to  tuples' indexes
    protected static final int HEDERA_TOKEN = 0;

    protected static final int INIT_SUPPLY = 1;

    protected static final int DECIMALS = 2;

    protected static final int FIXED_FEE = 3;

    protected static final int FRACTIONAL_FEE = 4;

    protected static final int NFT_FIXED_FEE = 1;

    protected static final int NFT_ROYALTY_FEE = 2;

    protected static final int METADATA = 9;

    protected List<FixedFeeWrapper> decodeFixedFees(@NonNull final Tuple[] fixedFeesTuples, @NonNull final AddressIdConverter addressIdConverter, @NonNull final EntityIdFactory entityIdFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected List<FractionalFeeWrapper> decodeFractionalFees(@NonNull final Tuple[] fractionalFeesTuples, @NonNull final AddressIdConverter addressIdConverter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected List<RoyaltyFeeWrapper> decodeRoyaltyFees(@NonNull final Tuple[] royaltyFeesTuples, @NonNull final AddressIdConverter addressIdConverter, @NonNull final EntityIdFactory entityIdFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected TokenCreateWrapper getTokenCreateWrapper(@NonNull final Tuple tokenCreateStruct, final boolean isFungible, final long initSupply, final int decimals, @NonNull final AccountID senderId, @NonNull final HederaNativeOperations nativeOperations, @NonNull final AddressIdConverter addressIdConverter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected List<TokenKeyWrapper> decodeTokenKeys(@NonNull final Tuple[] tokenKeysTuples, @NonNull final AddressIdConverter addressIdConverter, @NonNull final HederaNativeOperations nativeOperations) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected TokenExpiryWrapper decodeTokenExpiry(@NonNull final Tuple expiryTuple, @NonNull final AddressIdConverter addressIdConverter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected TransactionBody bodyOf(@NonNull final TokenCreateTransactionBody.Builder tokenCreate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
