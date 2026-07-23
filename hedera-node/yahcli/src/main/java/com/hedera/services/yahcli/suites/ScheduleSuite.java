// SPDX-License-Identifier: Apache-2.0
package com.hedera.services.yahcli.suites;

import static com.hedera.services.bdd.spec.HapiPropertySource.asEntityString;
import com.hedera.services.bdd.spec.HapiSpec;
import com.hedera.services.bdd.spec.SpecOperation;
import com.hedera.services.bdd.spec.props.MapPropertySource;
import com.hedera.services.bdd.spec.transactions.schedule.HapiScheduleSign;
import com.hedera.services.bdd.suites.HapiSuite;
import com.hedera.services.yahcli.config.ConfigManager;
import com.hedera.services.yahcli.util.HapiSpecUtils;
import java.util.List;
import java.util.stream.Stream;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.DynamicTest;

public class ScheduleSuite extends HapiSuite {

    private static final Logger log = LogManager.getLogger(ScheduleSuite.class);

    private final ConfigManager configManager;

    private final String scheduleId;

    public ScheduleSuite(final ConfigManager configManager, final String scheduleId) {
        this.configManager = configManager;
        this.scheduleId = scheduleId;
    }

    @Override
    public List<Stream<DynamicTest>> getSpecsInSuite() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    final Stream<DynamicTest> doSchedule() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Logger getResultsLogger() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
