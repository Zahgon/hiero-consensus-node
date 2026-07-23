// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.workflows.handle.dispatch;

import static com.hedera.hapi.node.base.ResponseCodeEnum.SUCCESS;
import static java.util.Collections.emptySet;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.AccountAmount;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.HederaFunctionality;
import com.hedera.hapi.node.base.TransferList;
import com.hedera.hapi.node.transaction.TransactionBody;
import com.hedera.node.app.service.token.impl.handlers.FinalizeRecordHandler;
import com.hedera.node.app.spi.workflows.record.StreamBuilder;
import com.hedera.node.app.workflows.handle.Dispatch;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * Finalizes the record based on the transaction category. The record
 * finalization is delegated to the parent or child record finalizer.
 */
@Singleton
public class RecordFinalizer {

    private final FinalizeRecordHandler recordFinalizer;

    /**
     * Creates a record finalizer with the given dependencies.
     *
     * @param recordFinalizer       the parent record finalizer
     */
    @Inject
    public RecordFinalizer(final FinalizeRecordHandler recordFinalizer) {
        this.recordFinalizer = recordFinalizer;
    }

    public void finalizeRecord(@NonNull final Dispatch dispatch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<AccountID> extraRewardReceivers(@Nullable final TransactionBody body, @NonNull final HederaFunctionality function, @NonNull final StreamBuilder recordBuilder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    Set<AccountID> zeroAdjustIdsFrom(@NonNull final List<AccountAmount> explicitHbarAdjustments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
