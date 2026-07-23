// SPDX-License-Identifier: Apache-2.0
package com.hedera.services.yahcli.config;

import static com.hedera.services.bdd.spec.utilops.inventory.AccessoryUtils.keyFileAt;
import com.hedera.node.app.config.ConfigProviderBase;
import com.hedera.services.bdd.spec.HapiSpec;
import com.hedera.services.bdd.spec.fees.FeesAndRatesProvider;
import com.hedera.services.bdd.spec.infrastructure.HapiClients;
import com.hedera.services.bdd.spec.props.MapPropertySource;
import com.hedera.services.bdd.spec.queries.HapiQueryOp;
import com.hedera.services.bdd.spec.queries.file.HapiGetFileContents;
import com.hedera.services.bdd.spec.transactions.HapiTxnOp;
import com.hedera.services.bdd.spec.utilops.CustomSpecAssert;
import com.hedera.services.bdd.spec.utilops.inventory.AccessoryUtils;
import com.hedera.services.bdd.suites.meta.VersionInfoSpec;
import com.hedera.services.yahcli.Yahcli;
import com.hedera.services.yahcli.suites.BalanceSuite;
import com.hedera.services.yahcli.suites.CostOfEveryThingSuite;
import com.hedera.services.yahcli.suites.CreateNodeSuite;
import com.hedera.services.yahcli.suites.CreateRegisteredNodeSuite;
import com.hedera.services.yahcli.suites.CreateSuite;
import com.hedera.services.yahcli.suites.DeleteNodeSuite;
import com.hedera.services.yahcli.suites.DeleteRegisteredNodeSuite;
import com.hedera.services.yahcli.suites.FreezeHelperSuite;
import com.hedera.services.yahcli.suites.RekeySuite;
import com.hedera.services.yahcli.suites.ScheduleSuite;
import com.hedera.services.yahcli.suites.SendSuite;
import com.hedera.services.yahcli.suites.SpecialFileHashSuite;
import com.hedera.services.yahcli.suites.StakeSetupSuite;
import com.hedera.services.yahcli.suites.StakeSuite;
import com.hedera.services.yahcli.suites.SysFileDownloadSuite;
import com.hedera.services.yahcli.suites.SysFileUploadSuite;
import com.hedera.services.yahcli.suites.UpdateNodeSuite;
import com.hedera.services.yahcli.suites.UpdateRegisteredNodeSuite;
import com.hedera.services.yahcli.suites.UpgradeHelperSuite;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

public class ConfigUtils {

    private ConfigUtils() {
        throw new UnsupportedOperationException("Utility Class");
    }

    public static Optional<File> keyFileFor(String keysLoc, String typedNum) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static File uncheckedKeyFileFor(String keysLoc, String typedNum) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void ensureDir(String loc) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ConfigManager configFrom(Yahcli yahcli) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<Class<?>> YAHCLI_LOGGING_CLASSES = List.of(BalanceSuite.class, RekeySuite.class, SysFileUploadSuite.class, SysFileDownloadSuite.class, FreezeHelperSuite.class, UpgradeHelperSuite.class, CostOfEveryThingSuite.class, MapPropertySource.class, HapiClients.class, FeesAndRatesProvider.class, HapiQueryOp.class, HapiTxnOp.class, HapiGetFileContents.class, HapiSpec.class, VersionInfoSpec.class, SendSuite.class, ScheduleSuite.class, CreateSuite.class, SpecialFileHashSuite.class, StakeSuite.class, StakeSetupSuite.class, CustomSpecAssert.class, ConfigProviderBase.class, CreateNodeSuite.class, UpdateNodeSuite.class, DeleteNodeSuite.class, CreateRegisteredNodeSuite.class, UpdateRegisteredNodeSuite.class, DeleteRegisteredNodeSuite.class);
}
