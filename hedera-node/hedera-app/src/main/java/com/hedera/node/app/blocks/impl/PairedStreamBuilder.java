// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.blocks.impl;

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
import com.hedera.hapi.node.base.TokenAssociation;
import com.hedera.hapi.node.base.TokenID;
import com.hedera.hapi.node.base.TokenTransferList;
import com.hedera.hapi.node.base.TokenType;
import com.hedera.hapi.node.base.TopicID;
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
import com.hedera.hapi.streams.ContractAction;
import com.hedera.hapi.streams.ContractActions;
import com.hedera.hapi.streams.ContractBytecode;
import com.hedera.hapi.streams.ContractStateChanges;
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
import com.hedera.node.app.service.token.records.TokenBaseStreamBuilder;
import com.hedera.node.app.service.token.records.TokenBurnStreamBuilder;
import com.hedera.node.app.service.token.records.TokenCreateStreamBuilder;
import com.hedera.node.app.service.token.records.TokenMintStreamBuilder;
import com.hedera.node.app.service.token.records.TokenUpdateStreamBuilder;
import com.hedera.node.app.service.util.impl.records.PrngStreamBuilder;
import com.hedera.node.app.service.util.impl.records.ReplayableFeeStreamBuilder;
import com.hedera.node.app.spi.workflows.HandleContext;
import com.hedera.node.app.spi.workflows.record.StreamBuilder;
import com.hedera.node.app.workflows.handle.record.RecordStreamBuilder;
import com.hedera.node.app.workflows.handle.record.TraceDataSizeLimiter;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.time.Instant;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;

/**
 * A temporary implementation of {@link StreamBuilder} that forwards all mutating calls to an
 * {@link BlockStreamBuilder} and a {@link RecordStreamBuilder}.
 */
public class PairedStreamBuilder implements StreamBuilder, ConsensusCreateTopicStreamBuilder, ConsensusSubmitMessageStreamBuilder, CreateFileStreamBuilder, CryptoCreateStreamBuilder, CryptoTransferStreamBuilder, ChildStreamBuilder, PrngStreamBuilder, ScheduleStreamBuilder, TokenMintStreamBuilder, TokenBurnStreamBuilder, TokenCreateStreamBuilder, ContractCreateStreamBuilder, ContractCallStreamBuilder, ContractUpdateStreamBuilder, EthereumTransactionStreamBuilder, CryptoDeleteStreamBuilder, TokenUpdateStreamBuilder, NodeStakeUpdateStreamBuilder, FeeStreamBuilder, ContractDeleteStreamBuilder, GenesisAccountStreamBuilder, ContractOperationStreamBuilder, TokenAccountWipeStreamBuilder, CryptoUpdateStreamBuilder, NodeCreateStreamBuilder, RegisteredNodeCreateStreamBuilder, TokenAirdropStreamBuilder, ReplayableFeeStreamBuilder, HookDispatchStreamBuilder {

    private final BlockStreamBuilder blockStreamBuilder;

    private final RecordStreamBuilder recordStreamBuilder;

    public PairedStreamBuilder(@NonNull final ReversingBehavior reversingBehavior, @NonNull final SignedTxCustomizer customizer, @NonNull final HandleContext.TransactionCategory category) {
        this(reversingBehavior, customizer, category, TraceDataSizeLimiter.NO_LIMIT);
    }

    public PairedStreamBuilder(@NonNull final ReversingBehavior reversingBehavior, @NonNull final SignedTxCustomizer customizer, @NonNull final HandleContext.TransactionCategory category, final int maxSerializedTraceDataBytes) {
        final var clippingState = new TraceDataSizeLimiter.ClippingState();
        recordStreamBuilder = new RecordStreamBuilder(reversingBehavior, customizer, category, new TraceDataSizeLimiter(maxSerializedTraceDataBytes, clippingState));
        blockStreamBuilder = new BlockStreamBuilder(reversingBehavior, customizer, category, new TraceDataSizeLimiter(maxSerializedTraceDataBytes, clippingState));
    }

    @Override
    public List<StateChange> getStateChanges() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public StreamBuilder stateChanges(@NonNull List<StateChange> stateChanges) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ContractOperationStreamBuilder testForIdenticalKeys(@NonNull final Predicate<Object> test) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public Predicate<Object> logicallyIdenticalValueTest() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BlockStreamBuilder blockStreamBuilder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RecordStreamBuilder recordStreamBuilder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public PairedStreamBuilder signedTx(@NonNull final SignedTransaction signedTx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public StreamBuilder functionality(@NonNull final HederaFunctionality functionality) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PairedStreamBuilder serializedSignedTx(@Nullable final Bytes serializedSignedTx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getNumAutoAssociations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ScheduleID scheduleID() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TokenAirdropStreamBuilder addPendingAirdrop(@NonNull final PendingAirdropRecord pendingAirdropRecord) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<AccountID> explicitRewardSituationIds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<AccountAmount> getPaidStakingRewards() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasContractResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getGasUsedForContractTxn() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public ResponseCodeEnum status() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public TransactionBody transactionBody() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long transactionFee() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HandleContext.TransactionCategory category() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ReversingBehavior reversingBehavior() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void nullOutSideEffectFields() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public StreamBuilder syncBodyIdFromRecordId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public StreamBuilder consensusTimestamp(@NonNull final Instant now) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TransactionID transactionID() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public StreamBuilder transactionID(@NonNull final TransactionID transactionID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public StreamBuilder parentConsensus(@NonNull final Instant parentConsensus) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public StreamBuilder triggeringParentConsensus(@NonNull final Instant parentConsensus) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public StreamBuilder exchangeRate(@Nullable ExchangeRateSet exchangeRate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public StreamBuilder congestionMultiplier(final long congestionMultiplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public StreamBuilder highVolumePricingMultiplier(final long highVolumePricingMultiplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public StreamBuilder blockNumber(final Long blockNumber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public NodeCreateStreamBuilder nodeID(long nodeID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public RegisteredNodeCreateStreamBuilder registeredNodeID(final long registeredNodeID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public ConsensusCreateTopicStreamBuilder topicID(@NonNull TopicID topicID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public ConsensusSubmitMessageStreamBuilder topicSequenceNumber(long topicSequenceNumber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public ConsensusSubmitMessageStreamBuilder topicRunningHash(@NonNull Bytes topicRunningHash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public ConsensusSubmitMessageStreamBuilder topicRunningHashVersion(long topicRunningHashVersion) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public List<AssessedCustomFee> getAssessedCustomFees() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Long> serialNumbers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public PairedStreamBuilder status(@NonNull ResponseCodeEnum status) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public PairedStreamBuilder contractID(@Nullable ContractID contractId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public EthereumTransactionStreamBuilder newSenderNonce(final long senderNonce) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public PairedStreamBuilder createdContractID(@Nullable final ContractID contractId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public PairedStreamBuilder createdEvmAddress(@Nullable Bytes evmAddress) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public PairedStreamBuilder changedNonceInfo(@NonNull final List<ContractNonceInfo> nonceInfos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public ContractOperationStreamBuilder createdContractIds(@NonNull final List<ContractID> contractIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public PairedStreamBuilder contractCreateResult(@Nullable ContractFunctionResult result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public PairedStreamBuilder addLogs(@NonNull final List<EvmTransactionLog> logs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public EthereumTransactionStreamBuilder ethereumHash(@NonNull Bytes ethereumHash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void trackExplicitRewardSituation(@NonNull AccountID accountId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public ContractOperationStreamBuilder addContractActions(@NonNull ContractActions contractActions, boolean isMigration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public ContractOperationStreamBuilder addContractBytecode(@NonNull final ContractBytecode contractBytecode, final boolean isMigration) {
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
    @Override
    public ContractOperationStreamBuilder addContractStateChanges(@NonNull ContractStateChanges contractStateChanges, boolean isMigration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public ContractOperationStreamBuilder addContractSlotUsages(@NonNull final List<ContractSlotUsage> slotUsages) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // The record stream's sidecar data is strictly larger than the equivalent block stream trace data,
    // so capping it individually is enough for PairedStreamBuilder.
    @Override
    public boolean hasTraceDataSizeLimitExceeded() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long estimatedContractBytecodeSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean ensureTraceDataSizeLimitWithAdditionalBytes(final long additionalBytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public CreateFileStreamBuilder fileID(@NonNull FileID fileID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public ScheduleStreamBuilder scheduleRef(ScheduleID scheduleRef) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public ScheduleStreamBuilder scheduleID(ScheduleID scheduleID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public ScheduleStreamBuilder scheduledTransactionID(TransactionID scheduledTransactionID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TransferList transferList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<TokenTransferList> tokenTransferLists() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public PairedStreamBuilder accountID(@NonNull AccountID accountID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public CryptoCreateStreamBuilder evmAddress(@NonNull Bytes evmAddress) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public PairedStreamBuilder transactionFee(@NonNull long transactionFee) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public PairedStreamBuilder memo(@NonNull String memo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public CryptoTransferStreamBuilder transferList(@NonNull final TransferList hbarTransfers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setReplayedFees(@NonNull final TransferList transferList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public CryptoTransferStreamBuilder tokenTransferLists(@NonNull List<TokenTransferList> tokenTransferLists) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public CryptoTransferStreamBuilder assessedCustomFees(@NonNull List<AssessedCustomFee> assessedCustomFees) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CryptoTransferStreamBuilder paidStakingRewards(@NonNull List<AccountAmount> paidStakingRewards) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PairedStreamBuilder addAutomaticTokenAssociation(@NonNull TokenAssociation tokenAssociation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public PairedStreamBuilder contractCallResult(@Nullable ContractFunctionResult result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public ContractCallStreamBuilder evmCallTransactionResult(@Nullable final EvmTransactionResult result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public ContractCreateStreamBuilder evmCreateTransactionResult(@Nullable final EvmTransactionResult result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public TokenCreateStreamBuilder tokenID(@NonNull TokenID tokenID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TokenID tokenID() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public PairedStreamBuilder serialNumbers(@NonNull List<Long> serialNumbers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PairedStreamBuilder newTotalSupply(long newTotalSupply) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getNewTotalSupply() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TokenBaseStreamBuilder tokenType(@NonNull TokenType tokenType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public PrngStreamBuilder entropyNumber(int num) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public PairedStreamBuilder entropyBytes(@NonNull Bytes prngBytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getNumberOfDeletedAccounts() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    @Override
    public AccountID getDeletedAccountBeneficiaryFor(@NonNull AccountID deletedAccountID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addBeneficiaryForDeletedAccount(@NonNull AccountID deletedAccountID, @NonNull AccountID beneficiaryForDeletedAccount) {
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
}
