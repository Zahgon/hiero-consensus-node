// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.workflows.handle.record;

import static com.hedera.hapi.node.base.ResponseCodeEnum.IDENTICAL_SCHEDULE_ALREADY_CREATED;
import static com.hedera.hapi.node.base.ResponseCodeEnum.REVERTED_SUCCESS;
import static com.hedera.node.app.service.token.impl.comparator.TokenComparators.PENDING_AIRDROP_ID_COMPARATOR;
import static com.hedera.node.app.spi.workflows.record.StreamBuilder.SignedTxCustomizer.NOOP_SIGNED_TX_CUSTOMIZER;
import static com.hedera.node.app.state.logging.TransactionStateLogger.logEndTransactionRecord;
import static java.util.Collections.emptyList;
import static java.util.Collections.emptySet;
import static java.util.Objects.requireNonNull;
import static org.hiero.hapi.fees.HighVolumePricingCalculator.DEFAULT_HIGH_VOLUME_MULTIPLIER;
import com.hedera.hapi.block.stream.output.StateChange;
import com.hedera.hapi.block.stream.trace.ContractSlotUsage;
import com.hedera.hapi.block.stream.trace.EvmTransactionLog;
import com.hedera.hapi.block.stream.trace.ExecutedInitcode;
import com.hedera.hapi.node.base.AccountAmount;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.ContractID;
import com.hedera.hapi.node.base.FileID;
import com.hedera.hapi.node.base.HederaFunctionality;
import com.hedera.hapi.node.base.ResponseCodeEnum;
import com.hedera.hapi.node.base.ScheduleID;
import com.hedera.hapi.node.base.Timestamp;
import com.hedera.hapi.node.base.TokenAssociation;
import com.hedera.hapi.node.base.TokenID;
import com.hedera.hapi.node.base.TokenTransferList;
import com.hedera.hapi.node.base.TokenType;
import com.hedera.hapi.node.base.TopicID;
import com.hedera.hapi.node.base.Transaction;
import com.hedera.hapi.node.base.TransactionID;
import com.hedera.hapi.node.base.TransferList;
import com.hedera.hapi.node.contract.ContractFunctionResult;
import com.hedera.hapi.node.contract.ContractNonceInfo;
import com.hedera.hapi.node.contract.EvmTransactionResult;
import com.hedera.hapi.node.transaction.AssessedCustomFee;
import com.hedera.hapi.node.transaction.ExchangeRateSet;
import com.hedera.hapi.node.transaction.PendingAirdropRecord;
import com.hedera.hapi.node.transaction.SignedTransaction;
import com.hedera.hapi.node.transaction.TransactionBody;
import com.hedera.hapi.node.transaction.TransactionReceipt;
import com.hedera.hapi.node.transaction.TransactionRecord;
import com.hedera.hapi.streams.ContractAction;
import com.hedera.hapi.streams.ContractActions;
import com.hedera.hapi.streams.ContractBytecode;
import com.hedera.hapi.streams.ContractStateChanges;
import com.hedera.hapi.streams.TransactionSidecarRecord;
import com.hedera.hapi.util.HapiUtils;
import com.hedera.node.app.service.addressbook.impl.records.NodeCreateStreamBuilder;
import com.hedera.node.app.service.addressbook.impl.records.RegisteredNodeCreateStreamBuilder;
import com.hedera.node.app.service.consensus.impl.records.ConsensusCreateTopicStreamBuilder;
import com.hedera.node.app.service.consensus.impl.records.ConsensusSubmitMessageStreamBuilder;
import com.hedera.node.app.service.contract.impl.records.ContractCallStreamBuilder;
import com.hedera.node.app.service.contract.impl.records.ContractCreateStreamBuilder;
import com.hedera.node.app.service.contract.impl.records.ContractDeleteStreamBuilder;
import com.hedera.node.app.service.contract.impl.records.ContractOperationStreamBuilder;
import com.hedera.node.app.service.contract.impl.records.ContractUpdateStreamBuilder;
import com.hedera.node.app.service.contract.impl.records.EthereumTransactionStreamBuilder;
import com.hedera.node.app.service.file.impl.records.CreateFileStreamBuilder;
import com.hedera.node.app.service.schedule.ScheduleStreamBuilder;
import com.hedera.node.app.service.token.api.FeeStreamBuilder;
import com.hedera.node.app.service.token.records.ChildStreamBuilder;
import com.hedera.node.app.service.token.records.CryptoCreateStreamBuilder;
import com.hedera.node.app.service.token.records.CryptoDeleteStreamBuilder;
import com.hedera.node.app.service.token.records.CryptoTransferStreamBuilder;
import com.hedera.node.app.service.token.records.CryptoUpdateStreamBuilder;
import com.hedera.node.app.service.token.records.GenesisAccountStreamBuilder;
import com.hedera.node.app.service.token.records.HookDispatchStreamBuilder;
import com.hedera.node.app.service.token.records.NodeStakeUpdateStreamBuilder;
import com.hedera.node.app.service.token.records.TokenAccountWipeStreamBuilder;
import com.hedera.node.app.service.token.records.TokenAirdropStreamBuilder;
import com.hedera.node.app.service.token.records.TokenBurnStreamBuilder;
import com.hedera.node.app.service.token.records.TokenCreateStreamBuilder;
import com.hedera.node.app.service.token.records.TokenMintStreamBuilder;
import com.hedera.node.app.service.token.records.TokenUpdateStreamBuilder;
import com.hedera.node.app.service.util.impl.records.PrngStreamBuilder;
import com.hedera.node.app.service.util.impl.records.ReplayableFeeStreamBuilder;
import com.hedera.node.app.spi.workflows.HandleContext.TransactionCategory;
import com.hedera.node.app.spi.workflows.record.StreamBuilder;
import com.hedera.node.app.state.SingleTransactionRecord;
import com.hedera.node.app.state.SingleTransactionRecord.TransactionOutputs;
import com.hedera.pbj.runtime.OneOf;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Instant;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;
import org.hiero.base.crypto.DigestType;

/**
 * A custom builder for create a {@link SingleTransactionRecord}.
 *
 * <p>The protobuf definition for the record files is defined such that a single protobuf object intermixes the
 * possible fields for all different types of transaction in a single object definition. We wanted to provide something
 * nicer and more modular for service authors, so we broke out each logical grouping of state in the record file into
 * different interfaces, such as {@link ConsensusSubmitMessageStreamBuilder} and {@link CreateFileStreamBuilder}, and
 * so forth. Services interact with these builder interfaces, and are thus isolated from details that don't pertain to
 * their service type.
 *
 * <p>This class is an ugly superset of all fields for all transaction types. It is masked down to a sensible subset by
 * the interfaces for specific transaction types.
 */
@SuppressWarnings({ "unused", "UnusedReturnValue" })
public class RecordStreamBuilder implements StreamBuilder, ConsensusCreateTopicStreamBuilder, ConsensusSubmitMessageStreamBuilder, CreateFileStreamBuilder, CryptoCreateStreamBuilder, CryptoTransferStreamBuilder, ChildStreamBuilder, PrngStreamBuilder, ScheduleStreamBuilder, TokenMintStreamBuilder, TokenBurnStreamBuilder, TokenCreateStreamBuilder, ContractCreateStreamBuilder, ContractCallStreamBuilder, ContractUpdateStreamBuilder, EthereumTransactionStreamBuilder, CryptoDeleteStreamBuilder, TokenUpdateStreamBuilder, NodeStakeUpdateStreamBuilder, FeeStreamBuilder, ContractDeleteStreamBuilder, GenesisAccountStreamBuilder, ContractOperationStreamBuilder, TokenAccountWipeStreamBuilder, CryptoUpdateStreamBuilder, NodeCreateStreamBuilder, RegisteredNodeCreateStreamBuilder, TokenAirdropStreamBuilder, ReplayableFeeStreamBuilder, HookDispatchStreamBuilder {

    private static final Comparator<TokenAssociation> TOKEN_ASSOCIATION_COMPARATOR = Comparator.<TokenAssociation>comparingLong(a -> a.tokenId().tokenNum()).thenComparingLong(a -> a.accountIdOrThrow().accountNum());

    private static final Comparator<PendingAirdropRecord> PENDING_AIRDROP_RECORD_COMPARATOR = Comparator.comparing(PendingAirdropRecord::pendingAirdropIdOrThrow, PENDING_AIRDROP_ID_COMPARATOR);

    // base transaction data
    private SignedTransaction signedTx;

    @Nullable
    private Bytes serializedSignedTx = null;

    // fields needed for TransactionRecord
    // Mutable because the provisional consensus timestamp assigned on dispatch could
    // change when removable records appear "between" this record and the parent record
    private Instant consensusNow;

    private Instant parentConsensus;

    private TransactionID transactionID;

    private List<TokenTransferList> tokenTransferLists = new LinkedList<>();

    private List<AssessedCustomFee> assessedCustomFees = new LinkedList<>();

    private List<PendingAirdropRecord> pendingAirdropRecords = new LinkedList<>();

    private List<TokenAssociation> automaticTokenAssociations = new LinkedList<>();

    private List<AccountAmount> paidStakingRewards = new LinkedList<>();

    private final TransactionRecord.Builder transactionRecordBuilder = TransactionRecord.newBuilder();

    private TransferList transferList = TransferList.DEFAULT;

    // fields needed for TransactionReceipt
    private ResponseCodeEnum status = ResponseCodeEnum.OK;

    private ExchangeRateSet exchangeRate = ExchangeRateSet.DEFAULT;

    private List<Long> serialNumbers = new LinkedList<>();

    private long newTotalSupply = 0L;

    private final TransactionReceipt.Builder transactionReceiptBuilder = TransactionReceipt.newBuilder();

    // Sidecar data, booleans are the migration flag
    @Nullable
    private List<AbstractMap.SimpleEntry<ContractStateChanges, Boolean>> contractStateChanges;

    private List<AbstractMap.SimpleEntry<ContractActions, Boolean>> contractActions = new LinkedList<>();

    private List<AbstractMap.SimpleEntry<ContractBytecode, Boolean>> contractBytecodes = new LinkedList<>();

    private final TraceDataSizeLimiter traceDataSizeLimiter;

    private long estimatedContractBytecodeSize;

    // Fields that are not in TransactionRecord, but are needed for computing staking rewards
    // These are not persisted to the record file
    private final Map<AccountID, AccountID> deletedAccountBeneficiaries = new HashMap<>();

    // A set of ids that should be explicitly considered as in a "reward situation",
    // despite the canonical definition of a reward situation; needed for mono-service
    // fidelity only
    @Nullable
    private Set<AccountID> explicitRewardReceiverIds;

    // While the fee is sent to the underlying builder all the time, it is also cached here because, as of today,
    // there is no way to get the transaction fee from the PBJ object.
    private long transactionFee;

    private ContractFunctionResult contractFunctionResult;

    // Used for some child records builders.
    private final ReversingBehavior reversingBehavior;

    // Category of the record
    private final TransactionCategory category;

    // Used to customize the externalized form of a dispatched child transaction, right before
    // its record stream item is built; lets the contract service externalize certain dispatched
    // CryptoCreate transactions as ContractCreate synthetic transactions
    private final SignedTxCustomizer customizer;

    private TokenID tokenID;

    private ScheduleID scheduleID;

    private TokenType tokenType;

    private HederaFunctionality function;

    private boolean isContractCreate;

    /**
     * The number of storage slots updated during hook creation or update. Slots updated during hook execution are
     * tracked and updated through RootProxyWorldUpdater.
     */
    private int deltaStorageSlotsUpdated;

    /**
     * ops duration used by the contract transaction
     */
    private long opsDuration;

    /**
     * The next hook ID after the hook dispatch.
     * This is useful to set the first hookId on the account if the head is deleted
     */
    private Long nextHookId;

    private long highVolumePricingMultiplier;

    public RecordStreamBuilder(@NonNull final ReversingBehavior reversingBehavior, @NonNull final SignedTxCustomizer customizer, @NonNull final TransactionCategory category) {
        this(reversingBehavior, customizer, category, TraceDataSizeLimiter.NO_LIMIT);
    }

    public RecordStreamBuilder(@NonNull final ReversingBehavior reversingBehavior, @NonNull final SignedTxCustomizer customizer, @NonNull final TransactionCategory category, final int maxSerializedTraceDataBytes) {
        this(reversingBehavior, customizer, category, new TraceDataSizeLimiter(maxSerializedTraceDataBytes));
    }

    public RecordStreamBuilder(@NonNull final ReversingBehavior reversingBehavior, @NonNull final SignedTxCustomizer customizer, @NonNull final TransactionCategory category, @NonNull final TraceDataSizeLimiter traceDataSizeLimiter) {
        this.consensusNow = Instant.EPOCH;
        this.reversingBehavior = requireNonNull(reversingBehavior, "reversingBehavior must not be null");
        this.customizer = requireNonNull(customizer, "customizer must not be null");
        this.category = requireNonNull(category, "category must not be null");
        this.traceDataSizeLimiter = requireNonNull(traceDataSizeLimiter);
    }

    public SingleTransactionRecord build() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void nullOutSideEffectFields() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ReversingBehavior reversingBehavior() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ------------------------------------------------------------------------------------------------------------------------
    // base transaction data
    @Override
    public RecordStreamBuilder parentConsensus(@NonNull final Instant parentConsensus) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public StreamBuilder triggeringParentConsensus(@NonNull final Instant parentConsensus) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RecordStreamBuilder consensusTimestamp(@NonNull final Instant now) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public RecordStreamBuilder signedTx(@NonNull final SignedTransaction signedTx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RecordStreamBuilder serializedSignedTx(@Nullable final Bytes serializedSignedTx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TransactionID transactionID() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public RecordStreamBuilder transactionID(@NonNull final TransactionID transactionID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public RecordStreamBuilder syncBodyIdFromRecordId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public RecordStreamBuilder memo(@NonNull final String memo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ------------------------------------------------------------------------------------------------------------------------
    // fields needed for TransactionRecord
    @Nullable
    public Instant parentConsensusTimestamp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long transactionFee() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public RecordStreamBuilder transactionFee(final long transactionFee) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void trackExplicitRewardSituation(@NonNull final AccountID accountId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<AccountID> explicitRewardSituationIds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public RecordStreamBuilder contractCallResult(@Nullable final ContractFunctionResult contractCallResult) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public EthereumTransactionStreamBuilder newSenderNonce(long senderNonce) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public ContractCallStreamBuilder evmCallTransactionResult(@Nullable EvmTransactionResult result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public ContractCreateStreamBuilder evmCreateTransactionResult(@Nullable EvmTransactionResult result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public RecordStreamBuilder changedNonceInfo(@NonNull final List<ContractNonceInfo> nonceInfos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public ContractOperationStreamBuilder createdContractIds(@NonNull final List<ContractID> contractIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public RecordStreamBuilder contractCreateResult(@Nullable ContractFunctionResult contractCreateResult) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public ContractCallStreamBuilder addLogs(@NonNull final List<EvmTransactionLog> logs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public TransferList transferList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setReplayedFees(@NonNull final TransferList transferList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public RecordStreamBuilder transferList(@Nullable final TransferList transferList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public RecordStreamBuilder tokenTransferLists(@NonNull final List<TokenTransferList> tokenTransferLists) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<TokenTransferList> tokenTransferLists() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public RecordStreamBuilder addTokenTransferList(@NonNull final TokenTransferList tokenTransferList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RecordStreamBuilder addPendingAirdrop(@NonNull final PendingAirdropRecord pendingAirdropRecord) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public RecordStreamBuilder tokenType(@NonNull final TokenType tokenType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public RecordStreamBuilder scheduleRef(@NonNull final ScheduleID scheduleRef) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public RecordStreamBuilder assessedCustomFees(@NonNull final List<AssessedCustomFee> assessedCustomFees) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public RecordStreamBuilder addAssessedCustomFee(@NonNull final AssessedCustomFee assessedCustomFee) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public RecordStreamBuilder automaticTokenAssociations(@NonNull final List<TokenAssociation> automaticTokenAssociations) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public RecordStreamBuilder addAutomaticTokenAssociation(@NonNull final TokenAssociation automaticTokenAssociation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getNumAutoAssociations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public RecordStreamBuilder ethereumHash(@NonNull final Bytes ethereumHash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public RecordStreamBuilder paidStakingRewards(@NonNull final List<AccountAmount> paidStakingRewards) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public RecordStreamBuilder addPaidStakingReward(@NonNull final AccountAmount paidStakingReward) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public RecordStreamBuilder entropyNumber(final int num) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public RecordStreamBuilder entropyBytes(@NonNull final Bytes prngBytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public RecordStreamBuilder evmAddress(@NonNull final Bytes evmAddress) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public List<AssessedCustomFee> getAssessedCustomFees() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ------------------------------------------------------------------------------------------------------------------------
    // fields needed for TransactionReceipt
    @Override
    @NonNull
    public RecordStreamBuilder status(@NonNull final ResponseCodeEnum status) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public ResponseCodeEnum status() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasContractResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getGasUsedForContractTxn() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public RecordStreamBuilder accountID(@NonNull final AccountID accountID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public RecordStreamBuilder fileID(@NonNull final FileID fileID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public RecordStreamBuilder contractID(@Nullable final ContractID contractID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public RecordStreamBuilder createdContractID(@Nullable final ContractID contractID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public RecordStreamBuilder createdEvmAddress(@Nullable final Bytes evmAddress) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public ExchangeRateSet exchangeRate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public RecordStreamBuilder exchangeRate(@Nullable final ExchangeRateSet exchangeRate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public StreamBuilder congestionMultiplier(long congestionMultiplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public StreamBuilder highVolumePricingMultiplier(long highVolumePricingMultiplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public StreamBuilder blockNumber(@Nullable final Long blockNumber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public RecordStreamBuilder topicID(@NonNull final TopicID topicID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public RecordStreamBuilder topicSequenceNumber(final long topicSequenceNumber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public RecordStreamBuilder topicRunningHash(@NonNull final Bytes topicRunningHash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public RecordStreamBuilder topicRunningHashVersion(final long topicRunningHashVersion) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public RecordStreamBuilder tokenID(@NonNull final TokenID tokenID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenID tokenID() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public RecordStreamBuilder nodeID(long nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public RecordStreamBuilder registeredNodeID(final long registeredNodeID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public RecordStreamBuilder newTotalSupply(final long newTotalSupply) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getNewTotalSupply() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public RecordStreamBuilder scheduleID(@NonNull final ScheduleID scheduleID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public RecordStreamBuilder scheduledTransactionID(@NonNull final TransactionID scheduledTransactionID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public RecordStreamBuilder serialNumbers(@NonNull final List<Long> serialNumbers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Long> serialNumbers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public RecordStreamBuilder addSerialNumber(final long serialNumber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ------------------------------------------------------------------------------------------------------------------------
    // Sidecar data, booleans are the migration flag
    @Override
    public ContractOperationStreamBuilder testForIdenticalKeys(@NonNull final Predicate<Object> test) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Bytes getEvmCallResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getDeltaStorageSlotsUpdated() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setDeltaStorageSlotsUpdated(int deltaStorageSlotsUpdated) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public RecordStreamBuilder contractStateChanges(@NonNull final List<AbstractMap.SimpleEntry<ContractStateChanges, Boolean>> contractStateChanges) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<StateChange> getStateChanges() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public RecordStreamBuilder addContractStateChanges(@NonNull final ContractStateChanges contractStateChanges, final boolean isMigration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public ContractOperationStreamBuilder addContractSlotUsages(@NonNull final List<ContractSlotUsage> slotUsages) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public ContractOperationStreamBuilder addActions(@NonNull final List<ContractAction> actions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public ContractOperationStreamBuilder addInitcode(@NonNull final ExecutedInitcode initcode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public RecordStreamBuilder addContractActions(@NonNull final ContractActions contractActions, final boolean isMigration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public RecordStreamBuilder addContractBytecode(@NonNull final ContractBytecode contractBytecode, final boolean isMigration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean tryAddTraceData(final int serializedBytes) {
        if (traceDataSizeLimiter.tryAdd(serializedBytes)) {
            return true;
        }
        clearContractTraceData();
        return false;
    }

    @Override
    public boolean hasTraceDataSizeLimitExceeded() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void clearContractTraceData() {
        contractStateChanges = null;
        contractActions.clear();
        contractBytecodes.clear();
        estimatedContractBytecodeSize = 0L;
    }

    @Override
    public long estimatedContractBytecodeSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean ensureTraceDataSizeLimitWithAdditionalBytes(final long additionalBytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static long saturatedAdd(final long current, final int additional) {
        if (current == Long.MAX_VALUE || additional < 0) {
            return Long.MAX_VALUE;
        }
        final var total = current + additional;
        return total < 0 ? Long.MAX_VALUE : total;
    }

    // ------------- Information needed by token service for redirecting staking rewards to appropriate accounts
    @Override
    public void addBeneficiaryForDeletedAccount(@NonNull final AccountID deletedAccountID, @NonNull final AccountID beneficiaryForDeletedAccount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getNumberOfDeletedAccounts() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public AccountID getDeletedAccountBeneficiaryFor(@NonNull final AccountID deletedAccountID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ContractFunctionResult contractFunctionResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public TransactionBody transactionBody() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the in-progress {@link TransactionBody}.
     *
     * @return the in-progress {@link TransactionBody}
     */
    private TransactionBody inProgressBody() {
        try {
            return TransactionBody.PROTOBUF.parseStrict(signedTx.bodyBytes().toReadableSequentialData());
        } catch (Exception e) {
            throw new IllegalStateException("Record being built for unparseable transaction", e);
        }
    }

    @Override
    @NonNull
    public List<AccountAmount> getPaidStakingRewards() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public TransactionCategory category() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public StreamBuilder functionality(@NonNull final HederaFunctionality functionality) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ScheduleID scheduleID() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HederaFunctionality functionality() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void nextHookId(final Long nextHookId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Long getNextHookId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
