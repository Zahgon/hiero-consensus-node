// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.token.impl.util;

import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_ACCOUNT_ID;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_TRANSACTION;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_TRANSFER_ACCOUNT_ID;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_TREASURY_ACCOUNT_FOR_TOKEN;
import static com.hedera.hapi.util.HapiUtils.isHollow;
import static com.hedera.node.app.hapi.utils.keys.KeyUtils.isValid;
import static com.hedera.node.app.service.token.AliasUtils.isAlias;
import static com.hedera.node.app.service.token.impl.handlers.BaseCryptoHandler.isStakingAccount;
import static com.hedera.node.app.service.token.impl.handlers.transfer.TransferExecutor.OptionalKeyCheck.RECEIVER_KEY_IS_OPTIONAL;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.NftTransfer;
import com.hedera.hapi.node.base.TransferList;
import com.hedera.hapi.node.token.CryptoTransferTransactionBody;
import com.hedera.node.app.service.token.ReadableAccountStore;
import com.hedera.node.app.service.token.ReadableTokenStore;
import com.hedera.node.app.service.token.impl.handlers.transfer.TransferExecutor;
import com.hedera.node.app.spi.workflows.PreCheckException;
import com.hedera.node.app.spi.workflows.PreHandleContext;
import edu.umd.cs.findbugs.annotations.Nullable;

public class CryptoTransferValidationHelper {

    private CryptoTransferValidationHelper() {
        throw new IllegalStateException("Utility class");
    }

    public static void checkSender(final AccountID senderId, final NftTransfer nftTransfer, final PreHandleContext meta, final ReadableAccountStore accountStore) throws PreCheckException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void checkReceiver(final AccountID receiverId, final AccountID senderId, final NftTransfer nftTransfer, final PreHandleContext meta, final ReadableTokenStore.TokenMetadata tokenMeta, @Nullable final CryptoTransferTransactionBody op, final ReadableAccountStore accountStore, final TransferExecutor.OptionalKeyCheck receiverKeyCheck) throws PreCheckException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean receivesFungibleValue(final AccountID target, final CryptoTransferTransactionBody op, final ReadableAccountStore accountStore) {
        for (final var adjust : op.transfersOrElse(TransferList.DEFAULT).accountAmounts()) {
            final var unaliasedAccount = accountStore.getAliasedAccountById(adjust.accountIDOrElse(AccountID.DEFAULT));
            final var unaliasedTarget = accountStore.getAliasedAccountById(target);
            if (unaliasedAccount != null && adjust.amount() > 0 && unaliasedAccount.equals(unaliasedTarget)) {
                return true;
            }
        }
        for (final var transfers : op.tokenTransfers()) {
            for (final var adjust : transfers.transfers()) {
                final var unaliasedAccount = accountStore.getAliasedAccountById(adjust.accountIDOrElse(AccountID.DEFAULT));
                final var unaliasedTarget = accountStore.getAliasedAccountById(target);
                if (unaliasedAccount != null && adjust.amount() > 0 && unaliasedAccount.equals(unaliasedTarget)) {
                    return true;
                }
            }
        }
        return false;
    }
}
