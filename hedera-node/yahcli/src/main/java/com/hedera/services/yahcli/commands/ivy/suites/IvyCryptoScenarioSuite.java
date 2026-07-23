// SPDX-License-Identifier: Apache-2.0
package com.hedera.services.yahcli.commands.ivy.suites;

import static com.hedera.services.bdd.spec.assertions.AccountInfoAsserts.changeFromSnapshot;
import static com.hedera.services.bdd.spec.queries.QueryVerbs.getAccountBalance;
import static com.hedera.services.bdd.spec.queries.QueryVerbs.getTxnRecord;
import static com.hedera.services.bdd.spec.transactions.TxnVerbs.cryptoCreate;
import static com.hedera.services.bdd.spec.transactions.TxnVerbs.cryptoDelete;
import static com.hedera.services.bdd.spec.transactions.TxnVerbs.cryptoTransfer;
import static com.hedera.services.bdd.spec.transactions.TxnVerbs.cryptoUpdate;
import static com.hedera.services.bdd.spec.transactions.crypto.HapiCryptoTransfer.tinyBarsFromTo;
import static com.hedera.services.bdd.spec.utilops.CustomSpecAssert.allRunFor;
import static com.hedera.services.bdd.spec.utilops.UtilVerbs.balanceSnapshot;
import static com.hedera.services.bdd.spec.utilops.UtilVerbs.newKeyNamed;
import static com.hedera.services.bdd.spec.utilops.UtilVerbs.withOpContext;
import static com.hedera.services.yahcli.commands.ivy.scenarios.CryptoScenario.NOVEL_ACCOUNT_NAME;
import static com.hedera.services.yahcli.commands.ivy.scenarios.CryptoScenario.RECEIVER_NAME;
import static com.hedera.services.yahcli.commands.ivy.scenarios.CryptoScenario.SENDER_NAME;
import static com.hedera.services.yahcli.commands.ivy.scenarios.ScenariosConfig.SCENARIO_PAYER_NAME;
import static java.util.Objects.requireNonNull;
import com.hedera.services.bdd.spec.HapiSpec;
import com.hedera.services.bdd.spec.HapiSpecOperation;
import com.hedera.services.bdd.spec.keys.KeyShape;
import com.hedera.services.yahcli.commands.ivy.scenarios.CryptoScenario;
import com.hedera.services.yahcli.commands.ivy.scenarios.ScenariosConfig;
import com.hedera.services.yahcli.config.YahcliKeys;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Supplier;
import java.util.stream.Stream;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.DynamicTest;

/**
 * Implements the old {@code ValidationScenarios} crypto scenario.
 */
public class IvyCryptoScenarioSuite extends AbstractIvySuite {

    private static final Logger log = LogManager.getLogger(IvyCryptoScenarioSuite.class);

    private final boolean novel;

    public IvyCryptoScenarioSuite(@NonNull final Map<String, String> specConfig, @NonNull final ScenariosConfig scenariosConfig, @NonNull final Supplier<Supplier<String>> nodeAccounts, @NonNull final Runnable persistUpdatedScenarios, @NonNull final YahcliKeys yahcliKeys, final boolean novel) {
        super(specConfig, scenariosConfig, nodeAccounts, persistUpdatedScenarios, yahcliKeys);
        this.novel = novel;
    }

    @Override
    public List<Stream<DynamicTest>> getSpecsInSuite() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    final Stream<DynamicTest> cryptoScenario() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Logger getResultsLogger() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private HapiSpecOperation[] novelAccountIfDesired(@NonNull final AtomicLong transferFee) {
        if (!novel) {
            return new HapiSpecOperation[] {};
        }
        final var complex = KeyShape.threshOf(1, KeyShape.listOf(2), KeyShape.threshOf(1, 3));
        return new HapiSpecOperation[] { newKeyNamed("novelAccountFirstKey").shape(complex), newKeyNamed("novelAccountSecondKey"), cryptoCreate(NOVEL_ACCOUNT_NAME).payingWith(SCENARIO_PAYER_NAME).setNodeFrom(nodeAccounts.get()).balance(ignore -> Math.min(ONE_HBAR, 2 * transferFee.get())).key("novelAccountFirstKey"), cryptoUpdate(NOVEL_ACCOUNT_NAME).payingWith(SCENARIO_PAYER_NAME).setNodeFrom(nodeAccounts.get()).key("novelAccountSecondKey"), cryptoTransfer(tinyBarsFromTo(SENDER_NAME, RECEIVER_NAME, 1L)).payingWith(SCENARIO_PAYER_NAME).setNodeFrom(nodeAccounts.get()).payingWith(NOVEL_ACCOUNT_NAME), cryptoDelete(NOVEL_ACCOUNT_NAME).payingWith(SCENARIO_PAYER_NAME).setNodeFrom(nodeAccounts.get()).transfer(DEFAULT_PAYER) };
    }
}
