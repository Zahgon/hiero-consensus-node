// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.handlers;

import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.ContractID;
import com.hedera.hapi.node.state.schedule.Schedule;
import com.hedera.hapi.node.state.token.Account;
import com.hedera.hapi.node.state.token.Token;
import com.hedera.hapi.node.transaction.Query;
import com.hedera.node.app.service.contract.impl.utils.ConversionUtils;
import com.hedera.node.app.service.entityid.EntityIdFactory;
import com.hedera.node.app.service.schedule.ReadableScheduleStore;
import com.hedera.node.app.service.token.ReadableAccountStore;
import com.hedera.node.app.service.token.ReadableTokenStore;
import com.hedera.node.app.spi.workflows.PaidQueryHandler;
import com.hedera.node.app.spi.workflows.QueryContext;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.function.Function;

public abstract class AbstractContractPaidQueryHandler<T> extends PaidQueryHandler {

    protected final EntityIdFactory entityIdFactory;

    protected final Function<Query, T> operationGetter;

    protected final Function<T, ContractID> contractIdGetter;

    public AbstractContractPaidQueryHandler(@NonNull final EntityIdFactory entityIdFactory, @NonNull final Function<Query, T> operationGetter, @NonNull final Function<T, ContractID> contractIdGetter) {
        this.entityIdFactory = requireNonNull(entityIdFactory);
        this.operationGetter = requireNonNull(operationGetter);
        this.contractIdGetter = requireNonNull(contractIdGetter);
    }

    protected T getOperation(@NonNull final QueryContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ContractID getContractId(@NonNull final QueryContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    protected Account accountFrom(@NonNull final QueryContext context, @NonNull final ContractID contractId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    protected Token tokenFrom(@NonNull final QueryContext context, @NonNull final ContractID contractId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    protected Schedule scheduleFrom(@NonNull final QueryContext context, @NonNull final ContractID contractId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
