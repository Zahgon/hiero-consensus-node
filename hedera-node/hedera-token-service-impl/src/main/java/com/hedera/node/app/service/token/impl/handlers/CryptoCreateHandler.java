// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.token.impl.handlers;

import static com.hedera.hapi.node.base.ResponseCodeEnum.ACCOUNT_DELETED;
import static com.hedera.hapi.node.base.ResponseCodeEnum.ALIAS_ALREADY_ASSIGNED;
import static com.hedera.hapi.node.base.ResponseCodeEnum.BAD_ENCODING;
import static com.hedera.hapi.node.base.ResponseCodeEnum.FAIL_INVALID;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INSUFFICIENT_PAYER_BALANCE;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_ACCOUNT_ID;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_ALIAS_KEY;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_INITIAL_BALANCE;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_MAX_AUTO_ASSOCIATIONS;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_PAYER_ACCOUNT_ID;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_RECEIVE_RECORD_THRESHOLD;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_RENEWAL_PERIOD;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_SEND_RECORD_THRESHOLD;
import static com.hedera.hapi.node.base.ResponseCodeEnum.KEY_NOT_PROVIDED;
import static com.hedera.hapi.node.base.ResponseCodeEnum.KEY_REQUIRED;
import static com.hedera.hapi.node.base.ResponseCodeEnum.MAX_ENTITIES_IN_PRICE_REGIME_HAVE_BEEN_CREATED;
import static com.hedera.hapi.node.base.ResponseCodeEnum.NOT_SUPPORTED;
import static com.hedera.hapi.node.base.ResponseCodeEnum.PROXY_ACCOUNT_ID_FIELD_IS_DEPRECATED;
import static com.hedera.node.app.hapi.fees.usage.SingletonUsageProperties.USAGE_PROPERTIES;
import static com.hedera.node.app.hapi.fees.usage.crypto.CryptoOpsUsage.CREATE_SLOT_MULTIPLIER;
import static com.hedera.node.app.hapi.fees.usage.crypto.CryptoOpsUsage.HOUR_TO_SECOND_MULTIPLIER;
import static com.hedera.node.app.hapi.fees.usage.crypto.entities.CryptoEntitySizes.CRYPTO_ENTITY_SIZES;
import static com.hedera.node.app.hapi.utils.fee.FeeBuilder.BASIC_ENTITY_ID_SIZE;
import static com.hedera.node.app.hapi.utils.fee.FeeBuilder.BOOL_SIZE;
import static com.hedera.node.app.hapi.utils.fee.FeeBuilder.INT_SIZE;
import static com.hedera.node.app.hapi.utils.fee.FeeBuilder.LONG_SIZE;
import static com.hedera.node.app.hapi.utils.fee.FeeBuilder.getAccountKeyStorageSize;
import static com.hedera.node.app.hapi.utils.keys.KeyUtils.IMMUTABILITY_SENTINEL_KEY;
import static com.hedera.node.app.hapi.utils.keys.KeyUtils.isEmpty;
import static com.hedera.node.app.hapi.utils.keys.KeyUtils.isValid;
import static com.hedera.node.app.service.token.AliasUtils.asKeyFromAlias;
import static com.hedera.node.app.service.token.AliasUtils.asKeyFromAliasPreCheck;
import static com.hedera.node.app.service.token.AliasUtils.extractEvmAddress;
import static com.hedera.node.app.service.token.AliasUtils.isEntityNumAlias;
import static com.hedera.node.app.service.token.AliasUtils.isKeyAlias;
import static com.hedera.node.app.service.token.AliasUtils.isOfEvmAddressSize;
import static com.hedera.node.app.service.token.HookDispatchUtils.dispatchHookCreations;
import static com.hedera.node.app.service.token.HookDispatchUtils.validateHookDuplicates;
import static com.hedera.node.app.service.token.impl.handlers.BaseTokenHandler.UNLIMITED_AUTOMATIC_ASSOCIATIONS;
import static com.hedera.node.app.service.token.impl.handlers.staking.StakingUtilities.NOT_REWARDED_SINCE_LAST_STAKING_META_CHANGE;
import static com.hedera.node.app.service.token.impl.handlers.staking.StakingUtilities.NO_STAKE_PERIOD_START;
import static com.hedera.node.app.service.token.impl.util.TokenHandlerHelper.getIfUsable;
import static com.hedera.node.app.spi.workflows.HandleException.validateFalse;
import static com.hedera.node.app.spi.workflows.HandleException.validateTrue;
import static com.hedera.node.app.spi.workflows.PreCheckException.validateFalsePreCheck;
import static com.hedera.node.app.spi.workflows.PreCheckException.validateTruePreCheck;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.Duration;
import com.hedera.hapi.node.base.HederaFunctionality;
import com.hedera.hapi.node.base.HookEntityId;
import com.hedera.hapi.node.base.Key;
import com.hedera.hapi.node.base.SubType;
import com.hedera.hapi.node.base.TransactionID;
import com.hedera.hapi.node.state.token.Account;
import com.hedera.hapi.node.token.CryptoCreateTransactionBody;
import com.hedera.hapi.node.token.CryptoUpdateTransactionBody;
import com.hedera.hapi.node.transaction.TransactionBody;
import com.hedera.node.app.hapi.utils.CommonPbjConverters;
import com.hedera.node.app.service.entityid.EntityIdFactory;
import com.hedera.node.app.service.token.ReadableAccountStore;
import com.hedera.node.app.service.token.impl.WritableAccountStore;
import com.hedera.node.app.service.token.impl.validators.CryptoCreateValidator;
import com.hedera.node.app.service.token.impl.validators.StakingValidator;
import com.hedera.node.app.service.token.records.CryptoCreateStreamBuilder;
import com.hedera.node.app.spi.fees.FeeContext;
import com.hedera.node.app.spi.fees.Fees;
import com.hedera.node.app.spi.workflows.HandleContext;
import com.hedera.node.app.spi.workflows.HandleException;
import com.hedera.node.app.spi.workflows.PreCheckException;
import com.hedera.node.app.spi.workflows.PreHandleContext;
import com.hedera.node.app.spi.workflows.PureChecksContext;
import com.hedera.node.app.spi.workflows.TransactionHandler;
import com.hedera.node.app.spi.workflows.record.StreamBuilder;
import com.hedera.node.config.data.AccountsConfig;
import com.hedera.node.config.data.EntitiesConfig;
import com.hedera.node.config.data.HederaConfig;
import com.hedera.node.config.data.LedgerConfig;
import com.hedera.node.config.data.TokensConfig;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * This class contains all workflow-related functionality regarding {@link HederaFunctionality#CRYPTO_CREATE}. A
 * "crypto create" is the creation of a new account on the Hedera network.
 */
@Singleton
public class CryptoCreateHandler extends BaseCryptoHandler implements TransactionHandler {

    private static final long FIRST_SYSTEM_FILE_ENTITY = 101L;

    private static final long FIRST_POST_SYSTEM_FILE_ENTITY = 200L;

    private static final TransactionBody UPDATE_TXN_BODY_BUILDER = TransactionBody.newBuilder().cryptoUpdateAccount(CryptoUpdateTransactionBody.newBuilder().key(Key.newBuilder().ecdsaSecp256k1(Bytes.EMPTY).build())).build();

    private final CryptoCreateValidator cryptoCreateValidator;

    @Nullable
    private final AtomicBoolean systemEntitiesCreatedFlag;

    private final EntityIdFactory entityIdFactory;

    /**
     * Constructs a {@link CryptoCreateHandler} with the given {@link CryptoCreateValidator} and {@link StakingValidator}.
     *
     * @param cryptoCreateValidator the validator for the crypto create transaction
     */
    @Inject
    public CryptoCreateHandler(@NonNull final CryptoCreateValidator cryptoCreateValidator, @Nullable final AtomicBoolean systemEntitiesCreatedFlag, @NonNull final EntityIdFactory entityIdFactory) {
        this.cryptoCreateValidator = requireNonNull(cryptoCreateValidator, "The supplied argument 'cryptoCreateValidator' must not be null");
        this.systemEntitiesCreatedFlag = systemEntitiesCreatedFlag;
        this.entityIdFactory = requireNonNull(entityIdFactory);
    }

    @Override
    public void pureChecks(@NonNull final PureChecksContext context) throws PreCheckException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void preHandle(@NonNull final PreHandleContext context) throws PreCheckException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void handle(@NonNull final HandleContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /* ----------- Helper Methods ----------- */
    /**
     * Validate the fields in the transaction body that involves checking with dynamic
     * properties or state. This check is done as part of the handle workflow.
     *
     * @param context handle context
     * @param accountStore account store
     * @param op crypto create transaction body
     * @param stillCreatingSystemEntities whether system entities are still being created
     */
    private void validateSemantics(@NonNull final HandleContext context, @NonNull final ReadableAccountStore accountStore, @NonNull final CryptoCreateTransactionBody op, final boolean stillCreatingSystemEntities) {
        final var ledgerConfig = context.configuration().getConfigData(LedgerConfig.class);
        final var entitiesConfig = context.configuration().getConfigData(EntitiesConfig.class);
        final var tokensConfig = context.configuration().getConfigData(TokensConfig.class);
        final var accountsConfig = context.configuration().getConfigData(AccountsConfig.class);
        final var hederaConfig = context.configuration().getConfigData(HederaConfig.class);
        final var alias = op.alias();
        final var txn = context.body();
        final var isAdminPayer = entityIdFactory.newAccountId(accountsConfig.systemAdmin()).equals(txn.transactionIDOrElse(TransactionID.DEFAULT).accountIDOrElse(AccountID.DEFAULT));
        final var isPostUpgradeSyntheticCreation = txn.hasTransactionID() && txn.transactionIDOrThrow().nonce() != 0 && isAdminPayer;
        // Don't allow creation of accounts that don't match the configured shard and realm
        if (op.hasShardID()) {
            validateTrue(op.shardIDOrThrow().shardNum() == hederaConfig.shard(), INVALID_ACCOUNT_ID);
        }
        if (op.hasRealmID()) {
            validateTrue(op.realmIDOrThrow().realmNum() == hederaConfig.realm(), INVALID_ACCOUNT_ID);
        }
        // You can never set the alias to be an "entity num alias" (sometimes called "long-zero").
        validateFalse(isEntityNumAlias(alias), INVALID_ALIAS_KEY);
        // We have a limit on the total maximum number of entities that can be created on the network, for different
        // types of entities. We need to verify that creating a new account won't exceed that number.
        if (accountStore.getNumberOfAccounts() + 1 > accountsConfig.maxNumber()) {
            throw new HandleException(MAX_ENTITIES_IN_PRICE_REGIME_HAVE_BEEN_CREATED);
        }
        // We have to check the memo, which may be too long or in some other way be invalid.
        context.attributeValidator().validateMemo(op.memo());
        // Aliases are fully supported in mainnet.
        final var hasAlias = alias.length() > 0;
        // If there is an alias, then we need to make sure no other account or contract account is using that alias.
        if (hasAlias) {
            final var config = context.configuration().getConfigData(HederaConfig.class);
            // find account by alias and check if it was deleted
            var accountId = accountStore.getAccountIDByAlias(config.shard(), config.realm(), alias);
            var account = accountId != null ? accountStore.getAccountById(accountId) : null;
            var isDeleted = account == null || account.deleted();
            validateTrue(accountId == null || isDeleted, ALIAS_ALREADY_ASSIGNED);
        }
        // We've already validated in pureChecks that there is a renewal period. Deeper validation.
        context.attributeValidator().validateAutoRenewPeriod(op.autoRenewPeriodOrThrow().seconds());
        // When the account is created, it can be created with some auto-association slots. But we have some
        // additional ledger-wide limits we need to check as well.
        validateFalse(cryptoCreateValidator.tooManyAutoAssociations(op.maxAutomaticTokenAssociations(), ledgerConfig, entitiesConfig, tokensConfig), INVALID_MAX_AUTO_ASSOCIATIONS);
        // This proxy field has been deprecated. We do not allow people to use it.
        validateFalse(op.hasProxyAccountID() && !op.proxyAccountIDOrThrow().equals(AccountID.DEFAULT), PROXY_ACCOUNT_ID_FIELD_IS_DEPRECATED);
        // Validates the key. One special twist is that if there is no transaction ID, then the creation call came from
        // another internal service, and not through the HAPI. In that case, we have some special validation. See the
        // method for details.
        cryptoCreateValidator.validateKey(// cannot be null by this point
        op.keyOrThrow(), context.attributeValidator(), context.savepointStack().getBaseBuilder(StreamBuilder.class).isInternalDispatch() || stillCreatingSystemEntities || isPostUpgradeSyntheticCreation);
        // Validate the staking information included in this account creation.
        if (op.hasStakedAccountId() || op.hasStakedNodeId()) {
            StakingValidator.validateStakedIdForCreation(op.declineReward(), op.stakedId().kind().name(), op.stakedAccountId(), op.stakedNodeId(), accountStore, context.networkInfo());
        }
    }

    /**
     * Validates the payer account exists and has enough balance to cover the initial balance of the
     * account to be created.
     *
     * @param payer the payer account
     * @param newPayerBalance the initial balance of the account to be created
     */
    private void validatePayer(@NonNull final Account payer, final long newPayerBalance) {
        // If the payer account is deleted, throw an exception
        if (payer.deleted()) {
            throw new HandleException(ACCOUNT_DELETED);
        }
        if (newPayerBalance < 0) {
            throw new HandleException(INSUFFICIENT_PAYER_BALANCE);
        }
        // FUTURE: check if payer account is detached when we have started expiring accounts ?
    }

    /**
     * Builds an account based on the transaction body and the consensus time.
     *
     * @param op the transaction body
     * @param handleContext the handle context
     * @param updatedSlots
     * @return the account created
     */
    @NonNull
    private Account buildAccount(CryptoCreateTransactionBody op, HandleContext handleContext, final int updatedSlots) {
        requireNonNull(op);
        requireNonNull(handleContext);
        final var autoRenewPeriod = op.autoRenewPeriodOrThrow().seconds();
        final var consensusTime = handleContext.consensusNow().getEpochSecond();
        final var expiry = consensusTime + autoRenewPeriod;
        var builder = Account.newBuilder().memo(op.memo()).expirationSecond(expiry).autoRenewSeconds(autoRenewPeriod).receiverSigRequired(op.receiverSigRequired()).maxAutoAssociations(op.maxAutomaticTokenAssociations()).tinybarBalance(op.initialBalance()).declineReward(op.declineReward()).key(op.keyOrThrow()).stakeAtStartOfLastRewardedPeriod(NOT_REWARDED_SINCE_LAST_STAKING_META_CHANGE).stakePeriodStart(NO_STAKE_PERIOD_START).alias(op.alias());
        if (!op.hookCreationDetails().isEmpty()) {
            builder.firstHookId(op.hookCreationDetails().getFirst().hookId());
            builder.numberHooksInUse(op.hookCreationDetails().size());
            builder.numberEvmHookStorageSlots(updatedSlots);
        }
        // We do this separately because we want to let the protobuf object remain UNSET for the staked ID if neither
        // of the staking information was set in the transaction body.
        if (op.hasStakedAccountId()) {
            builder.stakedAccountId(op.stakedAccountId());
        } else if (op.hasStakedNodeId()) {
            builder.stakedNodeId(op.stakedNodeIdOrThrow());
        }
        // Set the new account number
        final var hederaConfig = handleContext.configuration().getConfigData(HederaConfig.class);
        builder.accountId(AccountID.newBuilder().shardNum(hederaConfig.shard()).realmNum(hederaConfig.realm()).accountNum(handleContext.entityNumGenerator().newEntityNum()).build());
        return builder.build();
    }

    @Override
    @NonNull
    public Fees calculateFees(@NonNull final FeeContext feeContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isSystemFile(final long entityNum) {
        return FIRST_SYSTEM_FILE_ENTITY <= entityNum && entityNum < FIRST_POST_SYSTEM_FILE_ENTITY;
    }
}
