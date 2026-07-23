// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.utils.fee;

import com.hedera.node.app.hapi.utils.builder.RequestBuilder;
import com.hederahashgraph.api.proto.java.AccountID;
import com.hederahashgraph.api.proto.java.ConsensusUpdateTopicTransactionBody;
import com.hederahashgraph.api.proto.java.FeeComponents;
import com.hederahashgraph.api.proto.java.FeeData;
import com.hederahashgraph.api.proto.java.FixedCustomFee;
import com.hederahashgraph.api.proto.java.Key;
import com.hederahashgraph.api.proto.java.Timestamp;
import com.hederahashgraph.api.proto.java.TransactionBody;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.List;

/**
 * Fee builder for Consensus service transactions.
 */
public final class ConsensusServiceFeeBuilder extends FeeBuilder {

    private static final int FIXED_HBAR_REPR_SIZE = LONG_SIZE;

    private static final int FIXED_HTS_REPR_SIZE = LONG_SIZE + BASIC_ENTITY_ID_SIZE;

    private ConsensusServiceFeeBuilder() {
        throw new UnsupportedOperationException("Utility Class");
    }

    public static FeeData getConsensusCreateTopicFee(final TransactionBody txBody, final SigValueObj sigValObj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FeeData getConsensusUpdateTopicFee(final TransactionBody txBody, final long rbsIncrease, final SigValueObj sigValObj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static int getConsensusUpdateTopicTransactionBodySize(final ConsensusUpdateTopicTransactionBody updateTopicTxBody, final int variableSize) {
        // topicID
        int calcSize = BASIC_ENTITY_ID_SIZE + variableSize;
        if (updateTopicTxBody.hasExpirationTime()) {
            calcSize += LONG_SIZE;
        }
        if (updateTopicTxBody.hasAutoRenewPeriod()) {
            calcSize += LONG_SIZE;
        }
        return calcSize;
    }

    public static long getUpdateTopicRbsIncrease(final Timestamp txValidStartTimestamp, final Key oldAdminKey, final Key oldSubmitKey, final String oldMemo, final boolean hasOldAutoRenewAccount, final Timestamp oldExpirationTimeStamp, final ConsensusUpdateTopicTransactionBody updateTopicTxBody) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static long calculateRbsIncrease(final Timestamp txValidStartTimestamp, final long oldRamBytes, final Timestamp oldExpirationTimeStamp, final long newRamBytes, final Timestamp newExpirationTimeStamp) {
        final var txValidStart = RequestBuilder.convertProtoTimeStamp(txValidStartTimestamp);
        final var oldExpiration = RequestBuilder.convertProtoTimeStamp(oldExpirationTimeStamp);
        final var newExpiration = RequestBuilder.convertProtoTimeStamp(newExpirationTimeStamp);
        // RBS which has already been paid for.
        final var oldLifetime = Math.min(MAX_ENTITY_LIFETIME, Duration.between(txValidStart, oldExpiration).getSeconds());
        final var newLifetime = Math.min(MAX_ENTITY_LIFETIME, Duration.between(txValidStart, newExpiration).getSeconds());
        final var rbsRefund = oldRamBytes * oldLifetime;
        final var rbsCharge = newRamBytes * newLifetime;
        final var netRbs = rbsCharge - rbsRefund;
        return netRbs > 0 ? netRbs : 0;
    }

    public static FeeData getConsensusDeleteTopicFee(final TransactionBody txBody, final SigValueObj sigValObj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Given transaction specific additional rbh and bpt components, computes fee components for
     * node, network and services.
     */
    private static FeeData getTxFeeMatrices(final TransactionBody txBody, final SigValueObj sigValObj, final int txBodyDataSize, final long extraRbsServices, final long extraRbsNetwork) {
        final var feeComponentsBuilder = FeeComponents.newBuilder().setVpt(sigValObj.getTotalSigCount()).setSbh(0).setGas(0).setTv(0).setBpr(INT_SIZE).setSbpr(0);
        feeComponentsBuilder.setBpt(getCommonTransactionBodyBytes(txBody) + txBodyDataSize + sigValObj.getSignatureSize());
        feeComponentsBuilder.setRbh(getBaseTransactionRecordSize(txBody) * RECEIPT_STORAGE_TIME_SEC + extraRbsServices);
        final var rbsNetwork = getDefaultRbhNetworkSize() + extraRbsNetwork;
        return getFeeDataMatrices(feeComponentsBuilder.build(), sigValObj.getPayerAcctSigCount(), rbsNetwork);
    }

    public static int getTopicRamBytes(final int variableSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int computeVariableSizedFieldsUsage(final Key adminKey, final Key submitKey, final String memo, final boolean hasAutoRenewAccount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int bytesNeededToRepr(final List<FixedCustomFee> feeSchedule) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int bytesNeededToRepr(final int numFixedHbarFees, final int numFixedHtsFees) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static int plusCollectorSize(final int feeReprSize) {
        return feeReprSize + BASIC_ENTITY_ID_SIZE;
    }
}
