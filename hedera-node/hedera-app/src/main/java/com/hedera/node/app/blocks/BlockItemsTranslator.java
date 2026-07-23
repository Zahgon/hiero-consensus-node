// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.blocks;

import static com.hedera.hapi.node.base.HederaFunctionality.CONTRACT_CALL;
import static com.hedera.hapi.node.base.HederaFunctionality.CONTRACT_CREATE;
import static com.hedera.hapi.node.base.HederaFunctionality.ETHEREUM_TRANSACTION;
import static com.hedera.hapi.node.base.HederaFunctionality.HOOK_DISPATCH;
import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.asBesuLog;
import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.bloomFor;
import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.bloomForAll;
import static com.hedera.node.app.service.token.api.ContractChangeSummary.NONCE_INFO_CONTRACT_ID_COMPARATOR;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.block.stream.output.TransactionOutput;
import com.hedera.hapi.block.stream.output.TransactionResult;
import com.hedera.hapi.block.stream.trace.EvmTransactionLog;
import com.hedera.hapi.node.contract.ContractFunctionResult;
import com.hedera.hapi.node.contract.ContractLoginfo;
import com.hedera.hapi.node.contract.EvmTransactionResult;
import com.hedera.hapi.node.transaction.TransactionReceipt;
import com.hedera.hapi.node.transaction.TransactionRecord;
import com.hedera.node.app.blocks.impl.TranslationContext;
import com.hedera.node.app.blocks.impl.contexts.AirdropOpContext;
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
import com.hedera.node.app.hapi.utils.contracts.HookUtils;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;
import org.hyperledger.besu.evm.log.Log;

/**
 * Translates a {@link TransactionResult} and, optionally, one or more {@link TransactionOutput}s within a given
 * {@link TranslationContext} into a {@link TransactionRecord} or {@link TransactionReceipt} appropriate for returning
 * from a query.
 */
public class BlockItemsTranslator {

    private static final Function<TransactionOutput, EvmTransactionResult> CONTRACT_CALL_EXTRACTOR = output -> output.contractCallOrThrow().evmTransactionResultOrThrow();

    private static final Function<TransactionOutput, EvmTransactionResult> CONTRACT_CREATE_EXTRACTOR = output -> output.contractCreateOrThrow().evmTransactionResultOrThrow();

    public static final BlockItemsTranslator BLOCK_ITEMS_TRANSLATOR = new BlockItemsTranslator();

    public TransactionReceipt translateReceipt(@NonNull final TranslationContext context, @NonNull final TransactionResult result, @Nullable final Long blockNumber, @NonNull final TransactionOutput... outputs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TransactionRecord translateRecord(@NonNull final TranslationContext context, @NonNull final TransactionResult result, @Nullable final List<EvmTransactionLog> logs, @Nullable final Long blockNumber, @NonNull final TransactionOutput... outputs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Function<TransactionOutput, ContractFunctionResult> translatingExtractor(@NonNull final Function<TransactionOutput, EvmTransactionResult> extractor, @NonNull final TranslationContext context, @Nullable final List<EvmTransactionLog> logs) {
        return output -> legacyResultFrom(extractor.apply(output), context, logs);
    }

    private ContractFunctionResult legacyResultFrom(@NonNull final EvmTransactionResult result, @NonNull final TranslationContext context, @Nullable final List<EvmTransactionLog> logs) {
        final var builder = ContractFunctionResult.newBuilder().senderId(result.senderId()).contractID(result.contractId()).contractCallResult(result.resultData()).errorMessage(result.errorMessage()).gasUsed(result.gasUsed());
        final var callContext = result.hasInternalCallContext() ? result.internalCallContextOrThrow() : context instanceof ContractOpContext contractOpContext ? contractOpContext.ethCallContext() : null;
        if (callContext != null) {
            builder.gas(callContext.gas()).amount(callContext.value()).functionParameters(callContext.callData());
        }
        if (context instanceof ContractOpContext contractContext) {
            builder.signerNonce(contractContext.senderNonce());
            if (contractContext.createdContractIds() != null) {
                builder.createdContractIDs(contractContext.createdContractIds());
            }
            if (contractContext.evmAddress() != null) {
                builder.evmAddress(contractContext.evmAddress());
            }
            final var changedNonceInfos = contractContext.changedNonceInfos();
            if (changedNonceInfos != null && !changedNonceInfos.isEmpty()) {
                final var infos = new ArrayList<>(changedNonceInfos);
                infos.sort(NONCE_INFO_CONTRACT_ID_COMPARATOR);
                builder.contractNonces(infos);
            }
            attachLogsTo(builder, logs);
        }
        return builder.build();
    }

    private void attachLogsTo(@NonNull final ContractFunctionResult.Builder builder, @Nullable final List<EvmTransactionLog> logs) {
        if (logs != null && !logs.isEmpty()) {
            final List<Log> besuLogs = new ArrayList<>(logs.size());
            final List<ContractLoginfo> verboseLogs = new ArrayList<>(logs.size());
            for (final var log : logs) {
                final var paddedTopics = log.topics().stream().map(HookUtils::leftPad32).toList();
                final var besuLog = asBesuLog(log, paddedTopics);
                besuLogs.add(besuLog);
                verboseLogs.add(ContractLoginfo.newBuilder().contractID(log.contractIdOrThrow()).topic(paddedTopics).bloom(bloomFor(besuLog)).data(log.data()).build());
            }
            builder.bloom(bloomForAll(besuLogs)).logInfo(verboseLogs);
        }
    }

    private static <T> T outputValueIfPresent(@NonNull final Predicate<TransactionOutput> filter, @NonNull final Function<TransactionOutput, T> extractor, @NonNull final TransactionOutput... outputs) {
        for (final var output : outputs) {
            if (filter.test(output)) {
                return extractor.apply(output);
            }
        }
        return null;
    }
}
