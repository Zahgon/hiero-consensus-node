// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.scope;

import static com.hedera.node.app.service.contract.impl.exec.scope.VerificationStrategy.Decision.INVALID;
import static com.hedera.node.app.service.contract.impl.exec.scope.VerificationStrategy.Decision.VALID;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.Key;
import edu.umd.cs.findbugs.annotations.NonNull;

/**
 * A {@link VerificationStrategy} that verifies signatures as if both of two contracts are "active; but never
 * using top-level signatures.
 *
 * <p>This is the verification strategy used to support the {@code contracts.keys.legacyActivations} property.
 */
public class EitherOrVerificationStrategy implements VerificationStrategy {

    private final VerificationStrategy firstStrategy;

    private final VerificationStrategy secondStrategy;

    /**
     * @param firstStrategy the first verification strategy to be used
     * @param secondStrategy the second verification strategy to be used
     */
    public EitherOrVerificationStrategy(@NonNull final VerificationStrategy firstStrategy, @NonNull final VerificationStrategy secondStrategy) {
        this.firstStrategy = firstStrategy;
        this.secondStrategy = secondStrategy;
    }

    @Override
    public Decision decideForPrimitive(@NonNull final Key key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
