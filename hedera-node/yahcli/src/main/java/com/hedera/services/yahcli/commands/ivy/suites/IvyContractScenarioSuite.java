// SPDX-License-Identifier: Apache-2.0
package com.hedera.services.yahcli.commands.ivy.suites;

import static com.hedera.services.bdd.junit.hedera.utils.WorkingDirUtils.readBytesUnchecked;
import static com.hedera.services.bdd.spec.HapiPropertySource.asContractString;
import static com.hedera.services.bdd.spec.HapiPropertySource.asFileString;
import static com.hedera.services.bdd.spec.assertions.ContractFnResultAsserts.isLiteralResult;
import static com.hedera.services.bdd.spec.assertions.ContractFnResultAsserts.resultWith;
import static com.hedera.services.bdd.spec.assertions.TransactionRecordAsserts.recordWith;
import static com.hedera.services.bdd.spec.assertions.TransferListAsserts.includingDeduction;
import static com.hedera.services.bdd.spec.queries.QueryVerbs.contractCallLocalWithFunctionAbi;
import static com.hedera.services.bdd.spec.queries.QueryVerbs.getContractInfo;
import static com.hedera.services.bdd.spec.queries.QueryVerbs.getTxnRecord;
import static com.hedera.services.bdd.spec.transactions.TxnVerbs.contractCall;
import static com.hedera.services.bdd.spec.transactions.TxnVerbs.contractCallWithFunctionAbi;
import static com.hedera.services.bdd.spec.transactions.TxnVerbs.contractCreate;
import static com.hedera.services.bdd.spec.transactions.TxnVerbs.contractDelete;
import static com.hedera.services.bdd.spec.transactions.TxnVerbs.contractUpdate;
import static com.hedera.services.bdd.spec.utilops.UtilVerbs.blockingOrder;
import static com.hedera.services.bdd.spec.utilops.UtilVerbs.doingContextual;
import static com.hedera.services.bdd.spec.utilops.UtilVerbs.newKeyNamed;
import static com.hedera.services.bdd.spec.utilops.UtilVerbs.noOp;
import static com.hedera.services.bdd.spec.utilops.UtilVerbs.sourcing;
import static com.hedera.services.bdd.spec.utilops.UtilVerbs.sourcingContextual;
import static com.hedera.services.yahcli.commands.ivy.scenarios.ContractScenario.DEFAULT_CONTRACT_INITCODE;
import static com.hedera.services.yahcli.commands.ivy.scenarios.ContractScenario.DEFAULT_LUCKY_NUMBER;
import static com.hedera.services.yahcli.commands.ivy.scenarios.ContractScenario.NOVEL_CONTRACT_NAME;
import static com.hedera.services.yahcli.commands.ivy.scenarios.ContractScenario.PERSISTENT_CONTRACT_NAME;
import static com.hedera.services.yahcli.commands.ivy.scenarios.ScenariosConfig.SCENARIO_PAYER_NAME;
import static java.util.Objects.requireNonNull;
import com.hedera.services.bdd.spec.HapiSpec;
import com.hedera.services.bdd.spec.HapiSpecOperation;
import com.hedera.services.bdd.spec.assertions.ContractInfoAsserts;
import com.hedera.services.bdd.spec.keys.KeyShape;
import com.hedera.services.yahcli.commands.ivy.scenarios.ContractScenario;
import com.hedera.services.yahcli.commands.ivy.scenarios.PersistentContract;
import com.hedera.services.yahcli.commands.ivy.scenarios.ScenariosConfig;
import com.hedera.services.yahcli.config.YahcliKeys;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.File;
import java.math.BigInteger;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Supplier;
import java.util.stream.Stream;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.DynamicTest;

public class IvyContractScenarioSuite extends AbstractIvySuite {

    private static final Logger log = LogManager.getLogger(IvyContractScenarioSuite.class);

    private final boolean novel;

    private final String scenariosLoc;

    public IvyContractScenarioSuite(@NonNull final Map<String, String> specConfig, @NonNull final ScenariosConfig scenariosConfig, @NonNull final Supplier<Supplier<String>> nodeAccounts, @NonNull final Runnable persistUpdatedScenarios, @NonNull final YahcliKeys yahcliKeys, final boolean novel, @NonNull final String scenariosLoc) {
        super(specConfig, scenariosConfig, nodeAccounts, persistUpdatedScenarios, yahcliKeys);
        this.novel = novel;
        this.scenariosLoc = requireNonNull(scenariosLoc);
    }

    @Override
    public List<Stream<DynamicTest>> getSpecsInSuite() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    final Stream<DynamicTest> contractScenario() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Logger getResultsLogger() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private HapiSpecOperation[] novelContractIfDesired(@NonNull final ContractScenario contract) {
        if (!novel) {
            return new HapiSpecOperation[] {};
        }
        final var complex = KeyShape.listOf(KeyShape.threshOf(2, 3), KeyShape.threshOf(1, 3));
        return new HapiSpecOperation[] { newKeyNamed("firstNovelKey").shape(complex), newKeyNamed("secondNovelKey"), sourcingContextual(spec -> contractCreate(NOVEL_CONTRACT_NAME).payingWith(SCENARIO_PAYER_NAME).setNodeFrom(nodeAccounts.get()).adminKey("firstNovelKey").balance(1).bytecode(() -> asFileString(spec.fileIdFactory().apply(contract.getPersistent().getBytecode())))), contractUpdate(NOVEL_CONTRACT_NAME).payingWith(SCENARIO_PAYER_NAME).setNodeFrom(nodeAccounts.get()).newKey("secondNovelKey"), contractDelete(NOVEL_CONTRACT_NAME).payingWith(SCENARIO_PAYER_NAME).setNodeFrom(nodeAccounts.get()).transferAccount(SCENARIO_PAYER_NAME) };
    }

    private static final String PICK_ABI = """
          {
            "inputs": [],
            "name": "pick",
            "outputs": [
              {
                "internalType": "uint32",
                "name": "",
                "type": "uint32"
              }
            ],
            "stateMutability": "view",
            "type": "function"
          }
        """;

    private static final String BELIEVE_IN_ABI = """
          {
           "inputs": [
             {
               "internalType": "uint32",
               "name": "no",
               "type": "uint32"
             }
           ],
           "name": "believeIn",
           "outputs": [],
           "stateMutability": "nonpayable",
           "type": "function"
          }
        """;

    private static final String DONATE_ABI = """
          {
            "inputs": [
              {
                "internalType": "uint160",
                "name": "toNum",
                "type": "uint160"
              },
              {
                "internalType": "string",
                "name": "saying",
                "type": "string"
              }
            ],
            "name": "donate",
            "outputs": [],
            "stateMutability": "payable",
            "type": "function"
          }
        """;
}
