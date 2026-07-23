// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.utils.fee;

import com.hederahashgraph.api.proto.java.CryptoCreateTransactionBody;
import com.hederahashgraph.api.proto.java.FeeComponents;
import com.hederahashgraph.api.proto.java.FeeData;
import com.hederahashgraph.api.proto.java.ResponseType;
import com.hederahashgraph.api.proto.java.TransactionBody;
import com.hederahashgraph.api.proto.java.TransactionRecord;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * This class includes methods for generating Fee Matrices and calculating Fee for Crypto related
 * Transactions and Query.
 */
@Singleton
public final class CryptoFeeBuilder extends FeeBuilder {

    @Inject
    public CryptoFeeBuilder() {
        /* No-op */
    }

    public static FeeData getCryptoCreateTxFeeMatrices(final TransactionBody txBody, final SigValueObj sigValObj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FeeData getCryptoDeleteTxFeeMatrices(final TransactionBody txBody, final SigValueObj sigValObj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * This method calculates total RAM Bytes (product of total bytes that will be stored in memory
     * and time till account expires).
     *
     * @param cryptoCreate the crypto create transaction body
     * @param crCreateSize the size of the crypto create transaction body
     * @return the total RAM Bytes for the given crypto create transaction body
     */
    private static long getCryptoRbs(final CryptoCreateTransactionBody cryptoCreate, final int crCreateSize) {
        final var seconds = cryptoCreate.hasAutoRenewPeriod() ? cryptoCreate.getAutoRenewPeriod().getSeconds() : 0L;
        return crCreateSize * seconds;
    }

    /**
     * Calculates the total bytes in a crypto create transaction body.
     *
     * @param cryptoCreate the crypto create transaction body
     * @return the total bytes in the given crypto create transaction body
     */
    private static int getCryptoCreateAccountBodyTxSize(final CryptoCreateTransactionBody cryptoCreate) {
        final var keySize = getAccountKeyStorageSize(cryptoCreate.getKey());
        final var newRealmAdminKeySize = cryptoCreate.hasNewRealmAdminKey() ? getAccountKeyStorageSize(cryptoCreate.getNewRealmAdminKey()) : 0;
        return keySize + BASIC_ACCOUNT_SIZE + newRealmAdminKeySize;
    }

    public static FeeData getCostTransactionRecordQueryFeeMatrices() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FeeData getTransactionRecordQueryFeeMatrices(final TransactionRecord transRecord, final ResponseType responseType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FeeData getCryptoAccountRecordsQueryFeeMatrices(final List<TransactionRecord> transRecords, final ResponseType responseType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FeeData getCostCryptoAccountRecordsQueryFeeMatrices() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FeeData getCostCryptoAccountInfoQueryFeeMatrices() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static int getAccountTransactionRecordSize(final TransactionRecord transRecord) {
        final var memoBytesSize = transRecord.getMemoBytes().size();
        final var accountAmountSize = transRecord.hasTransferList() ? transRecord.getTransferList().getAccountAmountsCount() * BASIC_ACCOUNT_AMT_SIZE : 0;
        return BASIC_TX_RECORD_SIZE + memoBytesSize + accountAmountSize;
    }
}
