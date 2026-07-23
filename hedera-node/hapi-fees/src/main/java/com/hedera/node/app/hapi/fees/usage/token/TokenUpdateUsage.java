// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.fees.usage.token;

import static com.hedera.node.app.hapi.fees.usage.EstimatorUtils.MAX_ENTITY_LIFETIME;
import static com.hedera.node.app.hapi.fees.usage.SingletonEstimatorUtils.ESTIMATOR_UTILS;
import static com.hedera.node.app.hapi.utils.fee.FeeBuilder.BASIC_ENTITY_ID_SIZE;
import com.hedera.node.app.hapi.fees.usage.TxnUsageEstimator;
import com.hedera.node.app.hapi.utils.fee.FeeBuilder;
import com.hederahashgraph.api.proto.java.AccountID;
import com.hederahashgraph.api.proto.java.FeeData;
import com.hederahashgraph.api.proto.java.Key;
import com.hederahashgraph.api.proto.java.TokenUpdateTransactionBody;
import com.hederahashgraph.api.proto.java.TransactionBody;
import java.util.Optional;

public class TokenUpdateUsage extends TokenTxnUsage<TokenUpdateUsage> {

    private int currentMemoLen;

    private int currentNameLen;

    private int currentSymbolLen;

    private long currentExpiry;

    private long currentMutableRb = 0;

    private boolean currentlyUsingAutoRenew = false;

    private TokenUpdateUsage(final TransactionBody tokenUpdateOp, final TxnUsageEstimator usageEstimator) {
        super(tokenUpdateOp, usageEstimator);
    }

    public static TokenUpdateUsage newEstimate(final TransactionBody tokenUpdateOp, final TxnUsageEstimator usageEstimator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    TokenUpdateUsage self() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenUpdateUsage givenCurrentAdminKey(final Optional<Key> adminKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenUpdateUsage givenCurrentWipeKey(final Optional<Key> wipeKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenUpdateUsage givenCurrentSupplyKey(final Optional<Key> supplyKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenUpdateUsage givenCurrentFreezeKey(final Optional<Key> freezeKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenUpdateUsage givenCurrentKycKey(final Optional<Key> kycKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenUpdateUsage givenCurrentFeeScheduleKey(final Optional<Key> feeScheduleKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenUpdateUsage givenCurrentPauseKey(final Optional<Key> pauseKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenUpdateUsage givenCurrentMemo(final String memo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenUpdateUsage givenCurrentName(final String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenUpdateUsage givenCurrentSymbol(final String symbol) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenUpdateUsage givenCurrentlyUsingAutoRenewAccount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenUpdateUsage givenCurrentExpiry(final long expiry) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FeeData get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private int noRbImpactBytes(final TokenUpdateTransactionBody op) {
        return ((op.getExpiry().getSeconds() > 0) ? AMOUNT_REPR_BYTES : 0) + ((op.getAutoRenewPeriod().getSeconds() > 0) ? AMOUNT_REPR_BYTES : 0) + (op.hasTreasury() ? BASIC_ENTITY_ID_SIZE : 0) + (op.hasAutoRenewAccount() ? BASIC_ENTITY_ID_SIZE : 0);
    }

    private boolean removesAutoRenewAccount(final TokenUpdateTransactionBody op) {
        return op.hasAutoRenewAccount() && designatesAccountRemoval(op.getAutoRenewAccount());
    }

    private boolean designatesAccountRemoval(final AccountID id) {
        return id.getShardNum() == 0 && id.getRealmNum() == 0 && id.getAccountNum() == 0 && id.getAlias().isEmpty();
    }

    private void updateCurrentRb(final long amount) {
        currentMutableRb += amount;
    }
}
