// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.networkadmin;

import com.hedera.hapi.node.base.Transaction;
import com.hedera.hapi.node.transaction.TransactionResponse;
import com.hedera.pbj.runtime.RpcMethodDefinition;
import com.hedera.pbj.runtime.RpcServiceDefinition;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Set;

/**
 * The request and responses for freeze service.
 */
@SuppressWarnings("java:S6548")
public final class FreezeServiceDefinition implements RpcServiceDefinition {

    /**
     * The global singleton FreezeServiceDefinition INSTANCE.
     */
    public static final FreezeServiceDefinition INSTANCE = new FreezeServiceDefinition();

    private static final Set<RpcMethodDefinition<?, ?>> methods = Set.of(new RpcMethodDefinition<>("freeze", Transaction.class, TransactionResponse.class));

    private FreezeServiceDefinition() {
        // Forbid instantiation
    }

    @Override
    @NonNull
    public String basePath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public Set<RpcMethodDefinition<?, ?>> methods() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
