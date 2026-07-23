// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.fees.usage.crypto;

import com.hederahashgraph.api.proto.java.CryptoAllowance;
import com.hederahashgraph.api.proto.java.GrantedCryptoAllowance;
import com.hederahashgraph.api.proto.java.GrantedNftAllowance;
import com.hederahashgraph.api.proto.java.GrantedTokenAllowance;
import com.hederahashgraph.api.proto.java.NftAllowance;
import com.hederahashgraph.api.proto.java.TokenAllowance;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CryptoContextUtils {

    private CryptoContextUtils() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static Map<Long, Long> convertToCryptoMapFromGranted(final List<GrantedCryptoAllowance> allowances) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Map<AllowanceId, Long> convertToTokenMapFromGranted(final List<GrantedTokenAllowance> allowances) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Set<AllowanceId> convertToNftMapFromGranted(final List<GrantedNftAllowance> allowances) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Map<Long, Long> convertToCryptoMap(final List<CryptoAllowance> allowances) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Map<AllowanceId, Long> convertToTokenMap(final List<TokenAllowance> allowances) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Set<AllowanceId> convertToNftMap(final List<NftAllowance> allowances) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int countSerials(final List<NftAllowance> nftAllowancesList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static int getChangedCryptoKeys(final Set<Long> newKeys, final Set<Long> existingKeys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static int getChangedTokenKeys(final Set<AllowanceId> newKeys, final Set<AllowanceId> existingKeys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
