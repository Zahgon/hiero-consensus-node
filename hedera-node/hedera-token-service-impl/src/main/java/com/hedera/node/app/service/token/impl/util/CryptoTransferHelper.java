// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.token.impl.util;

import com.hedera.hapi.node.base.AccountAmount;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.NftTransfer;
import com.hedera.hapi.node.base.TokenID;
import com.hedera.hapi.node.base.TokenTransferList;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.List;

/**
 * Utility class that provides static methods to facilitate the creation of token transfers for both fungible and
 * non-fungible tokens (NFTs).
 */
public class CryptoTransferHelper {

    private CryptoTransferHelper() {
        throw new UnsupportedOperationException("Utility class only");
    }

    public static TokenTransferList createFungibleTransfer(final TokenID tokenId, final AccountID fromAccount, final long amount, final AccountID toAccount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static AccountAmount createAccountAmount(final AccountID account, final long amount, boolean isApproval) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TokenTransferList createNftTransfer(final TokenID tokenId, final NftTransfer nftTransfer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TokenTransferList createNftTransfer(final TokenID tokenId, final List<NftTransfer> nftTransfers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NftTransfer nftTransfer(@NonNull final AccountID from, @NonNull final AccountID to, final long serialNo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
