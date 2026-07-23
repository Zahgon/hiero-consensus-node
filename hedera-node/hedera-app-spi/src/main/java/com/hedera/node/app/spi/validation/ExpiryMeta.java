// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.spi.validation;

import com.hedera.hapi.node.base.AccountID;
import edu.umd.cs.findbugs.annotations.Nullable;

/**
 * Encapsulates expiry/auto-renewal metadata for an entity.
 *
 * <p>Is <b>not</b> required to be a valid combination of values; so it can,
 * for example, be used to represent an invalid entity creation attempt.
 *
 * @param expiry the consensus second at which the entity expires
 * @param autoRenewPeriod the number of seconds between auto-renewals
 * @param autoRenewAccountId the id of the account to be charged for auto-renewals
 */
public record ExpiryMeta(long expiry, long autoRenewPeriod, @Nullable AccountID autoRenewAccountId) {

    /**
     * A sentinel value indicating some part of the metadata is not available..
     */
    public static long NA = Long.MIN_VALUE;

    public boolean hasExplicitExpiry() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasAutoRenewPeriod() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasAutoRenewAccountId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasFullAutoRenewSpec() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
