// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.schedule.impl.handlers;

import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.HederaFunctionality;
import com.hedera.hapi.node.base.ResponseCodeEnum;
import com.hedera.hapi.node.base.ScheduleID;
import com.hedera.hapi.node.base.Timestamp;
import com.hedera.hapi.node.base.TransactionID;
import com.hedera.hapi.node.scheduled.SchedulableTransactionBody.DataOneOfType;
import com.hedera.hapi.node.state.schedule.Schedule;
import com.hedera.hapi.node.transaction.TransactionBody;
import com.hedera.node.app.spi.workflows.HandleException;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.time.Instant;

/**
 * A package-private utility class for Schedule Handlers.
 */
public final class HandlerUtility {

    private HandlerUtility() {
    }

    @NonNull
    public static TransactionBody childAsOrdinary(@NonNull final Schedule scheduleInState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static HederaFunctionality functionalityForType(@NonNull final DataOneOfType transactionType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    static Schedule createProvisionalSchedule(@NonNull final TransactionBody body, @NonNull final Instant consensusNow, final long defaultLifetime, final boolean longTermEnabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    static TransactionID transactionIdForScheduled(@NonNull final Schedule schedule) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TransactionID scheduledTxnIdFrom(@NonNull final TransactionID schedulingTxnId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static long calculateExpiration(@Nullable final Timestamp givenExpiration, @NonNull final Instant consensusNow, final long defaultLifetime, final boolean longTermEnabled) {
        if (givenExpiration != null && longTermEnabled) {
            return givenExpiration.seconds();
        } else {
            return consensusNow.plusSeconds(defaultLifetime).getEpochSecond();
        }
    }
}
