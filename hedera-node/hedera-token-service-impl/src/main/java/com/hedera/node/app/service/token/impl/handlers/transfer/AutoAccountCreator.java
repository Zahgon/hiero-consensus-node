// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.token.impl.handlers.transfer;

import static com.hedera.hapi.node.base.ResponseCodeEnum.FAIL_INVALID;
import static com.hedera.hapi.node.base.ResponseCodeEnum.SUCCESS;
import static com.hedera.node.app.hapi.utils.keys.KeyUtils.IMMUTABILITY_SENTINEL_KEY;
import static com.hedera.node.app.service.token.AliasUtils.asKeyFromAlias;
import static com.hedera.node.app.service.token.AliasUtils.isOfEvmAddressSize;
import static com.hedera.node.app.service.token.impl.TokenServiceImpl.THREE_MONTHS_IN_SECONDS;
import static com.hedera.node.app.service.token.impl.handlers.BaseTokenHandler.UNLIMITED_AUTOMATIC_ASSOCIATIONS;
import static com.hedera.node.app.spi.workflows.DispatchOptions.setupDispatch;
import static com.hedera.node.app.spi.workflows.HandleContext.DispatchMetadata.Type.CUSTOM_FEE_CHARGING;
import static com.hedera.node.app.spi.workflows.HandleException.validateTrue;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.Duration;
import com.hedera.hapi.node.base.Key;
import com.hedera.hapi.node.base.ResponseCodeEnum;
import com.hedera.hapi.node.token.CryptoCreateTransactionBody;
import com.hedera.hapi.node.transaction.TransactionBody;
import com.hedera.node.app.service.token.impl.WritableAccountStore;
import com.hedera.node.app.service.token.records.CryptoCreateStreamBuilder;
import com.hedera.node.app.spi.fees.FeeCharging;
import com.hedera.node.app.spi.workflows.HandleContext;
import com.hedera.node.config.data.AccountsConfig;
import com.hedera.node.config.data.EntitiesConfig;
import com.hedera.node.config.data.HederaConfig;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;

/**
 * Functionality needed for auto-creating accounts when a CryptoTransfer transaction sends hbar or tokens to an
 * alias that does not yet have an account.
 */
public class AutoAccountCreator {

    private WritableAccountStore accountStore;

    private HandleContext handleContext;

    /**
     * Constructs an {@link AutoAccountCreator} with the given {@link HandleContext}.
     *
     * @param handleContext the context to use for the creation
     */
    public AutoAccountCreator(@NonNull final HandleContext handleContext) {
        this.handleContext = requireNonNull(handleContext);
        this.accountStore = handleContext.storeFactory().writableStore(WritableAccountStore.class);
    }

    public AccountID create(@NonNull final Bytes alias, int requiredAutoAssociations, final boolean highVolume) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TransactionBody.Builder createHollowAccount(@NonNull final Bytes alias, final long balance, final int maxAutoAssociations) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create a transaction body for new account with the given balance and other common fields.
     *
     * @param balance initial balance of the account
     * @param maxAutoAssociations maxAutoAssociations of the account
     * @return transaction body for new account
     */
    private CryptoCreateTransactionBody.Builder createAccountBase(final long balance, final int maxAutoAssociations) {
        return CryptoCreateTransactionBody.newBuilder().initialBalance(balance).maxAutomaticTokenAssociations(maxAutoAssociations).autoRenewPeriod(Duration.newBuilder().seconds(THREE_MONTHS_IN_SECONDS));
    }

    /**
     * Create a transaction body for new account with the given alias, key, balance and maxAutoAssociations.
     *
     * @param alias alias of the account
     * @param key key of the account
     * @param maxAutoAssociations maxAutoAssociations of the account
     * @return transaction body for new account
     */
    private TransactionBody.Builder createZeroBalanceAccount(@NonNull final Bytes alias, @NonNull final Key key, final int maxAutoAssociations) {
        final var baseBuilder = createAccountBase(0L, maxAutoAssociations);
        baseBuilder.key(key).alias(alias).receiverSigRequired(false);
        return TransactionBody.newBuilder().cryptoCreateAccount(baseBuilder.build());
    }
}
