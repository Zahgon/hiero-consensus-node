// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.token.impl.handlers;

import static com.hedera.hapi.node.base.ResponseCodeEnum.CUSTOM_FEE_CHARGING_EXCEEDED_MAX_ACCOUNT_AMOUNTS;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INSUFFICIENT_PAYER_BALANCE_FOR_CUSTOM_FEE;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INSUFFICIENT_SENDER_ACCOUNT_BALANCE_FOR_CUSTOM_FEE;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_TRANSACTION_BODY;
import static com.hedera.hapi.node.base.SubType.DEFAULT;
import static com.hedera.hapi.node.base.SubType.TOKEN_FUNGIBLE_COMMON;
import static com.hedera.hapi.node.base.SubType.TOKEN_FUNGIBLE_COMMON_WITH_CUSTOM_FEES;
import static com.hedera.hapi.node.base.SubType.TOKEN_NON_FUNGIBLE_UNIQUE;
import static com.hedera.hapi.node.base.SubType.TOKEN_NON_FUNGIBLE_UNIQUE_WITH_CUSTOM_FEES;
import static com.hedera.node.app.hapi.fees.usage.SingletonUsageProperties.USAGE_PROPERTIES;
import static com.hedera.node.app.hapi.fees.usage.crypto.CryptoOpsUsage.LONG_ACCOUNT_AMOUNT_BYTES;
import static com.hedera.node.app.hapi.fees.usage.token.TokenOpsUsage.LONG_BASIC_ENTITY_ID_SIZE;
import static com.hedera.node.app.hapi.fees.usage.token.entities.TokenEntitySizes.TOKEN_ENTITY_SIZES;
import static com.hedera.node.app.hapi.utils.CommonUtils.clampedAdd;
import static com.hedera.node.app.hapi.utils.CommonUtils.clampedMultiply;
import static com.hedera.node.app.spi.workflows.PreCheckException.validateTruePreCheck;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.AccountAmount;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.EvmHookCall;
import com.hedera.hapi.node.base.HederaFunctionality;
import com.hedera.hapi.node.base.HookCall;
import com.hedera.hapi.node.base.NftTransfer;
import com.hedera.hapi.node.base.SubType;
import com.hedera.hapi.node.base.TokenID;
import com.hedera.hapi.node.base.TokenTransferList;
import com.hedera.hapi.node.base.TransferList;
import com.hedera.hapi.node.state.token.Account;
import com.hedera.hapi.node.state.token.Nft;
import com.hedera.hapi.node.state.token.Token;
import com.hedera.hapi.node.token.CryptoTransferTransactionBody;
import com.hedera.hapi.node.transaction.AssessedCustomFee;
import com.hedera.node.app.service.entityid.EntityIdFactory;
import com.hedera.node.app.service.token.ReadableAccountStore;
import com.hedera.node.app.service.token.ReadableNftStore;
import com.hedera.node.app.service.token.ReadableTokenRelationStore;
import com.hedera.node.app.service.token.ReadableTokenStore;
import com.hedera.node.app.service.token.impl.handlers.transfer.CustomFeeAssessmentStep;
import com.hedera.node.app.service.token.impl.handlers.transfer.TransferContextImpl;
import com.hedera.node.app.service.token.impl.handlers.transfer.TransferExecutor;
import com.hedera.node.app.service.token.impl.handlers.transfer.hooks.HookCallsFactory;
import com.hedera.node.app.service.token.impl.validators.CryptoTransferValidator;
import com.hedera.node.app.service.token.records.CryptoTransferStreamBuilder;
import com.hedera.node.app.spi.fees.FeeContext;
import com.hedera.node.app.spi.fees.Fees;
import com.hedera.node.app.spi.workflows.HandleContext;
import com.hedera.node.app.spi.workflows.HandleException;
import com.hedera.node.app.spi.workflows.PreCheckException;
import com.hedera.node.app.spi.workflows.PreHandleContext;
import com.hedera.node.app.spi.workflows.PureChecksContext;
import com.hedera.node.app.spi.workflows.TransactionHandler;
import com.hedera.node.app.spi.workflows.WarmupContext;
import com.hedera.node.app.spi.workflows.record.StreamBuilder;
import com.hedera.node.config.data.AccountsConfig;
import com.hedera.node.config.data.ContractsConfig;
import com.hedera.node.config.data.FeesConfig;
import com.hedera.node.config.data.HooksConfig;
import com.hedera.node.config.data.LedgerConfig;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * This class contains all workflow-related functionality regarding {@link
 * HederaFunctionality#CRYPTO_TRANSFER}.
 */
@Singleton
public class CryptoTransferHandler extends TransferExecutor implements TransactionHandler {

    private final CryptoTransferValidator validator;

    private final boolean enforceMonoServiceRestrictionsOnAutoCreationCustomFeePayments;

    /**
     * Summary of hook usage and total gas.
     */
    public record HookInfo(int numHookInvocations, long totalGasLimitOfHooks) {

        public static final HookInfo NO_HOOKS = new HookInfo(0, 0L);
    }

    /**
     * Default constructor for injection.
     *
     * @param validator the validator to use to validate the transaction
     */
    @Inject
    public CryptoTransferHandler(@NonNull final CryptoTransferValidator validator, @NonNull final HookCallsFactory hookCallsFactory, @NonNull final EntityIdFactory entityIdFactory) {
        this(validator, true, hookCallsFactory, entityIdFactory);
    }

    /**
     * Constructor for injection with the option to enforce mono-service restrictions on auto-creation custom fee.
     *
     * @param validator the validator to use to validate the transaction
     * @param enforceMonoServiceRestrictionsOnAutoCreationCustomFeePayments whether to enforce mono-service restrictions
     */
    public CryptoTransferHandler(@NonNull final CryptoTransferValidator validator, final boolean enforceMonoServiceRestrictionsOnAutoCreationCustomFeePayments, @NonNull final HookCallsFactory hookCallsFactory, @NonNull final EntityIdFactory entityIdFactory) {
        super(validator, hookCallsFactory, entityIdFactory);
        this.validator = validator;
        this.enforceMonoServiceRestrictionsOnAutoCreationCustomFeePayments = enforceMonoServiceRestrictionsOnAutoCreationCustomFeePayments;
    }

    @Override
    public void preHandle(@NonNull final PreHandleContext context) throws PreCheckException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void pureChecks(@NonNull final PureChecksContext context) throws PreCheckException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void warm(@NonNull final WarmupContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void warmNftTransfer(@NonNull final ReadableAccountStore accountStore, @NonNull final ReadableTokenStore tokenStore, @NonNull final ReadableNftStore nftStore, @NonNull final ReadableTokenRelationStore tokenRelationStore, @NonNull final TokenID tokenID, @NonNull final NftTransfer nftTransfer) {
        // warm sender
        nftTransfer.ifSenderAccountID(senderAccountID -> {
            final Account sender = accountStore.getAliasedAccountById(senderAccountID);
            if (sender != null) {
                sender.ifHeadNftId(nftStore::warm);
            }
            tokenRelationStore.warm(senderAccountID, tokenID);
        });
        // warm receiver
        nftTransfer.ifReceiverAccountID(receiverAccountID -> {
            final Account receiver = accountStore.getAliasedAccountById(receiverAccountID);
            if (receiver != null) {
                receiver.ifHeadTokenId(headTokenID -> {
                    tokenRelationStore.warm(receiverAccountID, headTokenID);
                    tokenStore.warm(headTokenID);
                });
                receiver.ifHeadNftId(nftStore::warm);
            }
            tokenRelationStore.warm(receiverAccountID, tokenID);
        });
        // warm neighboring NFTs
        final Nft nft = nftStore.get(tokenID, nftTransfer.serialNumber());
        if (nft != null) {
            nft.ifOwnerPreviousNftId(nftStore::warm);
            nft.ifOwnerNextNftId(nftStore::warm);
        }
    }

    @Override
    public void handle(@NonNull final HandleContext context) throws HandleException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public Fees calculateFees(@NonNull final FeeContext feeContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static HookInfo getHookInfo(@NonNull final CryptoTransferTransactionBody op, final long maxGasPerTransaction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long chargeableGasLimit(@NonNull final HookCall call, final long maxGasPerTransaction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long chargeableGasLimit(long nominalGasLimit, final long maxGasPerTransaction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Adds gas from pre-tx and pre+post allowance hooks on an account transfer.
     */
    private static HookInfo getTotalHookGasIfAny(@NonNull final AccountAmount aa, final long maxGasPerTransaction) {
        final var hasPreTxHook = aa.hasPreTxAllowanceHook();
        final var hasPrePostTxHook = aa.hasPrePostTxAllowanceHook();
        if (!hasPreTxHook && !hasPrePostTxHook) {
            return HookInfo.NO_HOOKS;
        }
        long gas = 0L;
        int numHooks = 0;
        if (hasPreTxHook) {
            gas = clampedAdd(gas, chargeableGasLimit(aa.preTxAllowanceHookOrThrow(), maxGasPerTransaction));
            numHooks++;
        }
        if (hasPrePostTxHook) {
            final long gasPerCall = chargeableGasLimit(aa.prePostTxAllowanceHookOrThrow(), maxGasPerTransaction);
            gas = clampedAdd(clampedAdd(gas, gasPerCall), gasPerCall);
            numHooks += 2;
        }
        return new HookInfo(numHooks, gas);
    }

    /**
     * Adds gas from sender/receiver allowance hooks (pre-tx and pre+post) on an NFT transfer.
     */
    private static HookInfo addNftHookGas(@NonNull final NftTransfer nft, final long maxGasPerTransaction) {
        final var hasSenderPre = nft.hasPreTxSenderAllowanceHook();
        final var hasSenderPrePost = nft.hasPrePostTxSenderAllowanceHook();
        final var hasReceiverPre = nft.hasPreTxReceiverAllowanceHook();
        final var hasReceiverPrePost = nft.hasPrePostTxReceiverAllowanceHook();
        if (!(hasSenderPre || hasSenderPrePost || hasReceiverPre || hasReceiverPrePost)) {
            return HookInfo.NO_HOOKS;
        }
        long gas = 0L;
        int numHooks = 0;
        if (hasSenderPre) {
            gas = clampedAdd(gas, chargeableGasLimit(nft.preTxSenderAllowanceHookOrThrow(), maxGasPerTransaction));
            numHooks++;
        }
        if (hasSenderPrePost) {
            final long gasPerCall = chargeableGasLimit(nft.prePostTxSenderAllowanceHookOrThrow(), maxGasPerTransaction);
            gas = clampedAdd(clampedAdd(gas, gasPerCall), gasPerCall);
            numHooks += 2;
        }
        if (hasReceiverPre) {
            gas = clampedAdd(gas, chargeableGasLimit(nft.preTxReceiverAllowanceHookOrThrow(), maxGasPerTransaction));
            numHooks++;
        }
        if (hasReceiverPrePost) {
            final long gasPerCall = chargeableGasLimit(nft.prePostTxReceiverAllowanceHookOrThrow(), maxGasPerTransaction);
            gas = clampedAdd(clampedAdd(gas, gasPerCall), gasPerCall);
            numHooks += 2;
        }
        return new HookInfo(numHooks, gas);
    }

    /**
     * Get the subType based on the number of NFT ownership changes, number of fungible token transfers,
     * number of custom fee hbar transfers, number of custom fee token transfers and whether the transaction
     * tried and failed to use custom fees.
     *
     * @param numNftOwnershipChanges number of NFT ownership changes
     * @param numFungibleTokenTransfers number of fungible token transfers
     * @param customFeeHbarTransfers number of custom fee hbar transfers
     * @param customFeeTokenTransfers number of custom fee token transfers
     * @param triedAndFailedToUseCustomFees whether the transaction tried and failed while validating custom fees.
     * If the failure includes custom fee error codes, the fee charged should not
     * use SubType.DEFAULT.
     * @return the subType
     */
    private static SubType getSubType(final int numNftOwnershipChanges, final int numFungibleTokenTransfers, final int customFeeHbarTransfers, final int customFeeTokenTransfers, final boolean triedAndFailedToUseCustomFees) {
        if (triedAndFailedToUseCustomFees) {
            return TOKEN_FUNGIBLE_COMMON_WITH_CUSTOM_FEES;
        }
        if (numNftOwnershipChanges != 0) {
            if (customFeeHbarTransfers > 0 || customFeeTokenTransfers > 0) {
                return TOKEN_NON_FUNGIBLE_UNIQUE_WITH_CUSTOM_FEES;
            }
            return TOKEN_NON_FUNGIBLE_UNIQUE;
        }
        if (numFungibleTokenTransfers != 0) {
            if (customFeeHbarTransfers > 0 || customFeeTokenTransfers > 0) {
                return TOKEN_FUNGIBLE_COMMON_WITH_CUSTOM_FEES;
            }
            return TOKEN_FUNGIBLE_COMMON;
        }
        return DEFAULT;
    }

    /**
     * Utility to merge two partial HookInfo results.
     */
    private static HookInfo merge(final HookInfo a, final HookInfo b) {
        if (a == HookInfo.NO_HOOKS) {
            return b;
        } else if (b == HookInfo.NO_HOOKS) {
            return a;
        } else {
            return new HookInfo(a.numHookInvocations() + b.numHookInvocations(), clampedAdd(a.totalGasLimitOfHooks(), b.totalGasLimitOfHooks()));
        }
    }
}
