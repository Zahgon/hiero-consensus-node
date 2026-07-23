// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.utils.fee;

import com.google.protobuf.InvalidProtocolBufferException;
import com.hedera.node.app.hapi.utils.CommonUtils;
import com.hederahashgraph.api.proto.java.ContractFunctionResult;
import com.hederahashgraph.api.proto.java.ExchangeRate;
import com.hederahashgraph.api.proto.java.FeeComponents;
import com.hederahashgraph.api.proto.java.FeeData;
import com.hederahashgraph.api.proto.java.Key;
import com.hederahashgraph.api.proto.java.ResponseType;
import com.hederahashgraph.api.proto.java.Transaction;
import com.hederahashgraph.api.proto.java.TransactionBody;
import com.hederahashgraph.api.proto.java.TransactionRecord;
import java.math.BigInteger;
import java.util.List;

/**
 * This is the base class for building Fee Matrices and calculating the Total as well as specific
 * component Fee for a given Transaction or Query. It includes common methods which is used to
 * calculate Fee for Crypto, File and Smart Contracts Transactions and Query
 */
public class FeeBuilder {

    public static final long MAX_ENTITY_LIFETIME = 100L * 365L * 24L * 60L * 60L;

    public static final int LONG_SIZE = 8;

    public static final int FEE_MATRICES_CONST = 1;

    public static final int INT_SIZE = 4;

    public static final int BOOL_SIZE = 4;

    public static final long SOLIDITY_ADDRESS = 20;

    public static final int KEY_SIZE = 32;

    public static final int TX_HASH_SIZE = 48;

    public static final long RECEIPT_STORAGE_TIME_SEC = 180;

    public static final int THRESHOLD_STORAGE_TIME_SEC = 90000;

    public static final int FEE_DIVISOR_FACTOR = 1000;

    public static final int HRS_DIVISOR = 3600;

    public static final int BASIC_ENTITY_ID_SIZE = (3 * LONG_SIZE);

    public static final long BASIC_RICH_INSTANT_SIZE = (1L * LONG_SIZE) + INT_SIZE;

    public static final int BASIC_ACCOUNT_AMT_SIZE = BASIC_ENTITY_ID_SIZE + LONG_SIZE;

    public static final int BASIC_TX_ID_SIZE = BASIC_ENTITY_ID_SIZE + LONG_SIZE;

    public static final int EXCHANGE_RATE_SIZE = 2 * INT_SIZE + LONG_SIZE;

    // owner, spender ,
    public static final int CRYPTO_ALLOWANCE_SIZE = BASIC_ENTITY_ID_SIZE + INT_SIZE + LONG_SIZE;

    // amount
    // owner, tokenNum,
    public static final int TOKEN_ALLOWANCE_SIZE = BASIC_ENTITY_ID_SIZE + 2 * INT_SIZE + LONG_SIZE;

    // spender num, amount
    // owner, tokenNum,
    public static final int NFT_ALLOWANCE_SIZE = BASIC_ENTITY_ID_SIZE + 2 * INT_SIZE + BOOL_SIZE;

    // spender num, approvedForAll
    // owner, tokenID
    public static final int NFT_DELETE_ALLOWANCE_SIZE = 2 * BASIC_ENTITY_ID_SIZE;

    /**
     * Fields included: status, exchangeRate.
     */
    public static final int BASIC_RECEIPT_SIZE = INT_SIZE + 2 * EXCHANGE_RATE_SIZE;

    /**
     * Fields included: transactionID, nodeAccountID, transactionFee, transactionValidDuration,
     * generateRecord.
     */
    public static final int BASIC_TX_BODY_SIZE = BASIC_ENTITY_ID_SIZE + BASIC_TX_ID_SIZE + LONG_SIZE + (LONG_SIZE) + BOOL_SIZE;

    public static final int STATE_PROOF_SIZE = 2000;

    public static final int BASE_FILEINFO_SIZE = BASIC_ENTITY_ID_SIZE + LONG_SIZE + (LONG_SIZE) + BOOL_SIZE;

    public static final int BASIC_ACCOUNT_SIZE = 8 * LONG_SIZE + BOOL_SIZE;

    /**
     * Fields included: nodeTransactionPrecheckCode, responseType, cost.
     */
    public static final long BASIC_QUERY_RES_HEADER = 2L * INT_SIZE + LONG_SIZE;

    public static final long BASIC_QUERY_HEADER = 212L;

    public static final int BASIC_CONTRACT_CREATE_SIZE = BASIC_ENTITY_ID_SIZE + 6 * LONG_SIZE;

    public static final long BASIC_CONTRACT_INFO_SIZE = 2L * BASIC_ENTITY_ID_SIZE + SOLIDITY_ADDRESS + BASIC_TX_ID_SIZE;

    /**
     * Fields included in size: receipt (basic size), transactionHash, consensusTimestamp,
     * transactionID transactionFee.
     */
    public static final int BASIC_TX_RECORD_SIZE = BASIC_RECEIPT_SIZE + TX_HASH_SIZE + LONG_SIZE + BASIC_TX_ID_SIZE + LONG_SIZE;

    /**
     * Empty constructor for inheritance.
     */
    public FeeBuilder() {
        /* No-op */
    }

    public static long getComponentFeeInTinyCents(final FeeComponents componentCoefficients, final FeeComponents componentMetrics) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long getTotalFeeforRequest(final FeeData feeCoefficients, final FeeData componentMetrics, final ExchangeRate exchangeRate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FeeObject getFeeObject(final FeeData feeData, final FeeData feeMatrices, final ExchangeRate exchangeRate, final long multiplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FeeObject getFeeObject(final FeeData feeData, final FeeData feeMatrices, final ExchangeRate exchangeRate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long getCommonTransactionBodyBytes(final TransactionBody txBody) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int getAccountKeyStorageSize(final Key key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int[] calculateKeysMetadata(final Key key, final int[] count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FeeData getCostForQueryByIdOnly() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int getSignatureCount(final Transaction transaction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int getSignatureSize(final Transaction transaction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long getTinybarsFromTinyCents(final ExchangeRate exchangeRate, final long tinyCentsFee) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static long getAFromB(final long bAmount, final int aEquiv, final int bEquiv) {
        final var aMultiplier = BigInteger.valueOf(aEquiv);
        final var bDivisor = BigInteger.valueOf(bEquiv);
        return BigInteger.valueOf(bAmount).multiply(aMultiplier).divide(bDivisor).longValueExact();
    }

    public static FeeData getFeeDataMatrices(final FeeComponents feeComponents, final int payerVpt, final long rbsNetwork) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FeeData getQueryFeeDataMatrices(final FeeComponents feeComponents) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long getDefaultRbhNetworkSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int getBaseTransactionRecordSize(final TransactionBody txBody) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long getTxRecordUsageRbh(final TransactionRecord txRecord, final int timeInSeconds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int getHoursFromSec(final int valueInSeconds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int getTransactionRecordSize(final TransactionRecord txRecord) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int getContractFunctionSize(final ContractFunctionResult contFuncResult) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int getStateProofSize(final ResponseType responseType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static long calculateRbs(final TransactionBody txBody) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static long calculateBpt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
