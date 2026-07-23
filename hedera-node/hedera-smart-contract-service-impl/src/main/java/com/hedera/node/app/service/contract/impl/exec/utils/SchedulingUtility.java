// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.utils;

import com.hedera.hapi.node.base.ResponseCodeEnum;
import com.hedera.hapi.node.scheduled.SchedulableTransactionBody;
import com.hedera.hapi.node.transaction.TransactionBody;
import com.hedera.node.app.spi.workflows.HandleException;
import edu.umd.cs.findbugs.annotations.NonNull;

public final class SchedulingUtility {

    private SchedulingUtility() {
    }

    @NonNull
    public static SchedulableTransactionBody ordinaryChildAsSchedulable(@NonNull final TransactionBody transactionBody) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
