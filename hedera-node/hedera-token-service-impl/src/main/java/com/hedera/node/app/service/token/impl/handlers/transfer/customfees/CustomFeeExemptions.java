// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.token.impl.handlers.transfer.customfees;

import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.state.token.Token;
import com.hedera.hapi.node.transaction.CustomFee;

/**
 * Our policy for payer exemptions is the following:
 *
 * <ul>
 *   <li>A token's treasury is exempt from all its custom fees.
 *   <li>A fee collection account is exempt from any fee for which it would be the collector.
 *   <li>A fee collection account is exempt from any of its token's fees with {@code
 *       all_collectors_are_exempt=true}.
 * </ul>.
 */
public final class CustomFeeExemptions {

    private CustomFeeExemptions() {
        throw new UnsupportedOperationException("Utility Class");
    }

    public static boolean isPayerExempt(final Token token, final CustomFee fee, final AccountID sender) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns whether the given payer is a collector for any of the fees on the given token.
     * @param token metadata for the token to check
     * @param sender the potential fee payer
     * @return whether the payer is a collector for any of the fees on the given token
     */
    private static boolean isPayerCollectorFor(final Token token, final AccountID sender) {
        for (final var fee : token.customFees()) {
            if (fee.feeCollectorAccountIdOrElse(AccountID.DEFAULT).equals(sender)) {
                return true;
            }
        }
        return false;
    }
}
