// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.workflows.handle.steps;

import static com.hedera.node.app.workflows.handle.HandleWorkflow.initializeBuilderInfo;
import com.hedera.hapi.node.base.HederaFunctionality;
import com.hedera.hapi.node.transaction.ExchangeRateSet;
import com.hedera.node.app.spi.info.NodeInfo;
import com.hedera.node.app.spi.store.ReadableStoreFactory;
import com.hedera.node.app.spi.workflows.record.StreamBuilder;
import com.hedera.node.app.workflows.TransactionInfo;
import com.hedera.node.app.workflows.handle.record.TokenContextImpl;
import com.hedera.node.app.workflows.handle.stack.SavepointStackImpl;
import com.hedera.node.app.workflows.prehandle.PreHandleResult;
import com.swirlds.config.api.Configuration;
import com.swirlds.state.State;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.time.Instant;
import java.util.function.Consumer;

public record ParentTxn(@NonNull HederaFunctionality functionality, @NonNull Instant consensusNow, @NonNull State state, @NonNull TransactionInfo txnInfo, @NonNull TokenContextImpl tokenContextImpl, @NonNull SavepointStackImpl stack, @NonNull PreHandleResult preHandleResult, @NonNull ReadableStoreFactory readableStoreFactory, @NonNull Configuration config, @NonNull NodeInfo creatorInfo) {

    public StreamBuilder initBaseBuilder(@NonNull final ExchangeRateSet exchangeRates) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T extends StreamBuilder> T initBaseBuilder(@NonNull final ExchangeRateSet exchangeRates, @NonNull final Class<T> builderType, @NonNull final Consumer<T> builderSpec) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StreamBuilder baseBuilder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
