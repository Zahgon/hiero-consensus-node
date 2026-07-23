// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.systemcontracts.hss.schedulecall;

import static java.util.Objects.requireNonNull;
import com.esaulpaugh.headlong.abi.Address;
import com.esaulpaugh.headlong.abi.Tuple;
import com.google.common.annotations.VisibleForTesting;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.ContractID;
import com.hedera.hapi.node.base.Key;
import com.hedera.hapi.node.base.Timestamp;
import com.hedera.hapi.node.contract.ContractCallTransactionBody;
import com.hedera.hapi.node.scheduled.SchedulableTransactionBody;
import com.hedera.hapi.node.scheduled.ScheduleCreateTransactionBody;
import com.hedera.hapi.node.transaction.TransactionBody;
import com.hedera.node.app.service.contract.impl.exec.systemcontracts.hss.HssCallAttempt;
import com.hedera.node.app.service.contract.impl.utils.ConversionUtils;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * Provides help in decoding an {@link HssCallAttempt} representing an scheduleCall into a synthetic
 * {@link TransactionBody}.
 */
@Singleton
public class ScheduleCallDecoder {

    /**
     * Default constructor for injection.
     */
    @Inject
    public ScheduleCallDecoder() {
        // Dagger2
    }

    public TransactionBody decodeScheduleCall(@NonNull final HssCallAttempt attempt, @NonNull final Set<Key> keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    public TransactionBody transactionBodyFor(@NonNull final HssCallAttempt attempt, @NonNull final ScheduleCreateTransactionBody scheduleCreateTrx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    public ScheduleCreateTransactionBody scheduleCreateTransactionBodyFor(@NonNull final SchedulableTransactionBody scheduleTrx, @NonNull final Set<Key> keys, final long expirySecond, @NonNull final AccountID payer, boolean waitForExpiry) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    public SchedulableTransactionBody scheduledTransactionBodyFor(@NonNull final ContractID contractId, final long gasLimit, final long value, @NonNull byte[] callData) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
