// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.token.impl.validators;

import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_ALLOWANCE_OWNER_ID;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_TOKEN_NFT_SERIAL_NUMBER;
import static com.hedera.hapi.node.base.ResponseCodeEnum.MAX_ALLOWANCES_EXCEEDED;
import static com.hedera.node.app.service.token.impl.util.TokenHandlerHelper.AccountIDType.NOT_ALIASED_ID;
import static com.hedera.node.app.spi.workflows.HandleException.validateFalse;
import static com.hedera.node.app.spi.workflows.HandleException.validateTrue;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.TokenID;
import com.hedera.hapi.node.state.token.Account;
import com.hedera.hapi.node.state.token.Nft;
import com.hedera.hapi.node.state.token.Token;
import com.hedera.hapi.node.token.NftAllowance;
import com.hedera.node.app.service.token.ReadableAccountStore;
import com.hedera.node.app.service.token.ReadableNftStore;
import com.hedera.node.app.service.token.impl.util.TokenHandlerHelper;
import com.hedera.node.app.spi.validation.ExpiryValidator;
import com.hedera.node.config.data.HederaConfig;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.HashSet;
import java.util.List;
import javax.inject.Inject;

/**
 * Provides validation for allowances.
 */
public class AllowanceValidator {

    /**
     * Default constructor for Dagger injection.
     */
    @Inject
    public AllowanceValidator() {
        // Dagger
    }

    protected void validateTotalAllowancesPerTxn(final int totalAllowances, @NonNull final HederaConfig hederaConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void validateSerialNums(final List<Long> serialNums, final TokenID tokenId, final ReadableNftStore nftStore) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /* ------------------------ Helper methods needed for allowances validation ------------------------ */
    public static int aggregateApproveNftAllowances(final List<NftAllowance> nftAllowances) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void validateAllowanceLimit(final Account owner, final int allowanceMaxAccountLimit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isValidOwner(@NonNull final Nft nft, @NonNull final AccountID ownerID, @NonNull final Token token) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Account getEffectiveOwner(@Nullable final AccountID owner, @NonNull final Account payer, @NonNull final ReadableAccountStore accountStore, @NonNull final ExpiryValidator expiryValidator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
