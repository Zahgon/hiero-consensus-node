// SPDX-License-Identifier: Apache-2.0
package com.hedera.services.yahcli.commands.ivy.suites;

import static com.hedera.services.bdd.spec.HapiPropertySource.asContractString;
import static com.hedera.services.bdd.spec.HapiPropertySource.asFileString;
import static com.hedera.services.bdd.spec.HapiPropertySource.asTopicString;
import static com.hedera.services.bdd.spec.keys.KeyShape.ED25519;
import static com.hedera.services.bdd.spec.queries.QueryVerbs.getContractBytecode;
import static com.hedera.services.bdd.spec.queries.QueryVerbs.getContractInfo;
import static com.hedera.services.bdd.spec.queries.QueryVerbs.getFileContents;
import static com.hedera.services.bdd.spec.queries.QueryVerbs.getFileInfo;
import static com.hedera.services.bdd.spec.queries.QueryVerbs.getTopicInfo;
import static com.hedera.services.bdd.spec.transactions.TxnVerbs.contractCreate;
import static com.hedera.services.bdd.spec.transactions.TxnVerbs.createTopic;
import static com.hedera.services.bdd.spec.transactions.TxnVerbs.fileCreate;
import static com.hedera.services.bdd.spec.utilops.CustomSpecAssert.allRunFor;
import static com.hedera.services.bdd.spec.utilops.UtilVerbs.doingContextual;
import static com.hedera.services.bdd.spec.utilops.UtilVerbs.fundOrCreateEd25519Account;
import static com.hedera.services.yahcli.commands.ivy.scenarios.ScenariosConfig.SCENARIO_PAYER_NAME;
import static com.hederahashgraph.api.proto.java.ResponseCodeEnum.BUSY;
import static java.util.Objects.requireNonNull;
import com.google.protobuf.ByteString;
import com.hedera.services.bdd.spec.HapiPropertySource;
import com.hedera.services.bdd.spec.SpecOperation;
import com.hedera.services.bdd.spec.keys.KeyShape;
import com.hedera.services.bdd.suites.HapiSuite;
import com.hedera.services.yahcli.commands.ivy.scenarios.Scenarios;
import com.hedera.services.yahcli.commands.ivy.scenarios.ScenariosConfig;
import com.hedera.services.yahcli.config.YahcliKeys;
import com.hederahashgraph.api.proto.java.Key;
import com.hederahashgraph.api.proto.java.KeyList;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.Map;
import java.util.function.LongConsumer;
import java.util.function.Supplier;
import net.i2p.crypto.eddsa.EdDSAPrivateKey;
import org.junit.jupiter.api.Assertions;

public abstract class AbstractIvySuite extends HapiSuite {

    protected final Map<String, String> specConfig;

    protected final ScenariosConfig scenariosConfig;

    protected final Supplier<Supplier<String>> nodeAccounts;

    protected final Runnable persistUpdatedScenarios;

    protected final YahcliKeys yahcliKeys;

    protected AbstractIvySuite(@NonNull final Map<String, String> specConfig, @NonNull final ScenariosConfig scenariosConfig, @NonNull final Supplier<Supplier<String>> nodeAccounts, @NonNull final Runnable persistUpdatedScenarios, @NonNull final YahcliKeys yahcliKeys) {
        this.specConfig = requireNonNull(specConfig);
        this.scenariosConfig = requireNonNull(scenariosConfig);
        this.nodeAccounts = requireNonNull(nodeAccounts);
        this.persistUpdatedScenarios = requireNonNull(persistUpdatedScenarios);
        this.yahcliKeys = yahcliKeys;
    }

    protected SpecOperation ensureScenarioPayer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected SpecOperation ensureEd25519Account(@NonNull final String name, @Nullable final Long maybeNumber, final long desiredBalance, @NonNull LongConsumer onCreatedNumber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected SpecOperation ensureEd25519File(@NonNull final String name, @Nullable final Long number, @NonNull final byte[] contents, @NonNull final LongConsumer onCreatedNumber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected SpecOperation ensureEd25519Contract(@NonNull final String name, @Nullable final Long number, @NonNull final String initcodeName, @NonNull final LongConsumer onCreatedNumber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected SpecOperation ensureEd25519Topic(@NonNull final String name, @Nullable final Long number, @NonNull final LongConsumer onCreatedNumber, @NonNull final LongConsumer onObservedSequenceNumber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Scenarios getOrCreateScenarios() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
