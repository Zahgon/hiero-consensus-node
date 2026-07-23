// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.token.impl.validators;

import static com.hedera.hapi.node.base.ResponseCodeEnum.ACCOUNT_REPEATED_IN_ACCOUNT_AMOUNTS;
import static com.hedera.hapi.node.base.ResponseCodeEnum.BAD_HOOK_REQUEST;
import static com.hedera.hapi.node.base.ResponseCodeEnum.BATCH_SIZE_LIMIT_EXCEEDED;
import static com.hedera.hapi.node.base.ResponseCodeEnum.CANNOT_SET_HOOKS_AND_APPROVAL;
import static com.hedera.hapi.node.base.ResponseCodeEnum.EMPTY_TOKEN_TRANSFER_ACCOUNT_AMOUNTS;
import static com.hedera.hapi.node.base.ResponseCodeEnum.HOOKS_EXECUTIONS_REQUIRE_TOP_LEVEL_CRYPTO_TRANSFER;
import static com.hedera.hapi.node.base.ResponseCodeEnum.HOOKS_NOT_ENABLED;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INSUFFICIENT_GAS;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_ACCOUNT_AMOUNTS;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_ACCOUNT_ID;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_TOKEN_ID;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_TOKEN_NFT_SERIAL_NUMBER;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_TRANSFER_ACCOUNT_ID;
import static com.hedera.hapi.node.base.ResponseCodeEnum.NOT_SUPPORTED;
import static com.hedera.hapi.node.base.ResponseCodeEnum.TOKEN_ID_REPEATED_IN_TOKEN_LIST;
import static com.hedera.hapi.node.base.ResponseCodeEnum.TOKEN_TRANSFER_LIST_SIZE_LIMIT_EXCEEDED;
import static com.hedera.hapi.node.base.ResponseCodeEnum.TOO_MANY_HOOK_INVOCATIONS;
import static com.hedera.hapi.node.base.ResponseCodeEnum.TRANSFERS_NOT_ZERO_SUM_FOR_TOKEN;
import static com.hedera.hapi.node.base.ResponseCodeEnum.TRANSFER_LIST_SIZE_LIMIT_EXCEEDED;
import static com.hedera.hapi.node.base.ResponseCodeEnum.TRANSFER_TO_FEE_COLLECTION_ACCOUNT_NOT_ALLOWED;
import static com.hedera.node.app.hapi.utils.contracts.HookUtils.hasHookExecutions;
import static com.hedera.node.app.spi.validation.Validations.validateAccountID;
import static com.hedera.node.app.spi.workflows.HandleException.validateTrue;
import static com.hedera.node.app.spi.workflows.PreCheckException.validateFalsePreCheck;
import static com.hedera.node.app.spi.workflows.PreCheckException.validateTruePreCheck;
import static java.math.BigInteger.ZERO;
import com.hedera.hapi.node.base.AccountAmount;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.NftTransfer;
import com.hedera.hapi.node.base.TokenID;
import com.hedera.hapi.node.base.TokenTransferList;
import com.hedera.hapi.node.base.TransferList;
import com.hedera.hapi.node.token.CryptoTransferTransactionBody;
import com.hedera.node.app.service.entityid.EntityIdFactory;
import com.hedera.node.app.spi.workflows.HandleContext;
import com.hedera.node.app.spi.workflows.HandleException;
import com.hedera.node.app.spi.workflows.PreCheckException;
import com.hedera.node.config.data.AccountsConfig;
import com.hedera.node.config.data.HooksConfig;
import com.hedera.node.config.data.LedgerConfig;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.math.BigInteger;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * A validator for the crypto transfer transaction.
 */
@Singleton
public class CryptoTransferValidator {

    private final EntityIdFactory entityIdFactory;

    /**
     * Default constructor for injection.
     */
    @Inject
    public CryptoTransferValidator(final EntityIdFactory entityIdFactory) {
        // For Dagger injection
        this.entityIdFactory = entityIdFactory;
    }

    public void pureChecks(@NonNull final CryptoTransferTransactionBody op) throws PreCheckException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void validateSemantics(@NonNull final CryptoTransferTransactionBody op, @NonNull final LedgerConfig ledgerConfig, @NonNull final AccountsConfig accountsConfig, @NonNull final HooksConfig hooksConfig, final HandleContext.TransactionCategory category, @NonNull final AccountID payer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Verify that no credits are going to the fee collection account
     *
     * @param transferList token transfer list
     * @param feeCollectionAccount fee collection account
     */
    private void validateNoCreditsToFeeCollectionAccount(final TokenTransferList transferList, final AccountID feeCollectionAccount) {
        validateTrue(transferList.transfers().stream().noneMatch(aa -> (aa.amount() > 0 && aa.accountID().equals(feeCollectionAccount))), TRANSFER_TO_FEE_COLLECTION_ACCOUNT_NOT_ALLOWED);
        validateTrue(transferList.nftTransfers().stream().noneMatch(nftTransfer -> nftTransfer.receiverAccountID().equals(feeCollectionAccount)), TRANSFER_TO_FEE_COLLECTION_ACCOUNT_NOT_ALLOWED);
    }

    private void validateHookGasLimitAndInvocations(final CryptoTransferTransactionBody op, final HooksConfig hooksConfig) {
        final var gasLimit = hooksConfig.evmHookIntrinsicGasCost();
        var numHookInvocations = 0;
        for (final var aa : op.transfersOrElse(TransferList.DEFAULT).accountAmounts()) {
            numHookInvocations += validateFungibleTransferHooks(aa, gasLimit);
        }
        for (final var tokenTransfer : op.tokenTransfers()) {
            for (final var aa : tokenTransfer.transfers()) {
                numHookInvocations += validateFungibleTransferHooks(aa, gasLimit);
            }
            for (final var nftTransfer : tokenTransfer.nftTransfers()) {
                numHookInvocations += validateNftTransferHooks(nftTransfer, gasLimit);
            }
        }
        validateTrue(numHookInvocations <= hooksConfig.maxHookInvocationsPerTransaction(), TOO_MANY_HOOK_INVOCATIONS);
    }

    private int validateNftTransferHooks(final NftTransfer nftTransfer, final int gasLimit) {
        int numInvocations = 0;
        if (nftTransfer.hasPreTxSenderAllowanceHook()) {
            numInvocations++;
            validateTrue(nftTransfer.preTxSenderAllowanceHookOrThrow().hasEvmHookCall(), BAD_HOOK_REQUEST);
            validateTrue(nftTransfer.preTxSenderAllowanceHookOrThrow().evmHookCallOrThrow().gasLimit() > gasLimit, INSUFFICIENT_GAS);
        }
        if (nftTransfer.hasPrePostTxSenderAllowanceHook()) {
            numInvocations += 2;
            validateTrue(nftTransfer.prePostTxSenderAllowanceHookOrThrow().hasEvmHookCall(), BAD_HOOK_REQUEST);
            validateTrue(nftTransfer.prePostTxSenderAllowanceHookOrThrow().evmHookCallOrThrow().gasLimit() > gasLimit, INSUFFICIENT_GAS);
        }
        if (nftTransfer.hasPreTxReceiverAllowanceHook()) {
            numInvocations++;
            validateTrue(nftTransfer.preTxReceiverAllowanceHookOrThrow().hasEvmHookCall(), BAD_HOOK_REQUEST);
            validateTrue(nftTransfer.preTxReceiverAllowanceHookOrThrow().evmHookCallOrThrow().gasLimit() > gasLimit, INSUFFICIENT_GAS);
        }
        if (nftTransfer.hasPrePostTxReceiverAllowanceHook()) {
            numInvocations += 2;
            validateTrue(nftTransfer.prePostTxReceiverAllowanceHookOrThrow().hasEvmHookCall(), BAD_HOOK_REQUEST);
            validateTrue(nftTransfer.prePostTxReceiverAllowanceHookOrThrow().evmHookCallOrThrow().gasLimit() > gasLimit, INSUFFICIENT_GAS);
        }
        return numInvocations;
    }

    private static int validateFungibleTransferHooks(final AccountAmount aa, final int gasLimit) {
        int numInvocations = 0;
        if (aa.hasPreTxAllowanceHook()) {
            numInvocations++;
            validateTrue(aa.preTxAllowanceHookOrThrow().hasEvmHookCall(), BAD_HOOK_REQUEST);
            validateTrue(aa.preTxAllowanceHookOrThrow().evmHookCallOrThrow().gasLimit() > gasLimit, INSUFFICIENT_GAS);
        }
        if (aa.hasPrePostTxAllowanceHook()) {
            numInvocations += 2;
            validateTrue(aa.prePostTxAllowanceHookOrThrow().hasEvmHookCall(), BAD_HOOK_REQUEST);
            validateTrue(aa.prePostTxAllowanceHookOrThrow().evmHookCallOrThrow().gasLimit() > gasLimit, INSUFFICIENT_GAS);
        }
        return numInvocations;
    }

    public static void validateTokenTransfers(final List<TokenTransferList> tokenTransfers, final AllowanceStrategy allowanceStrategy) throws PreCheckException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void validateNonDuplicateFungibleTransfers(final List<AccountAmount> fungibleTransfers, final Set<AccountID> uniqueTokenAcctIds, final AllowanceStrategy allowanceStrategy) throws PreCheckException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean hasApprovalAndHookExecution(final AccountAmount acctAmount) {
        return acctAmount.isApproval() && (acctAmount.hasPreTxAllowanceHook() || acctAmount.hasPrePostTxAllowanceHook());
    }

    private static boolean hasApprovalAndHookExecution(final NftTransfer nftTransfer) {
        return nftTransfer.isApproval() && (nftTransfer.hasPreTxSenderAllowanceHook() || nftTransfer.hasPrePostTxSenderAllowanceHook());
    }

    public static void validateNftTransfers(final List<NftTransfer> nftTransfers, final Set<Long> nftIds, final AllowanceStrategy allowanceStrategy) throws PreCheckException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean isNetZeroAdjustment(@NonNull final List<AccountAmount> adjusts) {
        var net = ZERO;
        for (var adjust : adjusts) {
            net = net.add(BigInteger.valueOf(adjust.amount()));
        }
        return net.equals(ZERO);
    }

    /**
     * Enum to specify the strategy for handling allowances. For airdrops, currently we don't support allowances.
     * For crypto transfer the allowances should be supported.
     */
    public enum AllowanceStrategy {

        ALLOWANCES_ALLOWED, ALLOWANCES_REJECTED
    }
}
