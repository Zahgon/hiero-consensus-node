// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.token.impl.handlers.transfer;

import static com.hedera.hapi.node.base.ResponseCodeEnum.AMOUNT_EXCEEDS_ALLOWANCE;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_ALIAS_KEY;
import static com.hedera.hapi.node.base.ResponseCodeEnum.SPENDER_DOES_NOT_HAVE_ALLOWANCE;
import static com.hedera.node.app.service.token.AliasUtils.isSerializedProtoKey;
import static com.hedera.node.app.spi.workflows.HandleException.validateTrue;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.TokenAssociation;
import com.hedera.hapi.node.base.TransferList;
import com.hedera.hapi.node.state.token.Account;
import com.hedera.hapi.node.token.CryptoTransferTransactionBody;
import com.hedera.hapi.node.transaction.AssessedCustomFee;
import com.hedera.node.app.service.token.AliasUtils;
import com.hedera.node.app.service.token.impl.WritableAccountStore;
import com.hedera.node.app.service.token.impl.handlers.transfer.customfees.ItemizedAssessedFee;
import com.hedera.node.app.spi.workflows.HandleContext;
import com.hedera.node.app.spi.workflows.HandleException;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * The context of a token transfer. This is used to pass information between the steps of the transfer.
 */
public class TransferContextImpl implements TransferContext {

    private final WritableAccountStore accountStore;

    private final AutoAccountCreator autoAccountCreator;

    private final HandleContext context;

    private int numAutoCreations;

    private int numLazyCreations;

    private final Map<Bytes, AccountID> resolutions = new LinkedHashMap<>();

    private final List<TokenAssociation> automaticAssociations = new ArrayList<>();

    private final List<ItemizedAssessedFee> itemizedAssessedFees = new ArrayList<>();

    private CryptoTransferTransactionBody syntheticBody = null;

    private final boolean enforceMonoServiceRestrictionsOnAutoCreationCustomFeePayments;

    private final boolean highVolume;

    /**
     * Create a new {@link TransferContextImpl} instance.
     * @param context The context to use.
     */
    public TransferContextImpl(final HandleContext context) {
        this(context, true, false);
    }

    /**
     * Create a new {@link TransferContextImpl} instance.
     * @param context The context to use.
     * @param enforceMonoServiceRestrictionsOnAutoCreationCustomFeePayments Whether to enforce mono service restrictions
     *                                                                      on auto creation custom fee payments.
     * @param highVolume Whether the transaction is high volume.
     */
    public TransferContextImpl(final HandleContext context, final boolean enforceMonoServiceRestrictionsOnAutoCreationCustomFeePayments, final boolean highVolume) {
        this.context = context;
        this.accountStore = context.storeFactory().writableStore(WritableAccountStore.class);
        this.autoAccountCreator = new AutoAccountCreator(context);
        this.enforceMonoServiceRestrictionsOnAutoCreationCustomFeePayments = enforceMonoServiceRestrictionsOnAutoCreationCustomFeePayments;
        this.highVolume = highVolume;
    }

    /**
     * Create a new {@link TransferContextImpl} instance.
     * Allow initializing transfer context from another handler, by providing synthetic tnx body.
     *
     * @param context The context to use.
     * @param syntheticBody The body of a crypto transfer transaction
     * @param enforceMonoServiceRestrictionsOnAutoCreationCustomFeePayments Whether to enforce mono service restrictions
     *                                                                      on auto creation custom fee payments.
     * @param highVolume Whether the transaction is high volume.
     */
    public TransferContextImpl(final HandleContext context, final CryptoTransferTransactionBody syntheticBody, final boolean enforceMonoServiceRestrictionsOnAutoCreationCustomFeePayments, final boolean highVolume) {
        this.context = context;
        this.syntheticBody = syntheticBody;
        this.accountStore = context.storeFactory().writableStore(WritableAccountStore.class);
        this.autoAccountCreator = new AutoAccountCreator(context);
        this.enforceMonoServiceRestrictionsOnAutoCreationCustomFeePayments = enforceMonoServiceRestrictionsOnAutoCreationCustomFeePayments;
        this.highVolume = highVolume;
    }

    @Override
    public AccountID getFromAlias(final AccountID aliasedId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void createFromAlias(final Bytes alias, final int reqMaxAutoAssociations) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HandleContext getHandleContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int numOfAutoCreations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void chargeExtraFeeToHapiPayer(final long amount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<Bytes, AccountID> resolutions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int numOfLazyCreations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /* ------------------- Needed for building records ------------------- */
    public void addToAutomaticAssociations(TokenAssociation newAssociation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<TokenAssociation> getAutomaticAssociations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addToAssessedCustomFee(ItemizedAssessedFee assessedCustomFee) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<AssessedCustomFee> getAssessedCustomFees() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<ItemizedAssessedFee> getItemizedAssessedFees() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEnforceMonoServiceRestrictionsOnAutoCreationCustomFeePayments() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void validateHbarAllowances() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void maybeValidateHbarAllowance(@Nullable final Account account, @NonNull final AccountID topLevelPayer, final long amount) {
        if (account != null) {
            final var cryptoAllowances = account.cryptoAllowances();
            for (final var allowance : cryptoAllowances) {
                if (topLevelPayer.equals(allowance.spenderId())) {
                    final var newAllowanceAmount = allowance.amount() + amount;
                    validateTrue(newAllowanceAmount >= 0, AMOUNT_EXCEEDS_ALLOWANCE);
                    return;
                }
            }
            throw new HandleException(SPENDER_DOES_NOT_HAVE_ALLOWANCE);
        }
    }
}
