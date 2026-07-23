// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.systemcontracts.hts.update;

import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.transaction.TransactionBody;
import com.hedera.node.app.service.contract.impl.exec.gas.DispatchType;
import com.hedera.node.app.service.contract.impl.exec.gas.SystemContractGasCalculator;
import com.hedera.node.app.service.contract.impl.exec.utils.SystemContractMethod;
import com.hedera.node.app.service.contract.impl.hevm.HederaWorldUpdater;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.HashSet;
import java.util.Set;
import javax.inject.Singleton;

/**
 * Provides common functionality for the update related system contracts.
 */
@Singleton
public final class UpdateCommons {

    // The set of all update system contract methods
    public static final Set<SystemContractMethod> updateMethodsSet = new HashSet<>();

    public static long gasRequirement(@NonNull final TransactionBody body, @NonNull final SystemContractGasCalculator systemContractGasCalculator, @NonNull final HederaWorldUpdater.Enhancement enhancement, @NonNull final AccountID payerId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private UpdateCommons() {
    }
}
