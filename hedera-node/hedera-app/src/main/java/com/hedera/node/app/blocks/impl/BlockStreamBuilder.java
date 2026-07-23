// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.blocks.impl;

import static com.hedera.hapi.block.stream.output.StateIdentifier.STATE_ID_EVM_HOOK_STORAGE;
import static com.hedera.hapi.block.stream.output.StateIdentifier.STATE_ID_STORAGE;
import static com.hedera.hapi.block.stream.trace.SlotRead.IdentifierOneOfType.INDEX;
import static com.hedera.hapi.node.base.HederaFunctionality.CRYPTO_CREATE;
import static com.hedera.hapi.node.base.ResponseCodeEnum.IDENTICAL_SCHEDULE_ALREADY_CREATED;
import static com.hedera.hapi.node.base.ResponseCodeEnum.OK;
import static com.hedera.hapi.node.base.ResponseCodeEnum.REVERTED_SUCCESS;
import static com.hedera.hapi.util.HapiUtils.asTimestamp;
import static com.hedera.node.app.service.token.HookDispatchUtils.HTS_HOOKS_CONTRACT_NUM;
import static com.hedera.node.app.service.token.impl.comparator.TokenComparators.PENDING_AIRDROP_ID_COMPARATOR;
import static com.hedera.node.app.spi.workflows.HandleContext.TransactionCategory.BATCH_INNER;
import static java.util.Collections.emptyList;
import static java.util.Collections.emptySet;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.block.stream.BlockItem;
import com.hedera.hapi.block.stream.output.CallContractOutput;
import com.hedera.hapi.block.stream.output.CreateAccountOutput;
import com.hedera.hapi.block.stream.output.CreateContractOutput;
import com.hedera.hapi.block.stream.output.CreateScheduleOutput;
import com.hedera.hapi.block.stream.output.EthereumOutput;
import com.hedera.hapi.block.stream.output.SignScheduleOutput;
import com.hedera.hapi.block.stream.output.StateChange;
import com.hedera.hapi.block.stream.output.StateChanges;
import com.hedera.hapi.block.stream.output.TransactionOutput;
import com.hedera.hapi.block.stream.output.TransactionResult;
import com.hedera.hapi.block.stream.output.UtilPrngOutput;
import com.hedera.hapi.block.stream.trace.ContractSlotUsage;
import com.hedera.hapi.block.stream.trace.EvmTraceData;
import com.hedera.hapi.block.stream.trace.EvmTransactionLog;
import com.hedera.hapi.block.stream.trace.ExecutedInitcode;
import com.hedera.hapi.block.stream.trace.SlotRead;
import com.hedera.hapi.block.stream.trace.SubmitMessageTraceData;
import com.hedera.hapi.block.stream.trace.TraceData;
import com.hedera.hapi.block.stream.trace.WrittenSlotKeys;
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
import com.hedera.hapi.node.contract.InternalCallContext;
import com.hedera.hapi.node.state.contract.SlotKey;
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
import com.hedera.node.app.blocks.BlockItemsTranslator;
import com.hedera.node.app.blocks.impl.contexts.AirdropOpContext;
import com.hedera.node.app.blocks.impl.contexts.BaseOpContext;
import com.hedera.node.app.blocks.impl.contexts.ContractOpContext;
import com.hedera.node.app.blocks.impl.contexts.CryptoOpContext;
import com.hedera.node.app.blocks.impl.contexts.FileOpContext;
import com.hedera.node.app.blocks.impl.contexts.MintOpContext;
import com.hedera.node.app.blocks.impl.contexts.NodeOpContext;
import com.hedera.node.app.blocks.impl.contexts.ScheduleOpContext;
import com.hedera.node.app.blocks.impl.contexts.SubmitOpContext;
import com.hedera.node.app.blocks.impl.contexts.SupplyChangeOpContext;
import com.hedera.node.app.blocks.impl.contexts.TokenOpContext;
import com.hedera.node.app.blocks.impl.contexts.TopicOpContext;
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
import com.hedera.node.app.service.contract.impl.state.WritableEvmHookStore;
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
import com.hedera.node.app.spi.records.RecordSource;
import com.hedera.node.app.spi.workflows.HandleContext;
import com.hedera.node.app.spi.workflows.record.StreamBuilder;
import com.hedera.node.app.workflows.handle.record.TraceDataSizeLimiter;
import com.hedera.pbj.runtime.OneOf;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Predicate;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * An implementation of {@link BlockStreamBuilder} that produces block items for a single user or
 * synthetic transaction; that is, the "input" block item with a {@link Transaction} and "output" block items
 * with a {@link TransactionResult} and, optionally, {@link TransactionOutput} and {@link TraceData}.
 */
public class BlockStreamBuilder implements StreamBuilder, ConsensusCreateTopicStreamBuilder, ConsensusSubmitMessageStreamBuilder, CreateFileStreamBuilder, CryptoCreateStreamBuilder, CryptoTransferStreamBuilder, ChildStreamBuilder, PrngStreamBuilder, ScheduleStreamBuilder, TokenMintStreamBuilder, TokenBurnStreamBuilder, TokenCreateStreamBuilder, ContractCreateStreamBuilder, ContractCallStreamBuilder, ContractUpdateStreamBuilder, EthereumTransactionStreamBuilder, CryptoDeleteStreamBuilder, TokenUpdateStreamBuilder, NodeStakeUpdateStreamBuilder, FeeStreamBuilder, ContractDeleteStreamBuilder, GenesisAccountStreamBuilder, ContractOperationStreamBuilder, TokenAccountWipeStreamBuilder, CryptoUpdateStreamBuilder, NodeCreateStreamBuilder, RegisteredNodeCreateStreamBuilder, TokenAirdropStreamBuilder, ReplayableFeeStreamBuilder, HookDispatchStreamBuilder {

    private static final Logger log = LogManager.getLogger(BlockStreamBuilder.class);

    private static final Comparator<TokenAssociation> TOKEN_ASSOCIATION_COMPARATOR = Comparator.<TokenAssociation>comparingLong(a -> a.tokenIdOrThrow().tokenNum()).thenComparingLong(a -> a.accountIdOrThrow().accountNumOrThrow());

    private static final Comparator<PendingAirdropRecord> PENDING_AIRDROP_RECORD_COMPARATOR = Comparator.comparing(PendingAirdropRecord::pendingAirdropIdOrThrow, PENDING_AIRDROP_ID_COMPARATOR);

    // --- Fields representing the input transaction ---
    /**
     * The transaction "owning" the stream items we are building.
     */
    private SignedTransaction signedTx;

    /**
     * If set, the serialized form of the SignedTransaction; if not set, it will be serialized from the signedTx.
     * (We already have this pre-serialized when the transaction came from an event.)
     */
    @Nullable
    private Bytes serializedSignedTx;

    // --- Fields used to build the TranslationContext ---
    /**
     * The functionality of the transaction, set explicitly to avoid parsing the transaction again.
     */
    @Nullable
    private HederaFunctionality functionality;

    /**
     * The exchange rate set to add to the record stream transaction receipt.
     */
    private ExchangeRateSet translationContextExchangeRates;

    /**
     * The memo from the transaction, set explicitly to avoid parsing the transaction again.
     */
    private String memo;

    /**
     * The id of the transaction, set explicitly to avoid parsing the transaction again.
     */
    private TransactionID transactionId;

    /**
     * The serial numbers minted by the transaction.
     */
    private List<Long> serialNumbers = new LinkedList<>();

    /**
     * The new total supply of a token affected by the transaction.
     */
    private long newTotalSupply = 0L;

    /**
     * The id of a node created by the transaction.
     */
    private long nodeId;

    /**
     * The id of a registered node created by the transaction.
     */
    private long registeredNodeId;

    /**
     * The id of a file created by the transaction.
     */
    private FileID fileId;

    /**
     * The id of a topic created by the transaction.
     */
    private TopicID topicId;

    /**
     * The id of a token created by the transaction.
     */
    private TokenID tokenId;

    /**
     * The id of an account created or updated by the transaction.
     */
    private AccountID accountId;

    /**
     * The id of a contract called, created, updated, or deleted by the transaction.
     */
    private ContractID contractId;

    /**
     * The sequence number of a topic receiving a message in the transaction.
     */
    private long sequenceNumber = 0L;

    /**
     * The running hash of a topic receiving a message in the transaction.
     */
    private Bytes runningHash = Bytes.EMPTY;

    /**
     * The version of the running hash of a topic receiving a message in the transaction.
     */
    private long runningHashVersion = 0L;

    /**
     * Any new pending airdrops created by the transaction.
     */
    private List<PendingAirdropRecord> pendingAirdropRecords = emptyList();

    /**
     * The EVM address of an account created by the transaction.
     */
    private Bytes evmAddress = Bytes.EMPTY;

    // --- Fields used to build the TransactionResult ---
    /**
     * The builder for the transaction result.
     */
    private final TransactionResult.Builder transactionResultBuilder = TransactionResult.newBuilder();

    /**
     * The final status of handling the transaction.
     */
    private ResponseCodeEnum status = OK;

    /**
     * The consensus time of the transaction.
     */
    private Instant consensusNow;

    /**
     * The HBAR transfers resulting from the transaction.
     */
    private TransferList transferList = TransferList.DEFAULT;

    /**
     * The token transfer lists resulting from the transaction.
     */
    private List<TokenTransferList> tokenTransferLists = new LinkedList<>();

    /**
     * The assessed custom fees resulting from the transaction.
     */
    private List<AssessedCustomFee> assessedCustomFees = new LinkedList<>();

    /**
     * The staking rewards paid as a result of the transaction.
     */
    private List<AccountAmount> paidStakingRewards = new LinkedList<>();

    /**
     * The automatic token associations resulting from the transaction.
     */
    private final List<TokenAssociation> automaticTokenAssociations = new LinkedList<>();

    /**
     * The next hook ID after the hook dispatch.
     * This is useful to set the first hookId on the account if the head is deleted
     */
    private Long nextHookId;

    /**
     * The block number of the transaction. This is used to include the block number in the
     * transaction receipt.
     */
    private Long blockNumber;

    // --- Fields used to build the TransactionOutput(s) ---
    /**
     * Enumerates the types of contract operations that may have a result.
     */
    private enum ContractOpType {

        /**
         * A contract creation operation.
         */
        CREATE,
        /**
         * A contract call operation.
         */
        CALL,
        /**
         * An Ethereum transaction that was throttled by gas.
         */
        ETH_THROTTLED,
        /**
         * An Ethereum transaction that created a contract.
         */
        ETH_CREATE,
        /**
         * An Ethereum transaction that called a contract.
         */
        ETH_CALL
    }

    /**
     * The type of contract operation that was performed.
     */
    private ContractOpType contractOpType = null;

    /**
     * The result of an EVM transaction, if any.
     */
    @Nullable
    private EvmTransactionResult evmTransactionResult;

    /**
     * If set, the nonce of the signer after the transaction.
     */
    @Nullable
    private Long senderNonce;

    /**
     * If set, the ids of contracts that had their nonce changed during the call.
     */
    @Nullable
    private List<ContractNonceInfo> changedNonceInfos;

    /**
     * If set, the ids of contracts that were created in the EVM transaction.
     */
    @Nullable
    private List<ContractID> createdContractIds;

    /**
     * If set, the EVM logs resulting from the transaction.
     */
    @Nullable
    private List<EvmTransactionLog> logs;

    /**
     * If set, the contract slot usages resulting from the transaction.
     */
    @Nullable
    private List<ContractSlotUsage> slotUsages;

    private int contractSlotUsagesTraceDataSize;

    /**
     * The contract actions resulting from the transaction.
     */
    @Nullable
    private List<ContractAction> contractActions;

    private int contractActionsTraceDataSize;

    /**
     * The contract initcode for this builder's EVM transaction or internal creation.
     */
    @Nullable
    private ExecutedInitcode initcode;

    private final TraceDataSizeLimiter traceDataSizeLimiter;

    private long estimatedContractBytecodeSize;

    /**
     * The hash of the Ethereum payload if relevant to the transaction.
     */
    private Bytes ethereumHash = Bytes.EMPTY;

    /**
     * Whether the transaction creates or deletes a schedule.
     */
    private boolean createsOrDeletesSchedule;

    /**
     * The id of a scheduled transaction created or signed by the transaction.
     */
    private TransactionID scheduledTransactionId;

    /**
     * The prebuild item for a UTIL_PRNG output.
     */
    private BlockItem utilPrngOutputItem;

    // --- Fields used to either build the TranslationContext or a TransactionOutput ---
    /**
     * The id of a schedule created or deleted by the transaction.
     */
    private ScheduleID scheduleId;

    /**
     * Test to use to determine if two map change keys are logically identical.
     */
    @Nullable
    private Predicate<Object> logicallyIdentical;

    // --- Fields used to build the StateChanges items ---
    /**
     * The state changes resulting from the transaction.
     */
    private final List<StateChange> stateChanges = new ArrayList<>();

    // --- Fields used to communicate between handler logic and the HandleWorkflow ---
    /**
     * The ids of accounts that should be considered as in a "reward situation" despite the canonical
     * definition; needed for backward compatibility.
     */
    @Nullable
    private Set<AccountID> explicitRewardReceiverIds;

    /**
     * The beneficiaries of accounts deleted by the transaction.
     */
    private final Map<AccountID, AccountID> deletedAccountBeneficiaries = new HashMap<>();

    /**
     * A getter for the transaction fee set on the TransactionResult builder.
     */
    private long transactionFee;

    // --- Fields used to guide the HandleWorkflow in finalizing this builder's items in the stream ---
    /**
     * The category of the transaction.
     */
    private final HandleContext.TransactionCategory category;

    /**
     * For a child transaction, how its results should be reversed during rollback.
     */
    private final ReversingBehavior reversingBehavior;

    /**
     * How the transaction should be customized before externalization to the stream.
     */
    private final SignedTxCustomizer customizer;

    private boolean isContractCreate;

    /**
     * The number of storage slots updated during hook creation or update. Slots updated during hook execution are
     * tracked and updated through RootProxyWorldUpdater.
     */
    private int deltaStorageSlotsUpdated;

    /**
     * Constructs a builder for a user transaction with the given characteristics.
     * @param reversingBehavior the reversing behavior
     * @param customizer the customizer
     * @param category the category
     */
    public BlockStreamBuilder(@NonNull final ReversingBehavior reversingBehavior, @NonNull final SignedTxCustomizer customizer, @NonNull final HandleContext.TransactionCategory category) {
        this(reversingBehavior, customizer, category, TraceDataSizeLimiter.NO_LIMIT);
    }

    public BlockStreamBuilder(@NonNull final ReversingBehavior reversingBehavior, @NonNull final SignedTxCustomizer customizer, @NonNull final HandleContext.TransactionCategory category, final int maxSerializedTraceDataBytes) {
        this(reversingBehavior, customizer, category, new TraceDataSizeLimiter(maxSerializedTraceDataBytes));
    }

    public BlockStreamBuilder(@NonNull final ReversingBehavior reversingBehavior, @NonNull final SignedTxCustomizer customizer, @NonNull final HandleContext.TransactionCategory category, @NonNull final TraceDataSizeLimiter traceDataSizeLimiter) {
        this.reversingBehavior = requireNonNull(reversingBehavior);
        this.customizer = requireNonNull(customizer);
        this.category = requireNonNull(category);
        this.traceDataSizeLimiter = requireNonNull(traceDataSizeLimiter);
    }

    /**
     * Encapsulates the output associated to a single logical {@link Transaction}, whether user or synthetic, as
     * well as the logic to translate it into a {@link TransactionRecord} or {@link TransactionReceipt} given the
     * {@link BlockItemsTranslator} to use.
     * @param blockItems the list of block items
     * @param translationContext the translation context
     * @param blockNumber the block number, if known
     */
    public record Output(@NonNull List<BlockItem> blockItems, @NonNull TranslationContext translationContext, @Nullable Long blockNumber) {

        public Output {
            requireNonNull(blockItems);
            requireNonNull(translationContext);
        }

        public void forEachItem(@NonNull final Consumer<BlockItem> action) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public TransactionRecord toRecord(@NonNull final BlockItemsTranslator translator) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public RecordSource.IdentifiedReceipt toIdentifiedReceipt(@NonNull final BlockItemsTranslator translator) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * The view to translate to.
         */
        private enum View {

            RECEIPT, RECORD
        }

        /**
         * Uses a given translator to translate the block items into a view of the requested type. The steps are,
         * <ol>
         *     <li>Find the {@link TransactionResult} in this builder's items.</li>
         *     <li>Find the {@link TransactionOutput} items, if any.</li>
         *     <li>Translate these items into a view of the requested type.</li>
         * </ol>
         *
         * @param <T> the Java type of the view
         * @param translator the translator to use
         * @param view the type of view to translate to
         * @return the translated view
         */
        @SuppressWarnings("unchecked")
        private <T> T toView(@NonNull final BlockItemsTranslator translator, @NonNull final View view) {
            int i = 0;
            final var n = blockItems.size();
            TransactionResult result = null;
            while (i < n && (result = blockItems.get(i++).transactionResult()) == null) {
                // Skip over non-result items
            }
            requireNonNull(result);
            if (i < n && blockItems.get(i).hasTransactionOutput()) {
                int j = i;
                while (j < n && blockItems.get(j).hasTransactionOutput()) {
                    j++;
                }
                final var outputs = new TransactionOutput[j - i];
                for (int k = i; k < j; k++) {
                    outputs[k - i] = blockItems.get(k).transactionOutput();
                }
                List<EvmTransactionLog> logs = null;
                for (final var item : blockItems.subList(j, n)) {
                    if (item.hasTraceData()) {
                        final var traceData = item.traceDataOrThrow();
                        if (traceData.hasEvmTraceData()) {
                            if (logs == null) {
                                logs = new ArrayList<>();
                            }
                            logs.addAll(traceData.evmTraceDataOrThrow().logs());
                        }
                    }
                }
                return (T) switch(view) {
                    case RECEIPT ->
                        new RecordSource.IdentifiedReceipt(translationContext.txnId(), translator.translateReceipt(translationContext, result, blockNumber, outputs));
                    case RECORD ->
                        translator.translateRecord(translationContext, result, logs, blockNumber, outputs);
                };
            } else {
                return (T) switch(view) {
                    case RECEIPT ->
                        new RecordSource.IdentifiedReceipt(translationContext.txnId(), translator.translateReceipt(translationContext, result, blockNumber));
                    case RECORD ->
                        translator.translateRecord(translationContext, result, null, blockNumber);
                };
            }
        }
    }

    public Output build(final boolean topLevel, @Nullable final List<StateChange> groupStateChanges) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public StreamBuilder stateChanges(@NonNull List<StateChange> stateChanges) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<StateChange> getStateChanges() {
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

    @Override
    public BlockStreamBuilder functionality(@NonNull final HederaFunctionality functionality) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public ReversingBehavior reversingBehavior() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getNumAutoAssociations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HederaFunctionality functionality() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ScheduleID scheduleID() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public BlockStreamBuilder parentConsensus(@NonNull final Instant parentConsensus) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public StreamBuilder triggeringParentConsensus(@NonNull final Instant at) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public BlockStreamBuilder consensusTimestamp(@NonNull final Instant now) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public BlockStreamBuilder signedTx(@NonNull final SignedTransaction signedTx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BlockStreamBuilder serializedSignedTx(@Nullable final Bytes serializedSignedTx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public TransactionID transactionID() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public BlockStreamBuilder transactionID(@NonNull final TransactionID transactionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public BlockStreamBuilder syncBodyIdFromRecordId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public BlockStreamBuilder memo(@NonNull final String memo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long transactionFee() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public BlockStreamBuilder transactionFee(final long transactionFee) {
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
    public BlockStreamBuilder contractCallResult(@Nullable final ContractFunctionResult contractCallResult) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public EthereumTransactionStreamBuilder newSenderNonce(final long senderNonce) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public BlockStreamBuilder changedNonceInfo(@NonNull final List<ContractNonceInfo> nonceInfos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public ContractOperationStreamBuilder createdContractIds(@NonNull final List<ContractID> contractIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public BlockStreamBuilder evmCallTransactionResult(@Nullable final EvmTransactionResult result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public ContractCallStreamBuilder addLogs(@NonNull final List<EvmTransactionLog> logs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public BlockStreamBuilder contractCreateResult(@Nullable ContractFunctionResult contractCreateResult) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public ContractCreateStreamBuilder evmCreateTransactionResult(@Nullable final EvmTransactionResult result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public TransferList transferList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public BlockStreamBuilder transferList(@Nullable final TransferList transferList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setReplayedFees(@NonNull final TransferList transferList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public BlockStreamBuilder tokenTransferLists(@NonNull final List<TokenTransferList> tokenTransferLists) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<TokenTransferList> tokenTransferLists() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public BlockStreamBuilder tokenType(@NonNull final TokenType tokenType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BlockStreamBuilder addPendingAirdrop(@NonNull final PendingAirdropRecord pendingAirdropRecord) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public BlockStreamBuilder scheduleRef(@NonNull final ScheduleID scheduleRef) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public BlockStreamBuilder assessedCustomFees(@NonNull final List<AssessedCustomFee> assessedCustomFees) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public BlockStreamBuilder addAutomaticTokenAssociation(@NonNull final TokenAssociation automaticTokenAssociation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public BlockStreamBuilder ethereumHash(@NonNull final Bytes ethereumHash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public BlockStreamBuilder paidStakingRewards(@NonNull final List<AccountAmount> paidStakingRewards) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public BlockStreamBuilder entropyNumber(final int num) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public BlockStreamBuilder entropyBytes(@NonNull final Bytes prngBytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public BlockStreamBuilder evmAddress(@NonNull final Bytes evmAddress) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public List<AssessedCustomFee> getAssessedCustomFees() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public BlockStreamBuilder status(@NonNull final ResponseCodeEnum status) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public ResponseCodeEnum status() {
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

    @Override
    @NonNull
    public BlockStreamBuilder accountID(@Nullable final AccountID accountID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public BlockStreamBuilder fileID(@NonNull final FileID fileID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public BlockStreamBuilder contractID(@Nullable final ContractID contractID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public BlockStreamBuilder createdContractID(@Nullable ContractID contractID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public ContractCreateStreamBuilder createdEvmAddress(@Nullable Bytes evmAddress) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public BlockStreamBuilder exchangeRate(@Nullable final ExchangeRateSet exchangeRate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public BlockStreamBuilder congestionMultiplier(final long congestionMultiplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public BlockStreamBuilder highVolumePricingMultiplier(final long highVolumePricingMultiplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public BlockStreamBuilder blockNumber(final Long blockNumber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public BlockStreamBuilder topicID(@NonNull final TopicID topicID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public BlockStreamBuilder topicSequenceNumber(final long topicSequenceNumber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public BlockStreamBuilder topicRunningHash(@NonNull final Bytes topicRunningHash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public BlockStreamBuilder topicRunningHashVersion(final long topicRunningHashVersion) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public BlockStreamBuilder tokenID(@NonNull final TokenID tokenId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TokenID tokenID() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public BlockStreamBuilder nodeID(final long nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public BlockStreamBuilder registeredNodeID(final long registeredNodeID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public BlockStreamBuilder newTotalSupply(final long newTotalSupply) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getNewTotalSupply() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public BlockStreamBuilder scheduleID(@NonNull final ScheduleID scheduleID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public BlockStreamBuilder scheduledTransactionID(@NonNull final TransactionID scheduledTransactionID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public BlockStreamBuilder serialNumbers(@NonNull final List<Long> serialNumbers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public List<Long> serialNumbers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public BlockStreamBuilder addContractStateChanges(@NonNull final ContractStateChanges contractStateChanges, final boolean isMigration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public BlockStreamBuilder addContractSlotUsages(@NonNull final List<ContractSlotUsage> slotUsages) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public BlockStreamBuilder addContractActions(@NonNull final ContractActions contractActions, final boolean isMigration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public BlockStreamBuilder addActions(@NonNull final List<ContractAction> actions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public BlockStreamBuilder addContractBytecode(@NonNull final ContractBytecode contractBytecode, final boolean isMigration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public BlockStreamBuilder addInitcode(@NonNull final ExecutedInitcode initcode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasTraceDataSizeLimitExceeded() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void clearContractTraceData() {
        logs = null;
        slotUsages = null;
        contractSlotUsagesTraceDataSize = 0;
        contractActions = null;
        contractActionsTraceDataSize = 0;
        initcode = null;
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

    private static long positiveSizeOf(final int measuredSize) {
        return measuredSize < 0 ? Long.MAX_VALUE : measuredSize;
    }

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

    @Override
    @NonNull
    public TransactionBody transactionBody() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public List<AccountAmount> getPaidStakingRewards() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public HandleContext.TransactionCategory category() {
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

    @Override
    public void nullOutSideEffectFields() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    private BlockItem transactionResultBlockItem() {
        if (!automaticTokenAssociations.isEmpty()) {
            automaticTokenAssociations.sort(TOKEN_ASSOCIATION_COMPARATOR);
            transactionResultBuilder.automaticTokenAssociations(automaticTokenAssociations);
        }
        if (!assessedCustomFees.isEmpty()) {
            transactionResultBuilder.assessedCustomFees(assessedCustomFees);
        }
        return BlockItem.newBuilder().transactionResult(transactionResultBuilder.transferList(transferList).build()).build();
    }

    private TransactionBody inProgressBody() {
        try {
            return TransactionBody.PROTOBUF.parseStrict(signedTx.bodyBytes().toReadableSequentialData());
        } catch (Exception e) {
            throw new IllegalStateException("Record being built for unparseable transaction", e);
        }
    }

    private void addOutputItemsTo(@NonNull final List<BlockItem> items) {
        if (utilPrngOutputItem != null) {
            items.add(utilPrngOutputItem);
        }
        if (evmTransactionResult != null || ethereumHash.length() > 0) {
            final var builder = TransactionOutput.newBuilder();
            switch(requireNonNull(contractOpType)) {
                case CREATE ->
                    builder.contractCreate(CreateContractOutput.newBuilder().evmTransactionResult(evmTransactionResult).build());
                case CALL ->
                    builder.contractCall(CallContractOutput.newBuilder().evmTransactionResult(evmTransactionResult).build());
                case ETH_CALL ->
                    builder.ethereumCall(EthereumOutput.newBuilder().evmCallTransactionResult(ethEvmTransactionResult()).build());
                case ETH_CREATE ->
                    builder.ethereumCall(EthereumOutput.newBuilder().evmCreateTransactionResult(ethEvmTransactionResult()).build());
                case ETH_THROTTLED ->
                    builder.ethereumCall(EthereumOutput.DEFAULT);
            }
            items.add(itemWith(builder));
        }
        if (createsOrDeletesSchedule && scheduledTransactionId != null) {
            items.add(itemWith(TransactionOutput.newBuilder().createSchedule(CreateScheduleOutput.newBuilder().scheduleId(scheduleId).scheduledTransactionId(scheduledTransactionId).build())));
        } else if (scheduledTransactionId != null) {
            items.add(itemWith(TransactionOutput.newBuilder().signSchedule(SignScheduleOutput.newBuilder().scheduledTransactionId(scheduledTransactionId).build())));
        }
        if (functionality == CRYPTO_CREATE && accountId != null) {
            items.add(itemWith(TransactionOutput.newBuilder().accountCreate(CreateAccountOutput.newBuilder().createdAccountId(accountId).build())));
        }
    }

    /**
     * If the Ethereum call data was hydrated from a file, and we have the function parameters available,
     * returns a copy of the {@link EvmTransactionResult} with the internal call context cleared except for
     * the call data.
     * <p>
     * Otherwise returns a {@link EvmTransactionResult} with its internal context cleared.
     * @return the {@link EvmTransactionResult} appropriate for an {@link EthereumOutput} item
     */
    @Nullable
    private EvmTransactionResult ethEvmTransactionResult() {
        if (evmTransactionResult == null) {
            return null;
        }
        if (!evmTransactionResult.hasInternalCallContext()) {
            return evmTransactionResult;
        }
        return evmTransactionResult.copyBuilder().internalCallContext((InternalCallContext) null).build();
    }

    private BlockItem itemWith(@NonNull final TransactionOutput.Builder output) {
        return BlockItem.newBuilder().transactionOutput(output).build();
    }

    /**
     * Returns the {@link TranslationContext} that will be needed to easily translate this builder's items into
     * a {@link TransactionRecord} or {@link TransactionReceipt} if needed to answer a query.
     * @return the translation context
     */
    private TranslationContext translationContext() {
        return switch(requireNonNull(functionality)) {
            case HOOK_DISPATCH, CONTRACT_CALL, CONTRACT_CREATE, CONTRACT_DELETE, CONTRACT_UPDATE, ETHEREUM_TRANSACTION ->
                new ContractOpContext(memo, translationContextExchangeRates, transactionId, signedTx, functionality, contractId, evmAddress.length() > 0 ? evmAddress : null, changedNonceInfos, createdContractIds, senderNonce, evmTransactionResult == null ? null : evmTransactionResult.internalCallContext(), ethereumHash, serializedSignedTx);
            case CRYPTO_CREATE, CRYPTO_UPDATE ->
                new CryptoOpContext(memo, translationContextExchangeRates, transactionId, signedTx, functionality, accountId, evmAddress, serializedSignedTx);
            case FILE_CREATE ->
                new FileOpContext(memo, translationContextExchangeRates, transactionId, signedTx, functionality, fileId, serializedSignedTx);
            case NODE_CREATE ->
                new NodeOpContext(memo, translationContextExchangeRates, transactionId, signedTx, functionality, nodeId, serializedSignedTx);
            case REGISTERED_NODE_CREATE ->
                new NodeOpContext(memo, translationContextExchangeRates, transactionId, signedTx, functionality, registeredNodeId, serializedSignedTx);
            case SCHEDULE_DELETE ->
                new ScheduleOpContext(memo, translationContextExchangeRates, transactionId, signedTx, functionality, scheduleId, serializedSignedTx);
            case CONSENSUS_SUBMIT_MESSAGE ->
                new SubmitOpContext(memo, translationContextExchangeRates, transactionId, signedTx, functionality, runningHash, runningHashVersion, sequenceNumber, serializedSignedTx);
            case TOKEN_AIRDROP ->
                {
                    if (!pendingAirdropRecords.isEmpty()) {
                        pendingAirdropRecords.sort(PENDING_AIRDROP_RECORD_COMPARATOR);
                    }
                    yield new AirdropOpContext(memo, translationContextExchangeRates, transactionId, signedTx, functionality, pendingAirdropRecords, serializedSignedTx);
                }
            case TOKEN_MINT ->
                new MintOpContext(memo, translationContextExchangeRates, transactionId, signedTx, functionality, serialNumbers, newTotalSupply, serializedSignedTx);
            case TOKEN_BURN, TOKEN_ACCOUNT_WIPE ->
                new SupplyChangeOpContext(memo, translationContextExchangeRates, transactionId, signedTx, functionality, newTotalSupply, serializedSignedTx);
            case TOKEN_CREATE ->
                new TokenOpContext(memo, translationContextExchangeRates, transactionId, signedTx, functionality, tokenId, serializedSignedTx);
            case CONSENSUS_CREATE_TOPIC ->
                new TopicOpContext(memo, translationContextExchangeRates, transactionId, signedTx, functionality, topicId, serializedSignedTx);
            default ->
                new BaseOpContext(memo, translationContextExchangeRates, transactionId, signedTx, functionality, serializedSignedTx);
        };
    }
}
