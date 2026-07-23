// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.token.impl.api;

import static com.hedera.hapi.node.base.ResponseCodeEnum.ACCOUNT_DELETED;
import static com.hedera.hapi.node.base.ResponseCodeEnum.ACCOUNT_EXPIRED_AND_PENDING_REMOVAL;
import static com.hedera.hapi.node.base.ResponseCodeEnum.ACCOUNT_HAS_PENDING_AIRDROPS;
import static com.hedera.hapi.node.base.ResponseCodeEnum.ACCOUNT_IS_LINKED_TO_A_NODE;
import static com.hedera.hapi.node.base.ResponseCodeEnum.ACCOUNT_IS_TREASURY;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INSUFFICIENT_ACCOUNT_BALANCE;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_ACCOUNT_ID;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_TRANSFER_ACCOUNT_ID;
import static com.hedera.hapi.node.base.ResponseCodeEnum.TRANSACTION_REQUIRES_ZERO_HOOKS;
import static com.hedera.hapi.node.base.ResponseCodeEnum.TRANSACTION_REQUIRES_ZERO_TOKEN_BALANCES;
import static com.hedera.hapi.node.base.ResponseCodeEnum.TRANSFER_TO_FEE_COLLECTION_ACCOUNT_NOT_ALLOWED;
import static com.hedera.hapi.node.base.ResponseCodeEnum.WRONG_HOOK_ENTITY_TYPE;
import static com.hedera.node.app.hapi.utils.keys.KeyUtils.IMMUTABILITY_SENTINEL_KEY;
import static com.hedera.node.app.spi.workflows.HandleException.validateFalse;
import static com.hedera.node.app.spi.workflows.HandleException.validateTrue;
import static java.util.Objects.requireNonNull;
import com.google.common.annotations.VisibleForTesting;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.ContractID;
import com.hedera.hapi.node.base.Key;
import com.hedera.hapi.node.state.token.Account;
import com.hedera.hapi.node.token.CryptoTransferTransactionBody;
import com.hedera.node.app.hapi.utils.EntityType;
import com.hedera.node.app.service.addressbook.ReadableAccountNodeRelStore;
import com.hedera.node.app.service.entityid.WritableEntityCounters;
import com.hedera.node.app.service.token.ReadableAccountStore;
import com.hedera.node.app.service.token.api.ContractChangeSummary;
import com.hedera.node.app.service.token.api.FeeStreamBuilder;
import com.hedera.node.app.service.token.api.TokenServiceApi;
import com.hedera.node.app.service.token.impl.WritableAccountStore;
import com.hedera.node.app.service.token.impl.validators.StakingValidator;
import com.hedera.node.app.spi.fees.Fees;
import com.hedera.node.app.spi.fees.NodeFeeAccumulator;
import com.hedera.node.app.spi.info.NetworkInfo;
import com.hedera.node.app.spi.validation.ExpiryValidator;
import com.hedera.node.app.spi.workflows.HandleException;
import com.hedera.node.app.spi.workflows.record.DeleteCapableTransactionStreamBuilder;
import com.hedera.node.app.spi.workflows.record.StreamBuilder;
import com.hedera.node.config.data.AccountsConfig;
import com.hedera.node.config.data.HederaConfig;
import com.hedera.node.config.data.LedgerConfig;
import com.hedera.node.config.data.NodesConfig;
import com.hedera.node.config.data.StakingConfig;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.swirlds.config.api.Configuration;
import com.swirlds.state.spi.WritableStates;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.function.LongConsumer;
import java.util.function.ObjLongConsumer;
import java.util.function.Predicate;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Implements {@link TokenServiceApi} via {@link WritableAccountStore} calls.
 */
public class TokenServiceApiImpl implements TokenServiceApi {

    private static final Logger logger = LogManager.getLogger(TokenServiceApiImpl.class);

    private final WritableAccountStore accountStore;

    private final NodeFeeAccumulator nodeFeeAccumulator;

    private final AccountID nodeRewardAccountID;

    private final AccountID feeCollectionAccountID;

    private final NodesConfig nodesConfig;

    private final Predicate<CryptoTransferTransactionBody> customFeeTest;

    private final StakingConfig stakingConfig;

    private final AccountID fundingAccountID;

    private final AccountID stakingRewardAccountID;

    /**
     * Constructs a {@link TokenServiceApiImpl}.Used only in tests
     *
     * @param config the configuration
     * @param writableStates the writable states
     * @param customFeeTest a predicate for determining if a transfer has custom fees
     * @param entityCounters the entity counters
     */
    @VisibleForTesting
    public TokenServiceApiImpl(@NonNull final Configuration config, @NonNull final WritableStates writableStates, @NonNull final Predicate<CryptoTransferTransactionBody> customFeeTest, @NonNull final WritableEntityCounters entityCounters) {
        this(config, writableStates, customFeeTest, entityCounters, NodeFeeAccumulator.NOOP);
    }

    /**
     * Constructs a {@link TokenServiceApiImpl} with a node fee accumulator.
     *
     * @param config the configuration
     * @param writableStates the writable states
     * @param customFeeTest a predicate for determining if a transfer has custom fees
     * @param entityCounters the entity counters
     * @param nodeFeeAccumulator the accumulator for node fees (used for in-memory fee accumulation)
     */
    public TokenServiceApiImpl(@NonNull final Configuration config, @NonNull final WritableStates writableStates, @NonNull final Predicate<CryptoTransferTransactionBody> customFeeTest, @NonNull final WritableEntityCounters entityCounters, @NonNull final NodeFeeAccumulator nodeFeeAccumulator) {
        this.customFeeTest = customFeeTest;
        requireNonNull(config);
        this.accountStore = new WritableAccountStore(writableStates, entityCounters);
        this.nodeFeeAccumulator = requireNonNull(nodeFeeAccumulator);
        nodesConfig = config.getConfigData(NodesConfig.class);
        stakingConfig = config.getConfigData(StakingConfig.class);
        // Compute the account ID's for funding (normally 0.0.98) and staking rewards (normally 0.0.800).
        final var hederaConfig = config.getConfigData(HederaConfig.class);
        fundingAccountID = AccountID.newBuilder().shardNum(hederaConfig.shard()).realmNum(hederaConfig.realm()).accountNum(config.getConfigData(LedgerConfig.class).fundingAccount()).build();
        stakingRewardAccountID = AccountID.newBuilder().shardNum(hederaConfig.shard()).realmNum(hederaConfig.realm()).accountNum(config.getConfigData(AccountsConfig.class).stakingRewardAccount()).build();
        nodeRewardAccountID = AccountID.newBuilder().shardNum(hederaConfig.shard()).realmNum(hederaConfig.realm()).accountNum(config.getConfigData(AccountsConfig.class).nodeRewardAccount()).build();
        feeCollectionAccountID = AccountID.newBuilder().shardNum(hederaConfig.shard()).realmNum(hederaConfig.realm()).accountNum(config.getConfigData(AccountsConfig.class).feeCollectionAccount()).build();
    }

    @Override
    public void assertValidStakingElectionForCreation(final boolean hasDeclineRewardChange, @NonNull final String stakedIdKind, @Nullable final AccountID stakedAccountIdInOp, @Nullable final Long stakedNodeIdInOp, @NonNull final ReadableAccountStore accountStore, @NonNull final NetworkInfo networkInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void assertValidStakingElectionForUpdate(final boolean hasDeclineRewardChange, @NonNull final String stakedIdKind, @Nullable final AccountID stakedAccountIdInOp, @Nullable final Long stakedNodeIdInOp, @NonNull final ReadableAccountStore accountStore, @NonNull final NetworkInfo networkInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void markAsContract(@NonNull final AccountID accountId, @Nullable AccountID autoRenewAccountId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void finalizeHollowAccountAsContract(@NonNull final AccountID hollowAccountId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void deleteContract(@NonNull final ContractID contractId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void incrementParentNonce(@NonNull final ContractID parentId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void incrementSenderNonce(@NonNull final AccountID senderId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setNonce(@NonNull final AccountID accountId, final long nonce) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void transferFromTo(@NonNull AccountID fromId, @NonNull AccountID toId, long amount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ContractChangeSummary summarizeContractChanges() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void updateStorageMetadata(@NonNull final ContractID contractID, @NonNull final Bytes firstKey, final int netChangeInSlotsUsed) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void updateHookStorageSlots(@NonNull final AccountID accountId, final int netChangeInSlotsUsed, final boolean requireContract) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Fees chargeFee(@NonNull final AccountID payerId, final long amount, @NonNull final StreamBuilder streamBuilder, @Nullable final ObjLongConsumer<AccountID> cb) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void refundFee(@NonNull final AccountID payerId, final long amount, @NonNull final FeeStreamBuilder rb) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Fees chargeFees(@NonNull AccountID payerId, @NonNull final AccountID nodeAccountId, @NonNull Fees fees, @NonNull final FeeStreamBuilder rb, @Nullable final ObjLongConsumer<AccountID> cb, @NonNull final LongConsumer onNodeFee) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void refundFees(@NonNull final AccountID payerId, @NonNull final AccountID nodeAccountId, @NonNull final Fees fees, @NonNull final FeeStreamBuilder rb, @NonNull final LongConsumer onNodeRefund) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long originalKvUsageFor(@NonNull final ContractID id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void updateContract(Account contract) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A utility method that charges (debits) the payer up to the given total fee. If the payer account doesn't exist,
     * then an exception is thrown.
     *
     * @param payerAccount the account to charge
     * @param amount the maximum amount to charge
     */
    private void chargePayer(@NonNull final Account payerAccount, final long amount, @Nullable final ObjLongConsumer<AccountID> cb) {
        if (amount > payerAccount.tinybarBalance()) {
            throw new IllegalArgumentException("Payer %s (balance=%d) cannot afford fee of %d".formatted(payerAccount, payerAccount.tinybarBalance(), amount));
        }
        final long currentBalance = payerAccount.tinybarBalance();
        accountStore.put(payerAccount.copyBuilder().tinybarBalance(currentBalance - amount).build());
        if (cb != null) {
            cb.accept(payerAccount.accountId(), -amount);
        }
    }

    /**
     * A utility method that refunds (credits) the payer the given amount. If the payer account doesn't exist,
     * then an exception is thrown.
     *
     * @param payerAccount the account to refund
     * @param amount the amount to refund
     */
    private void refundPayer(@NonNull final Account payerAccount, final long amount) {
        final long currentBalance = payerAccount.tinybarBalance();
        accountStore.put(payerAccount.copyBuilder().tinybarBalance(currentBalance + amount).build());
    }

    /**
     * Pays the node reward account the given amount. If the node reward account doesn't exist, an exception is thrown.
     * This account *should* have been created at genesis, so it should always exist, even if staking rewards are
     * disabled.
     *
     * @param amount The amount to credit the node reward account.
     * @throws IllegalStateException if the node rewards account doesn't exist
     */
    private void payNodeRewardAccount(final long amount) {
        if (amount == 0)
            return;
        final var nodeAccount = lookupAccount("Node reward", nodeRewardAccountID);
        accountStore.put(nodeAccount.copyBuilder().tinybarBalance(nodeAccount.tinybarBalance() + amount).build());
    }

    /**
     * Retracts the given amount from the node reward account the given amount. If the node reward account doesn't
     * exist, an exception is thrown.
     * @param amount The amount to debit the node reward account.
     * @throws IllegalStateException if the node rewards account doesn't exist
     */
    private long retractNodeRewardAccount(final long amount) {
        if (amount == 0)
            return 0L;
        final var nodeAccount = lookupAccount("Node reward", nodeRewardAccountID);
        final long balance = nodeAccount.tinybarBalance();
        final long amountToRetract = Math.min(amount, balance);
        accountStore.put(nodeAccount.copyBuilder().tinybarBalance(balance - amountToRetract).build());
        return amountToRetract;
    }

    /**
     * Pays the staking reward account the given amount. If the staking reward account doesn't exist, an exception is
     * thrown. This account *should* have been created at genesis, so it should always exist, even if staking rewards
     * are disabled.
     *
     * @param amount The amount to credit the staking reward account.
     * @throws IllegalStateException if the staking rewards account doesn't exist
     */
    private void payStakingRewardAccount(final long amount) {
        if (amount == 0)
            return;
        final var stakingAccount = lookupAccount("Staking reward", stakingRewardAccountID);
        accountStore.put(stakingAccount.copyBuilder().tinybarBalance(stakingAccount.tinybarBalance() + amount).build());
    }

    /**
     * Retracts the given amount from the node staking account the given amount. If the node reward account doesn't
     * exist, an exception is thrown.
     * @param amount The amount to debit the node staking account.
     * @throws IllegalStateException if the node staking account doesn't exist
     */
    private long retractStakingRewardAccount(final long amount) {
        if (amount == 0)
            return 0L;
        final var stakingAccount = lookupAccount("Staking reward", stakingRewardAccountID);
        final long balance = stakingAccount.tinybarBalance();
        final long amountToRetract = Math.min(amount, balance);
        accountStore.put(stakingAccount.copyBuilder().tinybarBalance(balance - amountToRetract).build());
        return amountToRetract;
    }

    /**
     * Looks up and returns the {@link Account} with the given ID. If the account doesn't exist, an exception is thrown.
     *
     * @param logName The name of this account to use in log statements.
     * @param id The account ID to lookup
     * @return The looked up account
     * @throws IllegalStateException if the given account doesn't exist
     */
    @NonNull
    private Account lookupAccount(String logName, AccountID id) {
        var account = accountStore.get(id);
        if (account == null) {
            throw new IllegalStateException(logName + " account " + id + " does not exist");
        }
        return account;
    }

    private record InvolvedAccounts(@NonNull Account deletedAccount, @NonNull Account obtainerAccount) {

        private InvolvedAccounts {
            requireNonNull(deletedAccount);
            requireNonNull(obtainerAccount);
        }
    }

    @Override
    public boolean checkForCustomFees(@NonNull final CryptoTransferTransactionBody op) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void deleteAndTransfer(@NonNull final AccountID deletedId, @NonNull final AccountID obtainerId, @NonNull final ExpiryValidator expiryValidator, @NonNull final DeleteCapableTransactionStreamBuilder recordBuilder, @NonNull final ReadableAccountNodeRelStore accountNodeRelStore) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private InvolvedAccounts validateSemantics(@NonNull final AccountID deletedId, @NonNull final AccountID obtainerId, @NonNull final ExpiryValidator expiryValidator, @NonNull final ReadableAccountNodeRelStore accountNodeRelStore) {
        // validate if accounts exist
        final var deletedAccount = accountStore.get(deletedId);
        validateTrue(deletedAccount != null, INVALID_ACCOUNT_ID);
        validateFalse(deletedAccount.hasHeadPendingAirdropId(), ACCOUNT_HAS_PENDING_AIRDROPS);
        final var transferAccount = accountStore.get(obtainerId);
        validateTrue(transferAccount != null, INVALID_TRANSFER_ACCOUNT_ID);
        // if the account is treasury for any other token, it can't be deleted
        validateFalse(deletedAccount.numberTreasuryTitles() > 0, ACCOUNT_IS_TREASURY);
        // checks if accounts are detached
        final var isExpired = areAccountsDetached(deletedAccount, transferAccount, expiryValidator);
        validateFalse(isExpired, ACCOUNT_EXPIRED_AND_PENDING_REMOVAL);
        // An account can't be deleted if there are any tokens associated with this account
        validateTrue(deletedAccount.numberPositiveBalances() == 0, TRANSACTION_REQUIRES_ZERO_TOKEN_BALANCES);
        // Can't delete account with non-zero hooks
        validateTrue(deletedAccount.numberHooksInUse() == 0, TRANSACTION_REQUIRES_ZERO_HOOKS);
        validateTrue(accountNodeRelStore.get(deletedAccount.accountId()) == null, ACCOUNT_IS_LINKED_TO_A_NODE);
        validateFalse(transferAccount.accountIdOrThrow().equals(feeCollectionAccountID), TRANSFER_TO_FEE_COLLECTION_ACCOUNT_NOT_ALLOWED);
        return new InvolvedAccounts(deletedAccount, transferAccount);
    }

    private void transferRemainingBalance(@NonNull final ExpiryValidator expiryValidator, @NonNull final InvolvedAccounts involvedAccounts) {
        final var fromAccount = involvedAccounts.deletedAccount();
        final var toAccount = involvedAccounts.obtainerAccount();
        final long newFromBalance = computeNewBalance(expiryValidator, fromAccount, -1 * fromAccount.tinybarBalance());
        final long newToBalance = computeNewBalance(expiryValidator, toAccount, fromAccount.tinybarBalance());
        accountStore.put(fromAccount.copyBuilder().tinybarBalance(newFromBalance).build());
        accountStore.put(toAccount.copyBuilder().tinybarBalance(newToBalance).build());
    }

    private long computeNewBalance(final ExpiryValidator expiryValidator, final Account account, final long adjustment) {
        validateTrue(!account.deleted(), ACCOUNT_DELETED);
        validateTrue(!expiryValidator.isDetached(EntityType.ACCOUNT, account.expiredAndPendingRemoval(), account.tinybarBalance()), ACCOUNT_EXPIRED_AND_PENDING_REMOVAL);
        final long balance = account.tinybarBalance();
        validateTrue(balance + adjustment >= 0, INSUFFICIENT_ACCOUNT_BALANCE);
        return balance + adjustment;
    }

    private boolean areAccountsDetached(@NonNull Account deleteAccount, @NonNull Account transferAccount, @NonNull final ExpiryValidator expiryValidator) {
        return expiryValidator.isDetached(getEntityType(deleteAccount), deleteAccount.expiredAndPendingRemoval(), deleteAccount.tinybarBalance()) || expiryValidator.isDetached(getEntityType(transferAccount), transferAccount.expiredAndPendingRemoval(), transferAccount.tinybarBalance());
    }

    private EntityType getEntityType(@NonNull final Account account) {
        return account.smartContract() ? EntityType.CONTRACT_BYTECODE : EntityType.ACCOUNT;
    }

    /**
     * Pay the fee collection account for the given amount.
     * @param amount The amount to pay the fee collection account.
     */
    private void payFeeCollectionAccount(final long amount) {
        if (amount == 0)
            return;
        final var feeCollection = lookupAccount("Fee collection", feeCollectionAccountID);
        accountStore.put(feeCollection.copyBuilder().tinybarBalance(feeCollection.tinybarBalance() + amount).build());
    }

    /**
     * Retracts the given amount from the fee collection account's balance.
     *
     * @param amount The amount to retract from the fee collection account.
     * @return The amount that was actually retracted from the fee collection account.
     */
    private long retractFeeCollectionAccount(final long amount) {
        if (amount == 0)
            return 0L;
        final var feeCollectionAccount = lookupAccount("Fee collection", feeCollectionAccountID);
        final long balance = feeCollectionAccount.tinybarBalance();
        final long amountToRetract = Math.min(amount, balance);
        accountStore.put(feeCollectionAccount.copyBuilder().tinybarBalance(balance - amountToRetract).build());
        return amountToRetract;
    }

    /**
     * Pays the fee collection account for the given amount, and calls the given callback with the amount paid.
     *
     * @param amount The amount to pay the fee collection account.
     * @param cb The callback to call with the amount paid.
     */
    private void payFeeCollectionAccount(final long amount, @Nullable final ObjLongConsumer<AccountID> cb) {
        payFeeCollectionAccount(amount);
        if (cb != null) {
            cb.accept(feeCollectionAccountID, amount);
        }
    }

    /**
     * Distributes the given amount to the network funding accounts.
     *
     * @param amount The amount to distribute to the network funding accounts.
     * @param cb The callback to call with the amount paid.
     */
    private void distributeToNetworkFundingAccounts(final long amount, @Nullable final ObjLongConsumer<AccountID> cb) {
        // We may have a rounding error, so we will first remove the node and staking rewards from the total, and then
        // whatever is left over goes to the funding account.
        long balance = amount;
        final var nodeRewardAccount = lookupAccount("Node rewards", nodeRewardAccountID);
        final boolean preservingRewardBalance = nodesConfig.nodeRewardsEnabled() && nodesConfig.preserveMinNodeRewardBalance();
        if (!preservingRewardBalance || nodeRewardAccount.tinybarBalance() > nodesConfig.minNodeRewardBalance()) {
            final long nodeReward = (stakingConfig.feesNodeRewardPercentage() * amount) / 100;
            balance -= nodeReward;
            payNodeRewardAccount(nodeReward);
            if (cb != null) {
                cb.accept(nodeRewardAccountID, nodeReward);
            }
            final long stakingReward = (stakingConfig.feesStakingRewardPercentage() * amount) / 100;
            balance -= stakingReward;
            payStakingRewardAccount(stakingReward);
            if (cb != null) {
                cb.accept(stakingRewardAccountID, stakingReward);
            }
            // Whatever is left over goes to the funding account
            final var fundingAccount = lookupAccount("Funding", fundingAccountID);
            accountStore.put(fundingAccount.copyBuilder().tinybarBalance(fundingAccount.tinybarBalance() + balance).build());
            if (cb != null) {
                cb.accept(fundingAccountID, balance);
            }
        } else {
            payNodeRewardAccount(balance);
            if (cb != null) {
                cb.accept(nodeRewardAccountID, balance);
            }
        }
    }

    /**
     * Retracts up to the given amount from the network funding accounts.
     * @param amount The amount to retract from the network funding accounts.
     * @return The amount that was actually retracted from the funding account.
     */
    private long retractFromNetworkFundingAccounts(final long amount) {
        // We may have a rounding error, so we will first remove the node and staking rewards from the total, and then
        // whatever is left over goes to the funding account.
        long balance = amount;
        final var nodeRewardAccount = lookupAccount("Node rewards", nodeRewardAccountID);
        final boolean preservingRewardBalance = nodesConfig.nodeRewardsEnabled() && nodesConfig.preserveMinNodeRewardBalance();
        if (!preservingRewardBalance || nodeRewardAccount.tinybarBalance() > nodesConfig.minNodeRewardBalance()) {
            long amountRetracted = 0;
            final long nodeReward = (stakingConfig.feesNodeRewardPercentage() * amount) / 100;
            balance -= nodeReward;
            amountRetracted += retractNodeRewardAccount(nodeReward);
            final long stakingReward = (stakingConfig.feesStakingRewardPercentage() * amount) / 100;
            balance -= stakingReward;
            amountRetracted += retractStakingRewardAccount(stakingReward);
            // Whatever is left over goes to the funding account
            final var fundingAccount = lookupAccount("Funding", fundingAccountID);
            final long fundingBalance = fundingAccount.tinybarBalance();
            final long amountToRetract = Math.min(balance, fundingBalance);
            accountStore.put(fundingAccount.copyBuilder().tinybarBalance(fundingBalance - amountToRetract).build());
            return (amountRetracted + amountToRetract);
        } else {
            return retractNodeRewardAccount(balance);
        }
    }
}
