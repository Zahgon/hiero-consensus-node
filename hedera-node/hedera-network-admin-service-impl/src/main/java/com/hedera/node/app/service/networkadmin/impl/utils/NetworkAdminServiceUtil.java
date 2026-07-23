// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.networkadmin.impl.utils;

import static java.lang.System.arraycopy;
import com.google.common.primitives.Longs;
import com.hedera.hapi.node.base.AccountID;
import edu.umd.cs.findbugs.annotations.NonNull;
import org.hiero.base.utility.CommonUtils;

/**
 * Provides utility methods for network admin operations.
 */
public final class NetworkAdminServiceUtil {

    private NetworkAdminServiceUtil() {
        throw new UnsupportedOperationException("Utility class");
    }

    @NonNull
    public static String asHexedEvmAddress(@NonNull final AccountID accountId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    private static byte[] asEvmAddress(final long num) {
        final byte[] evmAddress = new byte[20];
        arraycopy(Longs.toByteArray(num), 0, evmAddress, 12, 8);
        return evmAddress;
    }
}
