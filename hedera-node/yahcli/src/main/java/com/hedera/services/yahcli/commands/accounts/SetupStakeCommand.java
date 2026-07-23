// SPDX-License-Identifier: Apache-2.0
package com.hedera.services.yahcli.commands.accounts;

import static com.hedera.services.bdd.spec.HapiPropertySource.asEntityString;
import com.hedera.services.bdd.spec.HapiSpec;
import com.hedera.services.bdd.suites.HapiSuite;
import com.hedera.services.yahcli.Yahcli;
import com.hedera.services.yahcli.config.ConfigUtils;
import com.hedera.services.yahcli.suites.StakeSetupSuite;
import java.util.Map;
import java.util.concurrent.Callable;
import picocli.CommandLine;

@CommandLine.Command(name = "activate-staking", subcommands = { CommandLine.HelpCommand.class }, description = "Activates staking on the target network (requires <SHARD>.<REALM>.2 payer)")
public class SetupStakeCommand implements Callable<Integer> {

    private static final long CANONICAL_REWARD_RATE = 6849L;

    private static final long CANONICAL_800_START_BALANCE = 250 * HapiSuite.ONE_MILLION_HBARS;

    private static final long TOTAL_HBAR_SUPPLY = 50_000_000_000L * 100_000_000L;

    @CommandLine.ParentCommand
    Yahcli yahcli;

    @CommandLine.Option(names = { "-p", "--per-node-amount" }, paramLabel = "amount to stake to each node (use h/kh/mh/bh suffixes to scale)")
    String perNodeAmount;

    @CommandLine.Option(names = { "-r", "--staking-reward-rate" }, paramLabel = "reward rate for staking (use h/kh/mh/bh suffixes to scale)")
    String stakingRewardRate;

    @CommandLine.Option(names = { "-b", "--reward-account-balance" }, paramLabel = "balance of the reward account (use h/kh/mh/bh suffixes to scale)")
    String rewardAccountBalance;

    private static final Map<String, Long> SUFFIX_SCALES = Map.of("h", HapiSuite.ONE_HBAR, "kh", 1_000L * HapiSuite.ONE_HBAR, "mh", 1_000_000L * HapiSuite.ONE_HBAR, "bh", 1_000_000_000L * HapiSuite.ONE_HBAR);

    @Override
    public Integer call() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings({ "java:S3776", "java:S1192" })
    private void assertValidParams() {
        if (perNodeAmount != null) {
            parseScaledAmount(perNodeAmount);
        }
        if (stakingRewardRate != null) {
            parseScaledAmount(stakingRewardRate);
        }
        if (rewardAccountBalance != null) {
            parseScaledAmount(rewardAccountBalance);
        }
    }

    private long parseScaledAmount(String amount) {
        if (amount.isBlank()) {
            return 0;
        }
        if ((amount.endsWith("h") || amount.endsWith("H")) && amount.length() > 1) {
            if (Character.isDigit(amount.charAt(amount.length() - 2))) {
                return Long.parseLong(amount.substring(0, amount.length() - 1)) * SUFFIX_SCALES.get("h");
            } else {
                return Long.parseLong(amount.substring(0, amount.length() - 2)) * SUFFIX_SCALES.get(amount.substring(amount.length() - 2).toLowerCase());
            }
        } else {
            return Long.parseLong(amount);
        }
    }
}
