// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.fees.usage.crypto;

import static com.hedera.node.app.hapi.fees.usage.SingletonEstimatorUtils.ESTIMATOR_UTILS;
import static com.hedera.node.app.hapi.fees.usage.SingletonUsageProperties.USAGE_PROPERTIES;
import static com.hedera.node.app.hapi.fees.usage.crypto.CryptoContextUtils.getChangedTokenKeys;
import static com.hedera.node.app.hapi.fees.usage.crypto.entities.CryptoEntitySizes.CRYPTO_ENTITY_SIZES;
import static com.hedera.node.app.hapi.fees.usage.token.entities.TokenEntitySizes.TOKEN_ENTITY_SIZES;
import static com.hedera.node.app.hapi.utils.fee.FeeBuilder.BASIC_ENTITY_ID_SIZE;
import static com.hedera.node.app.hapi.utils.fee.FeeBuilder.BOOL_SIZE;
import static com.hedera.node.app.hapi.utils.fee.FeeBuilder.CRYPTO_ALLOWANCE_SIZE;
import static com.hedera.node.app.hapi.utils.fee.FeeBuilder.INT_SIZE;
import static com.hedera.node.app.hapi.utils.fee.FeeBuilder.LONG_SIZE;
import static com.hedera.node.app.hapi.utils.fee.FeeBuilder.NFT_ALLOWANCE_SIZE;
import static com.hedera.node.app.hapi.utils.fee.FeeBuilder.TOKEN_ALLOWANCE_SIZE;
import static com.hedera.node.app.hapi.utils.fee.FeeBuilder.getAccountKeyStorageSize;
import com.hedera.node.app.hapi.fees.usage.BaseTransactionMeta;
import com.hedera.node.app.hapi.fees.usage.EstimatorFactory;
import com.hedera.node.app.hapi.fees.usage.QueryUsage;
import com.hedera.node.app.hapi.fees.usage.SigUsage;
import com.hedera.node.app.hapi.fees.usage.TxnUsageEstimator;
import com.hedera.node.app.hapi.fees.usage.state.UsageAccumulator;
import com.hederahashgraph.api.proto.java.FeeData;
import com.hederahashgraph.api.proto.java.Query;
import com.hederahashgraph.api.proto.java.ResponseType;
import java.nio.charset.StandardCharsets;
import java.util.function.Function;
import javax.inject.Inject;
import javax.inject.Singleton;

@Singleton
public class CryptoOpsUsage {

    private static final long LONG_BASIC_ENTITY_ID_SIZE = BASIC_ENTITY_ID_SIZE;

    public static final long LONG_ACCOUNT_AMOUNT_BYTES = USAGE_PROPERTIES.accountAmountBytes();

    public static final long CREATE_SLOT_MULTIPLIER = 1228;

    public static final long UPDATE_SLOT_MULTIPLIER = 24000;

    public static final long HOUR_TO_SECOND_MULTIPLIER = 3600L;

    public static EstimatorFactory txnEstimateFactory = TxnUsageEstimator::new;

    static Function<ResponseType, QueryUsage> queryEstimateFactory = QueryUsage::new;

    @Inject
    public CryptoOpsUsage() {
        // Default constructor
    }

    public void cryptoTransferUsage(final SigUsage sigUsage, final CryptoTransferMeta xferMeta, final BaseTransactionMeta baseMeta, final UsageAccumulator accumulator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FeeData cryptoInfoUsage(final Query cryptoInfoReq, final ExtantCryptoContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FeeData accountDetailsUsage(final Query accountDetailsReq, final ExtantCryptoContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private FeeData getUsage(final QueryUsage estimate, final ExtantCryptoContext ctx) {
        estimate.addTb(BASIC_ENTITY_ID_SIZE);
        long extraRb = 0;
        extraRb += ctx.currentMemo().getBytes(StandardCharsets.UTF_8).length;
        extraRb += getAccountKeyStorageSize(ctx.currentKey());
        if (ctx.currentlyHasProxy()) {
            extraRb += BASIC_ENTITY_ID_SIZE;
        }
        extraRb += ctx.currentNumTokenRels() * TOKEN_ENTITY_SIZES.bytesUsedPerAccountRelationship();
        estimate.addRb(CRYPTO_ENTITY_SIZES.fixedBytesInAccountRepr() + extraRb);
        return estimate.get();
    }

    public long cryptoAutoRenewRb(final ExtantCryptoContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void cryptoUpdateUsage(final SigUsage sigUsage, final BaseTransactionMeta baseMeta, final CryptoUpdateMeta cryptoUpdateMeta, final ExtantCryptoContext ctx, final UsageAccumulator accumulator, final long explicitAutoAssocSlotLifetime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void cryptoCreateUsage(final SigUsage sigUsage, final BaseTransactionMeta baseMeta, final CryptoCreateMeta cryptoCreateMeta, final UsageAccumulator accumulator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void cryptoApproveAllowanceUsage(final SigUsage sigUsage, final BaseTransactionMeta baseMeta, final CryptoApproveAllowanceMeta cryptoApproveMeta, final ExtantCryptoContext ctx, final UsageAccumulator accumulator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void cryptoDeleteAllowanceUsage(final SigUsage sigUsage, final BaseTransactionMeta baseMeta, final CryptoDeleteAllowanceMeta cryptoDeleteAllowanceMeta, final UsageAccumulator accumulator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private long getNewBytes(final CryptoApproveAllowanceMeta cryptoApproveMeta, final ExtantCryptoContext ctx) {
        long newTotalBytes = 0;
        newTotalBytes += cryptoApproveMeta.getCryptoAllowancesCount() * CRYPTO_ALLOWANCE_SIZE;
        final var newTokenKeys = getChangedTokenKeys(cryptoApproveMeta.getTokenAllowances().keySet(), ctx.currentTokenAllowances().keySet());
        newTotalBytes += newTokenKeys * TOKEN_ALLOWANCE_SIZE;
        final var newApproveForAllNfts = getChangedTokenKeys(cryptoApproveMeta.getNftAllowances(), ctx.currentNftAllowances());
        newTotalBytes += newApproveForAllNfts * NFT_ALLOWANCE_SIZE;
        return newTotalBytes;
    }
}
