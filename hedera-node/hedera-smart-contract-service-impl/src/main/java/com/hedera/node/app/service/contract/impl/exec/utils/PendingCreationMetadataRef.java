// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.utils;

import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.ContractID;
import com.hedera.node.app.service.contract.impl.annotations.TransactionScope;
import com.hedera.node.app.service.contract.impl.exec.processors.CustomContractCreationProcessor;
import com.hedera.node.app.service.contract.impl.records.ContractOperationStreamBuilder;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Inject;

/**
 * Wrapper that holds a reference to the {@link ContractOperationStreamBuilder} that should receive
 * the bytecode sidecar in the next {@code codeSuccess()}  call of {@link CustomContractCreationProcessor}.
 */
@TransactionScope
public class PendingCreationMetadataRef {

    private final Map<ContractID, PendingCreationMetadata> pendingMetadata = new LinkedHashMap<>();

    @Inject
    public PendingCreationMetadataRef() {
        // Dagger2
    }

    public void set(@NonNull final ContractID contractID, @NonNull final PendingCreationMetadata metadata) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public PendingCreationMetadata getAndClearOrThrowFor(@NonNull final ContractID contractID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
