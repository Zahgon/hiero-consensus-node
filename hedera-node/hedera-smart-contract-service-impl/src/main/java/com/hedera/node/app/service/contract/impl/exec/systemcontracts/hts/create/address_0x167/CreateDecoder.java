// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.systemcontracts.hts.create.address_0x167;

import static com.hedera.node.app.service.contract.impl.exec.systemcontracts.hts.create.CreateSyntheticTxnFactory.createToken;
import com.esaulpaugh.headlong.abi.Tuple;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.transaction.TransactionBody;
import com.hedera.node.app.service.contract.impl.exec.scope.HederaNativeOperations;
import com.hedera.node.app.service.contract.impl.exec.systemcontracts.hts.AddressIdConverter;
import com.hedera.node.app.service.contract.impl.exec.systemcontracts.hts.HtsCallAttempt;
import com.hedera.node.app.service.contract.impl.exec.systemcontracts.hts.create.CreateCommonDecoder;
import com.hedera.node.app.service.contract.impl.exec.utils.TokenCreateWrapper;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.math.BigInteger;
import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * Provides help in decoding an {@link HtsCallAttempt} representing a create call into
 * a synthetic {@link TransactionBody}.
 */
@Singleton
public class CreateDecoder extends CreateCommonDecoder {

    /**
     * Default constructor for injection.
     */
    @Inject
    public CreateDecoder() {
        // Dagger2
    }

    @Nullable
    public TransactionBody decodeCreateFungibleTokenV1(@NonNull final byte[] encoded, @NonNull final AccountID senderId, @NonNull final HederaNativeOperations nativeOperations, @NonNull final AddressIdConverter addressIdConverter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TransactionBody decodeCreateFungibleTokenV2(@NonNull final byte[] encoded, @NonNull final AccountID senderId, @NonNull final HederaNativeOperations nativeOperations, @NonNull final AddressIdConverter addressIdConverter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TransactionBody decodeCreateFungibleTokenV3(@NonNull final byte[] encoded, @NonNull final AccountID senderId, @NonNull final HederaNativeOperations nativeOperations, @NonNull final AddressIdConverter addressIdConverter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TransactionBody decodeCreateFungibleTokenWithCustomFeesV1(@NonNull final byte[] encoded, @NonNull final AccountID senderId, @NonNull final HederaNativeOperations nativeOperations, @NonNull final AddressIdConverter addressIdConverter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TransactionBody decodeCreateFungibleTokenWithCustomFeesV2(@NonNull final byte[] encoded, @NonNull final AccountID senderId, @NonNull final HederaNativeOperations nativeOperations, @NonNull final AddressIdConverter addressIdConverter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TransactionBody decodeCreateFungibleTokenWithCustomFeesV3(@NonNull final byte[] encoded, @NonNull final AccountID senderId, @NonNull final HederaNativeOperations nativeOperations, @NonNull final AddressIdConverter addressIdConverter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TransactionBody decodeCreateNonFungibleV1(@NonNull final byte[] encoded, @NonNull final AccountID senderId, @NonNull final HederaNativeOperations nativeOperations, @NonNull final AddressIdConverter addressIdConverter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TransactionBody decodeCreateNonFungibleV2(@NonNull final byte[] encoded, @NonNull final AccountID senderId, @NonNull final HederaNativeOperations nativeOperations, @NonNull final AddressIdConverter addressIdConverter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TransactionBody decodeCreateNonFungibleV3(@NonNull final byte[] encoded, @NonNull final AccountID senderId, @NonNull final HederaNativeOperations nativeOperations, @NonNull final AddressIdConverter addressIdConverter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TransactionBody decodeCreateNonFungibleWithCustomFeesV1(@NonNull final byte[] encoded, @NonNull final AccountID senderId, @NonNull final HederaNativeOperations nativeOperations, @NonNull final AddressIdConverter addressIdConverter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TransactionBody decodeCreateNonFungibleWithCustomFeesV2(@NonNull final byte[] encoded, @NonNull final AccountID senderId, @NonNull final HederaNativeOperations nativeOperations, @NonNull final AddressIdConverter addressIdConverter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TransactionBody decodeCreateNonFungibleWithCustomFeesV3(@NonNull final byte[] encoded, @NonNull final AccountID senderId, @NonNull final HederaNativeOperations nativeOperations, @NonNull final AddressIdConverter addressIdConverter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private TokenCreateWrapper getTokenCreateWrapperFungibleWithCustomFees(@NonNull final Tuple tokenCreateStruct, final long initSupply, final int decimals, @NonNull final Tuple[] fixedFeesTuple, @NonNull final Tuple[] fractionalFeesTuple, @NonNull final AccountID senderId, @NonNull final HederaNativeOperations nativeOperations, @NonNull final AddressIdConverter addressIdConverter) {
        final var tokenCreateWrapper = getTokenCreateWrapper(tokenCreateStruct, true, initSupply, decimals, senderId, nativeOperations, addressIdConverter);
        final var fixedFees = decodeFixedFees(fixedFeesTuple, addressIdConverter, nativeOperations.entityIdFactory());
        final var fractionalFess = decodeFractionalFees(fractionalFeesTuple, addressIdConverter);
        tokenCreateWrapper.setFixedFees(fixedFees);
        tokenCreateWrapper.setFractionalFees(fractionalFess);
        return tokenCreateWrapper;
    }

    private TokenCreateWrapper getTokenCreateWrapperNonFungible(@NonNull final Tuple tokenCreateStruct, @NonNull final AccountID senderId, @NonNull final HederaNativeOperations nativeOperations, @NonNull final AddressIdConverter addressIdConverter) {
        final long initSupply = 0L;
        final int decimals = 0;
        return getTokenCreateWrapper(tokenCreateStruct, false, initSupply, decimals, senderId, nativeOperations, addressIdConverter);
    }

    private TokenCreateWrapper getTokenCreateWrapperNonFungibleWithCustomFees(@NonNull final Tuple tokenCreateStruct, @NonNull final Tuple[] fixedFeesTuple, @NonNull final Tuple[] royaltyFeesTuple, @NonNull final AccountID senderId, @NonNull final HederaNativeOperations nativeOperations, @NonNull final AddressIdConverter addressIdConverter) {
        final var fixedFees = decodeFixedFees(fixedFeesTuple, addressIdConverter, nativeOperations.entityIdFactory());
        final var royaltyFees = decodeRoyaltyFees(royaltyFeesTuple, addressIdConverter, nativeOperations.entityIdFactory());
        final long initSupply = 0L;
        final int decimals = 0;
        final var tokenCreateWrapper = getTokenCreateWrapper(tokenCreateStruct, false, initSupply, decimals, senderId, nativeOperations, addressIdConverter);
        tokenCreateWrapper.setFixedFees(fixedFees);
        tokenCreateWrapper.setRoyaltyFees(royaltyFees);
        return tokenCreateWrapper;
    }

    @Nullable
    private TransactionBody bodyFor(@NonNull final TokenCreateWrapper tokenCreateWrapper) {
        try {
            return bodyOf(createToken(tokenCreateWrapper));
        } catch (IllegalArgumentException ignore) {
            return null;
        }
    }
}
