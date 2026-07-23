// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.utils.builder;

import com.google.common.base.Strings;
import com.google.protobuf.ByteString;
import com.hederahashgraph.api.proto.java.AccountAmount;
import com.hederahashgraph.api.proto.java.AccountID;
import com.hederahashgraph.api.proto.java.ContractCallLocalQuery;
import com.hederahashgraph.api.proto.java.ContractCallTransactionBody;
import com.hederahashgraph.api.proto.java.ContractCreateTransactionBody;
import com.hederahashgraph.api.proto.java.ContractGetBytecodeQuery;
import com.hederahashgraph.api.proto.java.ContractGetInfoQuery;
import com.hederahashgraph.api.proto.java.ContractGetRecordsQuery;
import com.hederahashgraph.api.proto.java.ContractID;
import com.hederahashgraph.api.proto.java.ContractUpdateTransactionBody;
import com.hederahashgraph.api.proto.java.CryptoCreateTransactionBody;
import com.hederahashgraph.api.proto.java.CryptoGetAccountBalanceQuery;
import com.hederahashgraph.api.proto.java.CryptoGetAccountRecordsQuery;
import com.hederahashgraph.api.proto.java.CryptoGetInfoQuery;
import com.hederahashgraph.api.proto.java.CryptoGetLiveHashQuery;
import com.hederahashgraph.api.proto.java.CryptoTransferTransactionBody;
import com.hederahashgraph.api.proto.java.CryptoUpdateTransactionBody;
import com.hederahashgraph.api.proto.java.Duration;
import com.hederahashgraph.api.proto.java.ExchangeRate;
import com.hederahashgraph.api.proto.java.ExchangeRateSet;
import com.hederahashgraph.api.proto.java.FileAppendTransactionBody;
import com.hederahashgraph.api.proto.java.FileCreateTransactionBody;
import com.hederahashgraph.api.proto.java.FileDeleteTransactionBody;
import com.hederahashgraph.api.proto.java.FileGetContentsQuery;
import com.hederahashgraph.api.proto.java.FileGetInfoQuery;
import com.hederahashgraph.api.proto.java.FileID;
import com.hederahashgraph.api.proto.java.FileUpdateTransactionBody;
import com.hederahashgraph.api.proto.java.GetBySolidityIDQuery;
import com.hederahashgraph.api.proto.java.Key;
import com.hederahashgraph.api.proto.java.KeyList;
import com.hederahashgraph.api.proto.java.LiveHash;
import com.hederahashgraph.api.proto.java.NftTransfer;
import com.hederahashgraph.api.proto.java.Query;
import com.hederahashgraph.api.proto.java.QueryHeader;
import com.hederahashgraph.api.proto.java.ResponseCodeEnum;
import com.hederahashgraph.api.proto.java.ResponseHeader;
import com.hederahashgraph.api.proto.java.ResponseType;
import com.hederahashgraph.api.proto.java.SignedTransaction;
import com.hederahashgraph.api.proto.java.Timestamp;
import com.hederahashgraph.api.proto.java.TimestampSeconds;
import com.hederahashgraph.api.proto.java.TokenID;
import com.hederahashgraph.api.proto.java.TokenTransferList;
import com.hederahashgraph.api.proto.java.Transaction;
import com.hederahashgraph.api.proto.java.TransactionBody;
import com.hederahashgraph.api.proto.java.TransactionGetFastRecordQuery;
import com.hederahashgraph.api.proto.java.TransactionGetReceiptQuery;
import com.hederahashgraph.api.proto.java.TransactionGetRecordQuery;
import com.hederahashgraph.api.proto.java.TransactionID;
import com.hederahashgraph.api.proto.java.TransactionReceipt;
import com.hederahashgraph.api.proto.java.TransactionRecord;
import com.hederahashgraph.api.proto.java.TransferList;
import java.time.Instant;
import java.util.List;

public final class RequestBuilder {

    private RequestBuilder() {
        throw new UnsupportedOperationException("Utility Class");
    }

    public static Transaction getCreateAccountBuilder(Long payerAccountNum, Long payerRealmNum, Long payerShardNum, Long nodeAccountNum, Long nodeRealmNum, Long nodeShardNum, long transactionFee, Timestamp startTime, Duration transactionDuration, boolean generateRecord, String memo, List<Key> keyList, long initBal, long sendRecordThreshold, long receiveRecordThreshold, boolean receiverSign, Duration autoRenew) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Transaction getCreateAccountBuilder(Long payerAccountNum, Long payerRealmNum, Long payerShardNum, Long nodeAccountNum, Long nodeRealmNum, Long nodeShardNum, long transactionFee, Timestamp startTime, Duration transactionDuration, boolean generateRecord, String memo, Key key, long initBal, long sendRecordThreshold, long receiveRecordThreshold, boolean receiverSign, Duration autoRenew) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Transaction getAccountUpdateRequest(AccountID accountID, Long payerAccountNum, Long payerRealmNum, Long payerShardNum, Long nodeAccountNum, Long nodeRealmNum, Long nodeShardNum, long transactionFee, Timestamp startTime, Duration transactionDuration, boolean generateRecord, String memo, Duration autoRenew) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Transaction getAccountUpdateRequest(Long payerAccountNum, Long payerRealmNum, Long payerShardNum, Long nodeAccountNum, Long nodeRealmNum, Long nodeShardNum, long transactionFee, Timestamp startTime, Duration transactionDuration, boolean generateRecord, String memo, CryptoUpdateTransactionBody cryptoUpdate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static TransactionBody.Builder getTransactionBody(Long payerAccountNum, Long payerRealmNum, Long payerShardNum, Long nodeAccountNum, Long nodeRealmNum, Long nodeShardNum, long transactionFee, Timestamp timestamp, Duration transactionDuration, boolean generateRecord, String memo) {
        AccountID payerAccountID = getAccountIdBuild(payerAccountNum, payerRealmNum, payerShardNum);
        AccountID nodeAccountID = getAccountIdBuild(nodeAccountNum, nodeRealmNum, nodeShardNum);
        return getTxBodyBuilder(transactionFee, timestamp, transactionDuration, generateRecord, memo, payerAccountID, nodeAccountID);
    }

    public static TransactionBody.Builder getTxBodyBuilder(long transactionFee, Timestamp timestamp, Duration transactionDuration, boolean generateRecord, String memo, AccountID payerAccountID, AccountID nodeAccountID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static AccountID getAccountIdBuild(Long accountNum, Long realmNum, Long shardNum) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static AccountID getAccountIdBuild(ByteString alias, Long realmNum, Long shardNum) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FileID getFileIdBuild(Long accountNum, Long realmNum, Long shardNum) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ContractID getContractIdBuild(Long accountNum, Long realmNum, Long shardNum) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TransactionID getTransactionID(Timestamp timestamp, AccountID payerAccountID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TransactionRecord.Builder getTransactionRecord(long txFee, String memo, TransactionID transactionID, Timestamp consensusTime, TransactionReceipt receipt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Timestamp getTimestamp(Instant instant) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Duration getDuration(long seconds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Query getCryptoGetInfoQuery(AccountID accountID, Transaction transaction, ResponseType responseType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Query getCryptoGetBalanceQuery(AccountID accountID, Transaction transaction, ResponseType responseType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Query getFileContentQuery(FileID fileID, Transaction transaction, ResponseType responseType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Query getTransactionGetRecordQuery(TransactionID transactionID, Transaction transaction, ResponseType responseType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Query getAccountRecordsQuery(AccountID accountID, Transaction transaction, ResponseType responseType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Query getAccountLiveHashQuery(AccountID accountID, byte[] hash, Transaction transaction, ResponseType responseType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Query getContractRecordsQuery(ContractID contractID, Transaction transaction, ResponseType responseType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Transaction getFileCreateBuilder(Long payerAccountNum, Long payerRealmNum, Long payerShardNum, Long nodeAccountNum, Long nodeRealmNum, Long nodeShardNum, long transactionFee, Timestamp timestamp, Duration transactionDuration, boolean generateRecord, String memo, ByteString fileData, Timestamp fileExpirationTime, List<Key> waclKeyList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Transaction getFileAppendBuilder(Long payerAccountNum, Long payerRealmNum, Long payerShardNum, Long nodeAccountNum, Long nodeRealmNum, Long nodeShardNum, long transactionFee, Timestamp timestamp, Duration transactionDuration, boolean generateRecord, String memo, ByteString fileData, FileID fileId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Transaction getFileUpdateBuilder(Long payerAccountNum, Long payerRealmNum, Long payerShardNum, Long nodeAccountNum, Long nodeRealmNum, Long nodeShardNum, long transactionFee, Timestamp timestamp, Timestamp fileExpTime, Duration transactionDuration, boolean generateRecord, String memo, ByteString data, FileID fid, KeyList keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Transaction getFileDeleteBuilder(final Long payerAccountNum, final Long payerRealmNum, final Long payerShardNum, final Long nodeAccountNum, final Long nodeRealmNum, final Long nodeShardNum, final long transactionFee, final Timestamp timestamp, final Duration transactionDuration, final boolean generateRecord, final String memo, final FileID fileID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Query getFileGetContentBuilder(Transaction payment, FileID fileID, ResponseType responseType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Query getFileGetInfoBuilder(Transaction payment, FileID fileID, ResponseType responseType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Timestamp getExpirationTime(Instant startTime, Duration autoRenewalTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Instant convertProtoTimeStamp(Timestamp timestamp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ResponseHeader getResponseHeader(ResponseCodeEnum code, long cost, ResponseType type, ByteString stateProof) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Transaction getCreateContractRequest(Long payerAccountNum, Long payerRealmNum, Long payerShardNum, Long nodeAccountNum, Long nodeRealmNum, Long nodeShardNum, long transactionFee, Timestamp timestamp, Duration txDuration, boolean generateRecord, String txMemo, long gas, FileID fileId, ByteString constructorParameters, long initialBalance, Duration autoRenewalPeriod, String contractMemo, Key adminKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Transaction getHbarCryptoTransferRequestToAlias(Long payerAccountNum, Long payerRealmNum, Long payerShardNum, Long nodeAccountNum, Long nodeRealmNum, Long nodeShardNum, long transactionFee, Timestamp timestamp, Duration transactionDuration, boolean generateRecord, String memo, Long senderActNum, Long amountSend, ByteString receivingAlias, Long amountReceived) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Transaction getTokenTransferRequestToAlias(Long payerAccountNum, Long payerRealmNum, Long payerShardNum, Long nodeAccountNum, Long nodeRealmNum, Long nodeShardNum, long transactionFee, Timestamp timestamp, Duration transactionDuration, boolean generateRecord, String memo, Long senderActNum, Long tokenNum, Long amountSend, ByteString receivingAlias, Long amountReceived) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Transaction getCryptoTransferRequest(Long payerAccountNum, Long payerRealmNum, Long payerShardNum, Long nodeAccountNum, Long nodeRealmNum, Long nodeShardNum, long transactionFee, Timestamp timestamp, Duration transactionDuration, boolean generateRecord, String memo, TransferList transferList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Transaction getCryptoTransferRequest(Long payerAccountNum, Long payerRealmNum, Long payerShardNum, Long nodeAccountNum, Long nodeRealmNum, Long nodeShardNum, long transactionFee, Timestamp timestamp, Duration transactionDuration, boolean generateRecord, String memo, Long senderActNum, Long amountSend, Long receiverAcctNum, Long amountReceived) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Transaction getTokenTransferRequest(Long payerAccountNum, Long payerRealmNum, Long payerShardNum, Long nodeAccountNum, Long nodeRealmNum, Long nodeShardNum, long transactionFee, Timestamp timestamp, Duration transactionDuration, boolean generateRecord, String memo, TokenTransferList tokenTransferList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TransactionGetReceiptQuery getTransactionGetReceiptQuery(TransactionID transactionID, ResponseType responseType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TransactionGetFastRecordQuery getFastTransactionRecordQuery(TransactionID transactionID, ResponseType responseType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LiveHash getLiveHash(AccountID accountIdBuild, Duration transactionDuration, KeyList keyList, byte[] hash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Transaction getContractCallRequest(Long payerAccountNum, Long payerRealmNum, Long payerShardNum, Long nodeAccountNum, Long nodeRealmNum, Long nodeShardNum, long transactionFee, Timestamp timestamp, Duration txDuration, long gas, ContractID contractId, ByteString functionData, long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Query getContractCallLocalQuery(ContractID contractId, long gas, ByteString functionData, long maxResultSize, Transaction transaction, ResponseType responseType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TransactionReceipt getTransactionReceipt(AccountID accountID, ResponseCodeEnum status, ExchangeRateSet exchangeRateSet) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TransactionReceipt getTransactionReceipt(ResponseCodeEnum status, ExchangeRateSet exchangeRateSet) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TransactionReceipt getTransactionReceipt(FileID fileID, ResponseCodeEnum status, ExchangeRateSet exchangeRateSet) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TransactionReceipt getTransactionReceipt(ContractID contractID, ResponseCodeEnum status, ExchangeRateSet exchangeRateSet) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TransactionReceipt getTransactionReceipt(ResponseCodeEnum status) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Query getContractGetInfoQuery(ContractID contractId, Transaction transaction, ResponseType responseType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Query getContractGetBytecodeQuery(ContractID contractId, Transaction transaction, ResponseType responseType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Transaction getContractUpdateRequest(AccountID payerAccount, AccountID nodeAccount, long transactionFee, Timestamp startTime, Duration transactionDuration, boolean generateRecord, String memo, ContractID contractId, Duration autoRenewPeriod, Key adminKey, AccountID proxyAccount, Timestamp expirationTime, String contractMemo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Query getBySolidityIdQuery(final String solidityId, final Transaction transaction, final ResponseType responseType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ExchangeRate getExchangeRateBuilder(int hbarEquivalent, int centEquivalent, long expirationSeconds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ExchangeRateSet getExchangeRateSetBuilder(int currentHbarEquivalent, int currentCentEquivalent, long currentExpirationSeconds, int nextHbarEquivalent, int nextCentEquivalent, long nextExpirationSeconds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Transaction getAsTransaction(ByteString bodyBytes) {
        return Transaction.newBuilder().setSignedTransactionBytes(SignedTransaction.newBuilder().setBodyBytes(bodyBytes).build().toByteString()).build();
    }
}
