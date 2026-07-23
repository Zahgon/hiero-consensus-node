// SPDX-License-Identifier: Apache-2.0
package com.hedera.services.yahcli.commands.accounts;

import static com.hedera.services.bdd.spec.HapiPropertySource.asEntityString;
import static com.hedera.services.yahcli.util.ParseUtils.normalizePossibleIdLiteral;
import com.hedera.services.bdd.spec.HapiSpec;
import com.hedera.services.yahcli.Yahcli;
import com.hedera.services.yahcli.config.ConfigUtils;
import com.hedera.services.yahcli.suites.SendSuite;
import java.util.concurrent.Callable;
import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.HelpCommand;
import picocli.CommandLine.ParentCommand;

@Command(name = "send", subcommands = { HelpCommand.class }, description = "Transfers funds from the payer to a target account")
public class SendCommand implements Callable<Integer> {

    private static final long TINYBARS_PER_HBAR = 100_000_000L;

    private static final long TINYBARS_PER_KILOBAR = 1_000 * TINYBARS_PER_HBAR;

    @ParentCommand
    AccountsCommand accountsCommand;

    @CommandLine.Option(names = { "--to" }, paramLabel = "<beneficiary>", description = "account to receive the funds")
    String beneficiary;

    @CommandLine.Option(names = { "--memo" }, paramLabel = "<memo>", description = "memo to use for the CryptoTransfer")
    String memo;

    @CommandLine.Parameters(paramLabel = "<amount_to_send>", description = "how many units of the denomination to send")
    String amountRepr;

    @CommandLine.Option(names = { "-d", "--denomination" }, paramLabel = "denomination", description = "{ tinybar | hbar | kilobar | <HTS token num> }", defaultValue = "hbar")
    String denomination;

    @CommandLine.Option(names = { "--decimals" }, paramLabel = "<decimals>", defaultValue = "6", description = "for an HTS token denomination, the number of decimals")
    Integer decimals;

    @CommandLine.Option(names = { "--inside-batch" }, paramLabel = "<AtomicBatch?>", defaultValue = "false", description = "whether to send the transfer inside a batch")
    Boolean insideBatch;

    @Override
    public Integer call() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isHbarDenomination(final String denomination) {
        return "tinybar".equals(denomination) || "hbar".equals(denomination) || "kilobar".equals(denomination);
    }

    public static long validatedTinybars(final Yahcli yahcli, final String amountRepr, final String denomination) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long validatedUnits(final String amountRepr, Integer decimals) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String maybeScheduleSuccess(boolean isSchedule) {
        final var message = new StringBuilder();
        if (isSchedule) {
            message.append("Scheduled ");
        }
        return message.toString();
    }

    private String maybeScheduleFail(boolean isSchedule) {
        final var message = new StringBuilder();
        if (isSchedule) {
            message.append("could not schedule send ");
        } else {
            message.append("could not send ");
        }
        return message.toString();
    }

    private String maybeScheduleId(boolean isSchedule, SendSuite delegate) {
        final var message = new StringBuilder();
        if (isSchedule) {
            final var scheduleId = delegate.getScheduleId().get();
            message.append(" and schedule ID ");
            message.append(asEntityString(scheduleId.getShardNum(), scheduleId.getRealmNum(), scheduleId.getScheduleNum()));
        }
        return message.toString();
    }
}
