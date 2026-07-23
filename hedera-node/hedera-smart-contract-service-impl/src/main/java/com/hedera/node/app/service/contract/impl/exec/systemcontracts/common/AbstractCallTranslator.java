// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.systemcontracts.common;

import static java.util.Objects.requireNonNull;
import com.google.common.annotations.VisibleForTesting;
import com.hedera.node.app.service.contract.impl.exec.metrics.ContractMetrics;
import com.hedera.node.app.service.contract.impl.exec.utils.SystemContractMethod;
import com.hedera.node.app.service.contract.impl.exec.utils.SystemContractMethod.SystemContract;
import com.hedera.node.app.service.contract.impl.exec.utils.SystemContractMethodRegistry;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;

/**
 * Basic implementation support for a {@link CallTranslator} that returns a translated
 * call when the {@link AbstractCallAttempt} matches and null otherwise.
 * @param <T> the type of the abstract call translator
 */
public abstract class AbstractCallTranslator<T extends AbstractCallAttempt<T>> implements CallTranslator<T> {

    private final SystemContract systemContractKind;

    private final SystemContractMethodRegistry systemContractMethodRegistry;

    private final ContractMetrics contractMetrics;

    public AbstractCallTranslator(@NonNull final SystemContract systemContractKind, @NonNull final SystemContractMethodRegistry systemContractMethodRegistry, @NonNull final ContractMetrics contractMetrics) {
        this.systemContractKind = requireNonNull(systemContractKind);
        this.systemContractMethodRegistry = requireNonNull(systemContractMethodRegistry);
        this.contractMetrics = requireNonNull(contractMetrics);
    }

    @Override
    @Nullable
    public Call translateCallAttempt(@NonNull final T attempt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void registerMethods(@NonNull final SystemContractMethod... methods) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void registerMethod(@NonNull final SystemContractMethod methodWithoutContract, @NonNull final SystemContractMethod methodWithContract) {
        requireNonNull(methodWithoutContract);
        requireNonNull(methodWithContract);
        methodWithContract.verifyComplete();
        if (systemContractMethodRegistry != null) {
            systemContractMethodRegistry.register(methodWithoutContract, methodWithContract);
        }
    }

    @VisibleForTesting
    @NonNull
    public String kind() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
