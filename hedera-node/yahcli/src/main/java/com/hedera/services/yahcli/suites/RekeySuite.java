// SPDX-License-Identifier: Apache-2.0
package com.hedera.services.yahcli.suites;

import static com.hedera.services.yahcli.suites.Utils.extractAccount;
import com.hedera.services.bdd.spec.HapiSpec;
import com.hedera.services.bdd.spec.keys.SigControl;
import com.hedera.services.bdd.spec.transactions.TxnUtils;
import com.hedera.services.bdd.spec.transactions.TxnVerbs;
import com.hedera.services.bdd.spec.utilops.UtilVerbs;
import com.hedera.services.bdd.suites.HapiSuite;
import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.DynamicTest;

public class RekeySuite extends HapiSuite {

    private static final Logger log = LogManager.getLogger(RekeySuite.class);

    private final String account;

    private final String replKeyLoc;

    private final String replTarget;

    private final boolean genNewKey;

    private final SigControl sigType;

    private final Map<String, String> specConfig;

    public RekeySuite(Map<String, String> specConfig, String account, String replKeyLoc, boolean genNewKey, SigControl sigType, String replTarget) {
        this.specConfig = specConfig;
        this.replKeyLoc = replKeyLoc;
        this.genNewKey = genNewKey;
        this.replTarget = replTarget;
        this.sigType = sigType;
        this.account = extractAccount(account);
    }

    @Override
    public List<Stream<DynamicTest>> getSpecsInSuite() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    final Stream<DynamicTest> rekey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Logger getResultsLogger() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
