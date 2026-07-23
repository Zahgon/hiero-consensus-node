// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.fees.usage.token;

import static com.hedera.node.app.hapi.fees.usage.EstimatorUtils.MAX_ENTITY_LIFETIME;
import static com.hedera.node.app.hapi.fees.usage.SingletonEstimatorUtils.ESTIMATOR_UTILS;
import static com.hedera.node.app.hapi.fees.usage.token.entities.TokenEntitySizes.TOKEN_ENTITY_SIZES;
import static com.hedera.node.app.hapi.utils.fee.FeeBuilder.BASIC_ENTITY_ID_SIZE;
import static com.hedera.node.app.hapi.utils.fee.FeeBuilder.LONG_SIZE;
import static com.hedera.node.app.hapi.utils.fee.FeeBuilder.getAccountKeyStorageSize;
import static com.hederahashgraph.api.proto.java.SubType.TOKEN_FUNGIBLE_COMMON;
import static com.hederahashgraph.api.proto.java.SubType.TOKEN_FUNGIBLE_COMMON_WITH_CUSTOM_FEES;
import static com.hederahashgraph.api.proto.java.SubType.TOKEN_NON_FUNGIBLE_UNIQUE;
import static com.hederahashgraph.api.proto.java.SubType.TOKEN_NON_FUNGIBLE_UNIQUE_WITH_CUSTOM_FEES;
import static com.hederahashgraph.api.proto.java.TokenType.NON_FUNGIBLE_UNIQUE;
import com.hedera.node.app.hapi.fees.usage.token.meta.TokenBurnMeta;
import com.hedera.node.app.hapi.fees.usage.token.meta.TokenCreateMeta;
import com.hedera.node.app.hapi.fees.usage.token.meta.TokenCreateMeta.Builder;
import com.hedera.node.app.hapi.fees.usage.token.meta.TokenFreezeMeta;
import com.hedera.node.app.hapi.fees.usage.token.meta.TokenMintMeta;
import com.hedera.node.app.hapi.fees.usage.token.meta.TokenPauseMeta;
import com.hedera.node.app.hapi.fees.usage.token.meta.TokenUnfreezeMeta;
import com.hedera.node.app.hapi.fees.usage.token.meta.TokenUnpauseMeta;
import com.hedera.node.app.hapi.fees.usage.token.meta.TokenWipeMeta;
import com.hederahashgraph.api.proto.java.Key;
import com.hederahashgraph.api.proto.java.SubType;
import com.hederahashgraph.api.proto.java.TokenCreateTransactionBody;
import com.hederahashgraph.api.proto.java.TokenWipeAccountTransactionBody;
import com.hederahashgraph.api.proto.java.TransactionBody;
import java.util.function.Function;
import java.util.function.IntSupplier;
import java.util.function.Predicate;

public enum TokenOpsUsageUtils {

    TOKEN_OPS_USAGE_UTILS;

    private static final int AMOUNT_REPR_BYTES = 8;

    public TokenCreateMeta tokenCreateUsageFrom(final TransactionBody txn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenMintMeta tokenMintUsageFrom(final TransactionBody txn, final SubType subType, final long expectedLifeTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenFreezeMeta tokenFreezeUsageFrom() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenUnfreezeMeta tokenUnfreezeUsageFrom() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenPauseMeta tokenPauseUsageFrom() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenUnpauseMeta tokenUnpauseUsageFrom() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenBurnMeta tokenBurnUsageFrom(final TransactionBody txn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenBurnMeta tokenBurnUsageFrom(final TransactionBody txn, final SubType subType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenWipeMeta tokenWipeUsageFrom(final TransactionBody txn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenWipeMeta tokenWipeUsageFrom(final TokenWipeAccountTransactionBody op) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenWipeMeta tokenWipeUsageFrom(final TokenWipeAccountTransactionBody op, final SubType subType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <R> R retrieveRawDataFrom(final SubType subType, final IntSupplier getDataForNFT, final TokenOpsProducer<R> producer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getTokenTxnBaseSize(final TransactionBody txn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> int keySizeIfPresent(final T body, final Predicate<T> check, final Function<T, Key> getter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
