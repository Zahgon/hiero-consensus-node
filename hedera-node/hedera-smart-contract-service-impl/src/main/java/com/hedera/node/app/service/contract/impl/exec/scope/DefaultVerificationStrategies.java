// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.scope;

import static com.hedera.node.app.service.contract.impl.exec.scope.HederaNativeOperations.MISSING_ENTITY_NUMBER;
import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.maybeMissingNumberOf;
import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.tuweniToPbjBytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import org.hyperledger.besu.datatypes.Address;

/**
 * Implements the default {@link VerificationStrategies} for use in signature activation tests.
 */
public class DefaultVerificationStrategies implements VerificationStrategies {

    public VerificationStrategy activatingOnlyContractKeysFor(@NonNull final Address sender, final boolean requiresDelegatePermission, @NonNull final HederaNativeOperations nativeOperations) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
