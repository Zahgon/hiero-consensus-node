// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.scope;

import com.hedera.hapi.node.base.ContractID;
import com.hedera.hapi.node.base.Key;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Objects;

/**
 * A {@link VerificationStrategy} that verifies signatures from a single active contract. This is the
 * verification strategy used within the EVM to check receiver signature requirements.
 */
public class ActiveContractVerificationStrategy implements VerificationStrategy {

    private final ContractID activeContractID;

    private final Bytes activeAddress;

    private final boolean requiresDelegatePermission;

    private final UseTopLevelSigs useTopLevelSigs;

    /**
     * Enum whether to use the top level signature
     */
    public enum UseTopLevelSigs {

        /**
         * Use top level signature
         */
        YES,
        /**
         * Do not use top level signature
         */
        NO
    }

    /**
     * @param activeContractID the active contract id
     * @param activeAddress the active address
     * @param requiresDelegatePermission if delegate permission is required
     * @param useTopLevelSigs whether to use the top level signature
     */
    public ActiveContractVerificationStrategy(final ContractID activeContractID, @NonNull final Bytes activeAddress, final boolean requiresDelegatePermission, @NonNull final UseTopLevelSigs useTopLevelSigs) {
        this.activeContractID = activeContractID;
        this.useTopLevelSigs = Objects.requireNonNull(useTopLevelSigs);
        this.activeAddress = Objects.requireNonNull(activeAddress);
        this.requiresDelegatePermission = requiresDelegatePermission;
    }

    @Override
    public Decision decideForPrimitive(@NonNull final Key key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ContractID getActiveContractID() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Bytes getActiveAddress() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean requiresDelegatePermission() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Decision decisionFor(@NonNull final ContractID authorizedId) {
        if (authorizedId.hasContractNum() && activeContractID.hasContractNum() && authorizedId.contractNumOrThrow().equals(activeContractID.contractNumOrThrow())) {
            return Decision.VALID;
        } else if (authorizedId.hasEvmAddress() && activeAddress.equals(authorizedId.evmAddress())) {
            return Decision.VALID;
        } else {
            return Decision.INVALID;
        }
    }
}
