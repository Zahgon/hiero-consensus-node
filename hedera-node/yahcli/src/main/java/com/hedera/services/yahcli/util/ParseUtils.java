// SPDX-License-Identifier: Apache-2.0
package com.hedera.services.yahcli.util;

import static com.hedera.services.bdd.spec.HapiPropertySource.asDotDelimitedLongArray;
import static com.hedera.services.bdd.spec.transactions.TxnUtils.isIdLiteral;
import static com.hedera.services.yahcli.suites.Utils.mismatchedShardRealmMsg;
import com.hedera.services.bdd.spec.keys.SigControl;
import com.hedera.services.yahcli.config.ConfigManager;
import com.hedera.services.yahcli.output.YahcliOutput;
import java.util.Arrays;

public class ParseUtils {

    private ParseUtils() {
        // Utility class
    }

    public static SigControl keyTypeFromParam(YahcliOutput output, final String keyType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void main(String[] args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String normalizePossibleIdLiteral(ConfigManager config, String idLiteral) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
