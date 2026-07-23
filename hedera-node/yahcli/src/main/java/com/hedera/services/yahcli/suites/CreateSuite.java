// SPDX-License-Identifier: Apache-2.0
package com.hedera.services.yahcli.suites;

import static com.hederahashgraph.api.proto.java.ResponseCodeEnum.BUSY;
import static com.hederahashgraph.api.proto.java.ResponseCodeEnum.OK;
import com.hedera.services.bdd.spec.HapiSpec;
import com.hedera.services.bdd.spec.SpecOperation;
import com.hedera.services.bdd.spec.keys.SigControl;
import com.hedera.services.bdd.spec.transactions.TxnUtils;
import com.hedera.services.bdd.spec.transactions.TxnVerbs;
import com.hedera.services.bdd.spec.utilops.CustomSpecAssert;
import com.hedera.services.bdd.spec.utilops.UtilVerbs;
import com.hedera.services.bdd.spec.utilops.inventory.NewSpecKey;
import com.hedera.services.bdd.suites.HapiSuite;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Stream;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.DynamicTest;

public class CreateSuite extends HapiSuite {

    private static final Logger log = LogManager.getLogger(CreateSuite.class);

    public static String NOVELTY = "novel";

    private final Map<String, String> specConfig;

    private final String memo;

    private final long initialBalance;

    private final SigControl sigType;

    private final int numBusyRetries;

    private final boolean receiverSigRequired;

    private final String novelTarget;

    private final String keyLoc;

    private final String passLoc;

    private final AtomicLong createdNo = new AtomicLong(0);

    public CreateSuite(final Map<String, String> specConfig, final long initialBalance, final String memo, final String novelTarget, final SigControl sigType, final int numBusyRetries, final boolean receiverSigRequired, final String keyLoc, final String passLoc) {
        this.memo = memo;
        this.specConfig = specConfig;
        this.novelTarget = novelTarget;
        this.sigType = sigType;
        this.numBusyRetries = numBusyRetries;
        this.initialBalance = initialBalance;
        this.receiverSigRequired = receiverSigRequired;
        this.keyLoc = keyLoc;
        this.passLoc = passLoc;
    }

    @Override
    public List<Stream<DynamicTest>> getSpecsInSuite() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    final Stream<DynamicTest> doCreate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Logger getResultsLogger() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AtomicLong getCreatedNo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean existingKeyPresent(String keyLoc, String passLoc) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean usingExistingKey() {
        return existingKeyPresent(keyLoc, passLoc);
    }
}
