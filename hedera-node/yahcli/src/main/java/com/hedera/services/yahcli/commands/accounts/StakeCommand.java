// SPDX-License-Identifier: Apache-2.0
package com.hedera.services.yahcli.commands.accounts;

import static com.hedera.services.bdd.spec.HapiPropertySource.asEntityString;
import static com.hedera.services.yahcli.util.ParseUtils.normalizePossibleIdLiteral;
import com.hedera.services.bdd.spec.HapiSpec;
import com.hedera.services.yahcli.config.ConfigManager;
import com.hedera.services.yahcli.config.ConfigUtils;
import com.hedera.services.yahcli.suites.StakeSuite;
import com.hedera.services.yahcli.suites.Utils;
import java.util.concurrent.Callable;
import picocli.CommandLine;

@CommandLine.Command(name = "stake", subcommands = { CommandLine.HelpCommand.class }, description = "Changes the staking election for an account")
public class StakeCommand implements Callable<Integer> {

    @CommandLine.ParentCommand
    AccountsCommand accountsCommand;

    @CommandLine.Option(names = { "-n", "--to-node-id" }, paramLabel = "id of node to stake to")
    String electedNodeId;

    @CommandLine.Option(names = { "-a", "--to-account-num" }, paramLabel = "the account to stake to")
    String electedAccountNum;

    @CommandLine.Option(names = { "--stop-declining-rewards" }, paramLabel = "trigger to add declineReward=false")
    Boolean stopDecliningRewards;

    @CommandLine.Option(names = { "--start-declining-rewards" }, paramLabel = "trigger to add declineReward=true")
    Boolean startDecliningRewards;

    @CommandLine.Parameters(arity = "0..1", paramLabel = "<account>", description = "the account to stake")
    String stakedAccountNum;

    @Override
    public Integer call() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings({ "java:S3776", "java:S1192" })
    private void assertValidParams(ConfigManager config) {
        if (stopDecliningRewards != null && startDecliningRewards != null) {
            throw new CommandLine.ParameterException(accountsCommand.getYahcli().getSpec().commandLine(), "Cannot both start and stop declining rewards");
        }
        final var normalizedElectedNodeId = normalizePossibleIdLiteral(config, electedNodeId);
        final var normalizedElectedAccountNum = normalizePossibleIdLiteral(config, electedAccountNum);
        final var changedDeclineRewards = startDecliningRewards != null || stopDecliningRewards != null;
        if (normalizedElectedNodeId != null) {
            if (normalizedElectedAccountNum != null) {
                throw new CommandLine.ParameterException(accountsCommand.getYahcli().getSpec().commandLine(), "Cannot stake to both node (" + normalizedElectedNodeId + ") and account (" + normalizedElectedAccountNum + ")");
            }
            try {
                Long.parseLong(normalizedElectedNodeId);
            } catch (final Exception any) {
                throw new CommandLine.ParameterException(accountsCommand.getYahcli().getSpec().commandLine(), "--node-id value '" + normalizedElectedNodeId + "' is un-parseable (" + any.getMessage() + ")");
            }
        } else if (normalizedElectedAccountNum == null && !changedDeclineRewards) {
            throw new CommandLine.ParameterException(accountsCommand.getYahcli().getSpec().commandLine(), "Must stake to either a node or an account (" + normalizedElectedAccountNum + "); or " + "start/stop declining rewards");
        } else if (normalizedElectedAccountNum != null) {
            try {
                Utils.extractAccount(normalizedElectedAccountNum);
            } catch (final Exception any) {
                throw new CommandLine.ParameterException(accountsCommand.getYahcli().getSpec().commandLine(), "--account-num value '" + normalizedElectedAccountNum + "' is un-parseable (" + any.getMessage() + ")");
            }
        }
        final var normalizedStakedAccountNum = normalizePossibleIdLiteral(config, stakedAccountNum);
        if (normalizedStakedAccountNum != null) {
            try {
                Utils.extractAccount(normalizedStakedAccountNum);
            } catch (final Exception any) {
                throw new CommandLine.ParameterException(accountsCommand.getYahcli().getSpec().commandLine(), "staked account parameter '" + normalizedStakedAccountNum + "' is un-parseable (" + any.getMessage() + ")");
            }
        }
    }
}
