// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.systemcontracts.hts.update;

import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_ACCOUNT_ID;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_SIGNATURE;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_TREASURY_ACCOUNT_FOR_TOKEN;
import static com.hedera.hapi.node.base.ResponseCodeEnum.TOKEN_IS_IMMUTABLE;
import static com.hedera.node.app.hapi.utils.keys.KeyUtils.IMMUTABILITY_SENTINEL_KEY;
import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.asNumericContractId;
import com.esaulpaugh.headlong.abi.Tuple;
import com.hedera.hapi.node.base.Duration;
import com.hedera.hapi.node.base.Key;
import com.hedera.hapi.node.base.Timestamp;
import com.hedera.hapi.node.base.TokenID;
import com.hedera.hapi.node.state.token.Token;
import com.hedera.hapi.node.token.TokenUpdateTransactionBody;
import com.hedera.hapi.node.transaction.TransactionBody;
import com.hedera.node.app.service.contract.impl.exec.scope.HederaNativeOperations;
import com.hedera.node.app.service.contract.impl.exec.systemcontracts.hts.AddressIdConverter;
import com.hedera.node.app.service.contract.impl.exec.systemcontracts.hts.DispatchForResponseCodeHtsCall;
import com.hedera.node.app.service.contract.impl.exec.systemcontracts.hts.HtsCallAttempt;
import com.hedera.node.app.service.contract.impl.exec.utils.KeyValueWrapper;
import com.hedera.node.app.service.contract.impl.exec.utils.TokenExpiryWrapper;
import com.hedera.node.app.service.contract.impl.exec.utils.TokenKeyWrapper;
import com.hedera.node.app.service.contract.impl.utils.ConversionUtils;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

public abstract class UpdateCommonDecoder {

    /**
     * A customizer that refines {@link com.hedera.hapi.node.base.ResponseCodeEnum#INVALID_ACCOUNT_ID} and
     * {@link com.hedera.hapi.node.base.ResponseCodeEnum#INVALID_SIGNATURE} response codes.
     */
    public static final DispatchForResponseCodeHtsCall.FailureCustomizer FAILURE_CUSTOMIZER = (body, code, enhancement) -> {
        if (code == INVALID_ACCOUNT_ID) {
            final var op = body.tokenUpdateOrThrow();
            if (op.hasTreasury()) {
                final var accountStore = enhancement.nativeOperations().readableAccountStore();
                final var maybeTreasury = accountStore.getAccountById(op.treasuryOrThrow());
                if (maybeTreasury == null) {
                    return INVALID_TREASURY_ACCOUNT_FOR_TOKEN;
                }
            }
        } else if (code == INVALID_SIGNATURE) {
            final var op = body.tokenUpdateOrThrow();
            final var tokenStore = enhancement.nativeOperations().readableTokenStore();
            if (isKnownImmutable(tokenStore.get(op.tokenOrElse(TokenID.DEFAULT)))) {
                return TOKEN_IS_IMMUTABLE;
            }
        }
        return code;
    };

    // below values correspond to  tuples' indexes
    protected static final int TOKEN_ADDRESS = 0;

    protected static final int HEDERA_TOKEN = 1;

    protected static final int EXPIRY = 1;

    protected static final int TOKEN_KEYS = 1;

    protected static final int KEY_TYPE = 0;

    protected static final int KEY_VALUE = 1;

    protected static final int SERIAL_NUMBERS = 1;

    protected static final int METADATA = 2;

    protected static final int INHERIT_ACCOUNT_KEY = 0;

    protected static final int CONTRACT_ID = 1;

    protected static final int ED25519 = 2;

    protected static final int ECDSA_SECP_256K1 = 3;

    protected static final int DELEGATABLE_CONTRACT_ID = 4;

    private static boolean isKnownImmutable(@Nullable final Token token) {
        return token != null && IMMUTABILITY_SENTINEL_KEY.equals(token.adminKeyOrElse(IMMUTABILITY_SENTINEL_KEY));
    }

    protected TokenUpdateTransactionBody.Builder decodeTokenUpdate(@NonNull final Tuple call, @NonNull final AddressIdConverter addressIdConverter, @NonNull final HederaNativeOperations nativeOperation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected List<TokenKeyWrapper> decodeTokenKeys(@NonNull final Tuple[] tokenKeysTuples, @NonNull final AddressIdConverter addressIdConverter, @NonNull final HederaNativeOperations nativeOperation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public TransactionBody decodeTokenUpdateKeys(@NonNull final HtsCallAttempt attempt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected abstract Tuple decodeCall(@NonNull final HtsCallAttempt attempt);

    protected void addKeys(final List<TokenKeyWrapper> tokenKeys, final TokenUpdateTransactionBody.Builder builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void setUsedKeys(final TokenUpdateTransactionBody.Builder builder, final TokenKeyWrapper tokenKeyWrapper, final Key key) {
        if (tokenKeyWrapper.isUsedForAdminKey()) {
            builder.adminKey(key);
        }
        if (tokenKeyWrapper.isUsedForKycKey()) {
            builder.kycKey(key);
        }
        if (tokenKeyWrapper.isUsedForFreezeKey()) {
            builder.freezeKey(key);
        }
        if (tokenKeyWrapper.isUsedForWipeKey()) {
            builder.wipeKey(key);
        }
        if (tokenKeyWrapper.isUsedForSupplyKey()) {
            builder.supplyKey(key);
        }
        if (tokenKeyWrapper.isUsedForFeeScheduleKey()) {
            builder.feeScheduleKey(key);
        }
        if (tokenKeyWrapper.isUsedForPauseKey()) {
            builder.pauseKey(key);
        }
    }

    protected TokenExpiryWrapper decodeTokenExpiry(@NonNull final Tuple expiryTuple, @NonNull final AddressIdConverter addressIdConverter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
