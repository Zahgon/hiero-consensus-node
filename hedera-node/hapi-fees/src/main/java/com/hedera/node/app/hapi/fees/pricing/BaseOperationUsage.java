// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.fees.pricing;

import static com.hedera.node.app.hapi.fees.usage.token.TokenOpsUsageUtils.TOKEN_OPS_USAGE_UTILS;
import static com.hederahashgraph.api.proto.java.SubType.DEFAULT;
import static com.hederahashgraph.api.proto.java.SubType.SCHEDULE_CREATE_CONTRACT_CALL;
import static com.hederahashgraph.api.proto.java.SubType.TOKEN_FUNGIBLE_COMMON;
import static com.hederahashgraph.api.proto.java.SubType.TOKEN_NON_FUNGIBLE_UNIQUE;
import com.google.protobuf.ByteString;
import com.google.protobuf.Int32Value;
import com.google.protobuf.StringValue;
import com.hedera.node.app.hapi.fees.usage.BaseTransactionMeta;
import com.hedera.node.app.hapi.fees.usage.SigUsage;
import com.hedera.node.app.hapi.fees.usage.consensus.ConsensusOpsUsage;
import com.hedera.node.app.hapi.fees.usage.consensus.SubmitMessageMeta;
import com.hedera.node.app.hapi.fees.usage.contract.ExtantContractContext;
import com.hedera.node.app.hapi.fees.usage.crypto.CryptoApproveAllowanceMeta;
import com.hedera.node.app.hapi.fees.usage.crypto.CryptoCreateMeta;
import com.hedera.node.app.hapi.fees.usage.crypto.CryptoDeleteAllowanceMeta;
import com.hedera.node.app.hapi.fees.usage.crypto.CryptoOpsUsage;
import com.hedera.node.app.hapi.fees.usage.crypto.CryptoTransferMeta;
import com.hedera.node.app.hapi.fees.usage.crypto.CryptoUpdateMeta;
import com.hedera.node.app.hapi.fees.usage.crypto.ExtantCryptoContext;
import com.hedera.node.app.hapi.fees.usage.file.FileAppendMeta;
import com.hedera.node.app.hapi.fees.usage.file.FileOpsUsage;
import com.hedera.node.app.hapi.fees.usage.schedule.ScheduleOpsUsage;
import com.hedera.node.app.hapi.fees.usage.state.UsageAccumulator;
import com.hedera.node.app.hapi.fees.usage.token.TokenOpsUsage;
import com.hedera.node.app.hapi.fees.usage.token.meta.ExtantFeeScheduleContext;
import com.hedera.node.app.hapi.fees.usage.token.meta.FeeScheduleUpdateMeta;
import com.hedera.node.app.hapi.fees.usage.util.UtilOpsUsage;
import com.hedera.node.app.hapi.fees.usage.util.UtilPrngMeta;
import com.hederahashgraph.api.proto.java.AccountAmount;
import com.hederahashgraph.api.proto.java.AccountID;
import com.hederahashgraph.api.proto.java.ContractCallTransactionBody;
import com.hederahashgraph.api.proto.java.ContractID;
import com.hederahashgraph.api.proto.java.CryptoAllowance;
import com.hederahashgraph.api.proto.java.CryptoApproveAllowanceTransactionBody;
import com.hederahashgraph.api.proto.java.CryptoCreateTransactionBody;
import com.hederahashgraph.api.proto.java.CryptoDeleteAllowanceTransactionBody;
import com.hederahashgraph.api.proto.java.CryptoTransferTransactionBody;
import com.hederahashgraph.api.proto.java.CryptoUpdateTransactionBody;
import com.hederahashgraph.api.proto.java.CustomFee;
import com.hederahashgraph.api.proto.java.Duration;
import com.hederahashgraph.api.proto.java.FixedFee;
import com.hederahashgraph.api.proto.java.HederaFunctionality;
import com.hederahashgraph.api.proto.java.Key;
import com.hederahashgraph.api.proto.java.NftRemoveAllowance;
import com.hederahashgraph.api.proto.java.SchedulableTransactionBody;
import com.hederahashgraph.api.proto.java.ScheduleCreateTransactionBody;
import com.hederahashgraph.api.proto.java.SignatureMap;
import com.hederahashgraph.api.proto.java.SignaturePair;
import com.hederahashgraph.api.proto.java.SubType;
import com.hederahashgraph.api.proto.java.Timestamp;
import com.hederahashgraph.api.proto.java.TokenBurnTransactionBody;
import com.hederahashgraph.api.proto.java.TokenCreateTransactionBody;
import com.hederahashgraph.api.proto.java.TokenID;
import com.hederahashgraph.api.proto.java.TokenMintTransactionBody;
import com.hederahashgraph.api.proto.java.TokenType;
import com.hederahashgraph.api.proto.java.TokenWipeAccountTransactionBody;
import com.hederahashgraph.api.proto.java.TransactionBody;
import com.hederahashgraph.api.proto.java.TransactionID;
import com.hederahashgraph.api.proto.java.TransferList;
import com.hederahashgraph.api.proto.java.UtilPrngTransactionBody;
import java.time.Instant;
import java.util.Collections;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Provides the resource usage of the "base configuration" for each Hedera operation.
 *
 * <p>The base configuration of an operation is usually the cheapest version of the operation that
 * still does something useful. (For example, the base CryptoTransfer adjusts only two ℏ accounts
 * using one signature, the base TokenFeeScheduleUpdate adds a single custom HTS fee to a token,
 * etc.)
 */
public class BaseOperationUsage {

    static final Logger log = LogManager.getLogger(BaseOperationUsage.class);

    public static final int CANONICAL_NUM_CONTRACT_KV_PAIRS = 64;

    public static final long THREE_MONTHS_IN_SECONDS = 7776000L;

    private static final ByteString CANONICAL_SIG = ByteString.copyFromUtf8("0123456789012345678901234567890123456789012345678901234567890123");

    private static final List<Long> SINGLE_SERIAL_NUM = List.of(1L);

    private static final ByteString CANONICAL_NFT_METADATA = ByteString.copyFromUtf8("0123456789012345678901234567890123456789012345678901234567890123456789012345678901234567890123456789");

    private static final SignatureMap ONE_PAIR_SIG_MAP = SignatureMap.newBuilder().addSigPair(SignaturePair.newBuilder().setPubKeyPrefix(ByteString.copyFromUtf8("a")).setEd25519(CANONICAL_SIG)).build();

    private static final SignatureMap TWO_PAIR_SIG_MAP = SignatureMap.newBuilder().addSigPair(SignaturePair.newBuilder().setPubKeyPrefix(ByteString.copyFromUtf8("a")).setEd25519(CANONICAL_SIG)).addSigPair(SignaturePair.newBuilder().setPubKeyPrefix(ByteString.copyFromUtf8("b")).setEd25519(CANONICAL_SIG)).build();

    private static final SignatureMap FOUR_PAIR_SIG_MAP = SignatureMap.newBuilder().addSigPair(SignaturePair.newBuilder().setPubKeyPrefix(ByteString.copyFromUtf8("a")).setEd25519(CANONICAL_SIG)).addSigPair(SignaturePair.newBuilder().setPubKeyPrefix(ByteString.copyFromUtf8("b")).setEd25519(CANONICAL_SIG)).addSigPair(SignaturePair.newBuilder().setPubKeyPrefix(ByteString.copyFromUtf8("c")).setEd25519(CANONICAL_SIG)).addSigPair(SignaturePair.newBuilder().setPubKeyPrefix(ByteString.copyFromUtf8("d")).setEd25519(CANONICAL_SIG)).build();

    private static final SigUsage SINGLE_SIG_USAGE = new SigUsage(1, ONE_PAIR_SIG_MAP.getSerializedSize(), 1);

    private static final SigUsage DUAL_SIG_USAGE = new SigUsage(2, TWO_PAIR_SIG_MAP.getSerializedSize(), 1);

    private static final SigUsage QUAD_SIG_USAGE = new SigUsage(4, FOUR_PAIR_SIG_MAP.getSerializedSize(), 1);

    private static final BaseTransactionMeta NO_MEMO_AND_NO_EXPLICIT_XFERS = new BaseTransactionMeta(0, 0);

    private static final Key A_KEY = Key.newBuilder().setEd25519(ByteString.copyFromUtf8("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa")).build();

    private static final AccountID AN_ACCOUNT = AccountID.newBuilder().setAccountNum(1_234L).build();

    private static final String A_TOKEN_NAME = "012345678912";

    private static final String A_TOKEN_SYMBOL = "ABCD";

    private static final String BLANK_MEMO = "";

    private static final TokenOpsUsage TOKEN_OPS_USAGE = new TokenOpsUsage();

    private static final ConsensusOpsUsage CONSENSUS_OPS_USAGE = new ConsensusOpsUsage();

    private static final CryptoOpsUsage CRYPTO_OPS_USAGE = new CryptoOpsUsage();

    private static final FileOpsUsage FILE_OPS_USAGE = new FileOpsUsage();

    private static final ScheduleOpsUsage SCHEDULE_OPS_USAGE = new ScheduleOpsUsage();

    private static final UtilOpsUsage UTIL_OPS_USAGE = new UtilOpsUsage();

    UsageAccumulator baseUsageFor(final HederaFunctionality function, final SubType type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    UsageAccumulator contractAutoRenew() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    UsageAccumulator utilPrng() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    UsageAccumulator cryptoCreate(final int autoAssocSlots) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    UsageAccumulator cryptoApproveAllowance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    UsageAccumulator cryptoDeleteAllowance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    UsageAccumulator cryptoUpdate(final int newAutoAssocSlots) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    UsageAccumulator fileAppend() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    UsageAccumulator tokenFreezeAccount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    UsageAccumulator tokenUnfreezeAccount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    UsageAccumulator tokenPause() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    UsageAccumulator tokenUnpause() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    UsageAccumulator uniqueTokenBurn() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    UsageAccumulator fungibleCommonTokenBurn() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    UsageAccumulator uniqueTokenMint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    UsageAccumulator fungibleCommonTokenMint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    UsageAccumulator uniqueTokenWipe() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    UsageAccumulator fungibleCommonTokenWipe() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    UsageAccumulator fungibleTokenCreateWithCustomFees() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    UsageAccumulator fungibleTokenCreate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    UsageAccumulator uniqueTokenCreate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    UsageAccumulator uniqueTokenCreateWithCustomFees() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    UsageAccumulator submitMessage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    UsageAccumulator feeScheduleUpdate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    UsageAccumulator hbarCryptoTransfer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    UsageAccumulator htsCryptoTransfer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    UsageAccumulator htsCryptoTransferWithCustomFee() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    UsageAccumulator nftCryptoTransfer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    UsageAccumulator nftCryptoTransferWithCustomFee() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    UsageAccumulator scheduleCreate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    UsageAccumulator scheduleCreateWithContractCall() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
