// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.fees.usage.token;

import static com.hedera.node.app.hapi.fees.usage.SingletonEstimatorUtils.ESTIMATOR_UTILS;
import static com.hedera.node.app.hapi.fees.usage.SingletonUsageProperties.USAGE_PROPERTIES;
import static com.hedera.node.app.hapi.fees.usage.token.entities.TokenEntitySizes.TOKEN_ENTITY_SIZES;
import static com.hedera.node.app.hapi.utils.fee.FeeBuilder.BASIC_ENTITY_ID_SIZE;
import static com.hedera.node.app.hapi.utils.fee.FeeBuilder.LONG_SIZE;
import com.hedera.node.app.hapi.fees.usage.BaseTransactionMeta;
import com.hedera.node.app.hapi.fees.usage.SigUsage;
import com.hedera.node.app.hapi.fees.usage.state.UsageAccumulator;
import com.hedera.node.app.hapi.fees.usage.token.meta.ExtantFeeScheduleContext;
import com.hedera.node.app.hapi.fees.usage.token.meta.FeeScheduleUpdateMeta;
import com.hedera.node.app.hapi.fees.usage.token.meta.TokenBurnMeta;
import com.hedera.node.app.hapi.fees.usage.token.meta.TokenCreateMeta;
import com.hedera.node.app.hapi.fees.usage.token.meta.TokenFreezeMeta;
import com.hedera.node.app.hapi.fees.usage.token.meta.TokenMintMeta;
import com.hedera.node.app.hapi.fees.usage.token.meta.TokenPauseMeta;
import com.hedera.node.app.hapi.fees.usage.token.meta.TokenUnfreezeMeta;
import com.hedera.node.app.hapi.fees.usage.token.meta.TokenUnpauseMeta;
import com.hedera.node.app.hapi.fees.usage.token.meta.TokenWipeMeta;
import com.hederahashgraph.api.proto.java.CustomFee;
import com.hederahashgraph.api.proto.java.SubType;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;

@Singleton
public final class TokenOpsUsage {

    /* Sizes of various fee types, _not_ including the collector entity id */
    private static final int FIXED_HBAR_REPR_SIZE = LONG_SIZE;

    private static final int FIXED_HTS_REPR_SIZE = LONG_SIZE + BASIC_ENTITY_ID_SIZE;

    private static final int FRACTIONAL_REPR_SIZE = 4 * LONG_SIZE;

    private static final int ROYALTY_NO_FALLBACK_REPR_SIZE = 2 * LONG_SIZE;

    private static final int ROYALTY_HBAR_FALLBACK_REPR_SIZE = ROYALTY_NO_FALLBACK_REPR_SIZE + FIXED_HBAR_REPR_SIZE;

    private static final int ROYALTY_HTS_FALLBACK_REPR_SIZE = ROYALTY_NO_FALLBACK_REPR_SIZE + FIXED_HTS_REPR_SIZE;

    public static final long LONG_BASIC_ENTITY_ID_SIZE = BASIC_ENTITY_ID_SIZE;

    @Inject
    public TokenOpsUsage() {
        /* No-op */
    }

    public void feeScheduleUpdateUsage(final SigUsage sigUsage, final BaseTransactionMeta baseMeta, final FeeScheduleUpdateMeta opMeta, final ExtantFeeScheduleContext ctx, final UsageAccumulator accumulator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int bytesNeededToRepr(final List<CustomFee> feeSchedule) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int bytesNeededToRepr(final int numFixedHbarFees, final int numFixedHtsFees, final int numFractionalFees, final int numRoyaltyNoFallbackFees, final int numRoyaltyHtsFallbackFees, final int numRoyaltyHbarFallbackFees) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void tokenCreateUsage(final SigUsage sigUsage, final BaseTransactionMeta baseMeta, final TokenCreateMeta tokenCreateMeta, final UsageAccumulator accumulator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void tokenBurnUsage(final SigUsage sigUsage, final BaseTransactionMeta baseMeta, final TokenBurnMeta tokenBurnMeta, final UsageAccumulator accumulator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void tokenMintUsage(final SigUsage sigUsage, final BaseTransactionMeta baseMeta, final TokenMintMeta tokenMintMeta, final UsageAccumulator accumulator, final SubType subType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void tokenWipeUsage(final SigUsage sigUsage, final BaseTransactionMeta baseMeta, final TokenWipeMeta tokenWipeMeta, final UsageAccumulator accumulator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void tokenFreezeUsage(final SigUsage sigUsage, final BaseTransactionMeta baseMeta, final TokenFreezeMeta tokenFreezeMeta, final UsageAccumulator accumulator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void tokenUnfreezeUsage(final SigUsage sigUsage, final BaseTransactionMeta baseMeta, final TokenUnfreezeMeta tokenUnfreezeMeta, final UsageAccumulator accumulator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void tokenPauseUsage(final SigUsage sigUsage, final BaseTransactionMeta baseMeta, final TokenPauseMeta tokenPauseMeta, final UsageAccumulator accumulator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void tokenUnpauseUsage(final SigUsage sigUsage, final BaseTransactionMeta baseMeta, final TokenUnpauseMeta tokenUnpauseMeta, final UsageAccumulator accumulator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private int plusCollectorSize(final int feeReprSize) {
        return feeReprSize + BASIC_ENTITY_ID_SIZE;
    }
}
