// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.scope;

import static com.hedera.node.app.service.contract.impl.exec.scope.VerificationStrategy.Decision.DELEGATE_TO_CRYPTOGRAPHIC_VERIFICATION;
import static com.hedera.node.app.service.contract.impl.exec.scope.VerificationStrategy.Decision.INVALID;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.Key;
import edu.umd.cs.findbugs.annotations.NonNull;

/**
 * A {@link VerificationStrategy} that will delegate verification of a specific key's signature
 * to the top-level cryptographic verification strategy; and mark all other keys invalid.
 */
public class SpecificCryptoVerificationStrategy implements VerificationStrategy {

    private final Key qualifyingKey;

    public SpecificCryptoVerificationStrategy(@NonNull final Key qualifyingKey) {
        requireNonNull(qualifyingKey);
        if (!qualifyingKey.hasEd25519() && !qualifyingKey.hasEcdsaSecp256k1()) {
            throw new IllegalArgumentException("Qualifying key must be a cryptographic key");
        }
        this.qualifyingKey = qualifyingKey;
    }

    @Override
    public Decision decideForPrimitive(@NonNull final Key key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
