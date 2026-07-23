// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.token.impl.handlers;

import com.hedera.hapi.node.base.AccountID;
import com.hedera.node.config.data.AccountsConfig;
import com.swirlds.config.api.Configuration;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;

/**
 * This class contains common functionality needed for crypto handlers.
 */
public class BaseCryptoHandler {

    @NonNull
    public static AccountID asAccount(final long shard, final long realm, final long num) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isStakingAccount(@NonNull final Configuration configuration, @Nullable final AccountID accountID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean hasAccountNumOrAlias(@Nullable final AccountID accountID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
