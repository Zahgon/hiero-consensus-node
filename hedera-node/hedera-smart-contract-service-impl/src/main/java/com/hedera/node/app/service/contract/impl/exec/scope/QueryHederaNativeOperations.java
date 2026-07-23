// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.scope;

import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.ResponseCodeEnum;
import com.hedera.hapi.node.base.TransactionID;
import com.hedera.hapi.node.token.CryptoTransferTransactionBody;
import com.hedera.node.app.service.contract.impl.annotations.QueryScope;
import com.hedera.node.app.service.contract.impl.state.WritableEvmHookStore;
import com.hedera.node.app.service.entityid.EntityIdFactory;
import com.hedera.node.app.service.schedule.ReadableScheduleStore;
import com.hedera.node.app.service.token.ReadableAccountStore;
import com.hedera.node.app.service.token.ReadableNftStore;
import com.hedera.node.app.service.token.ReadableTokenRelationStore;
import com.hedera.node.app.service.token.ReadableTokenStore;
import com.hedera.node.app.spi.workflows.QueryContext;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.swirlds.config.api.Configuration;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Objects;
import javax.inject.Inject;
import org.hyperledger.besu.evm.frame.MessageFrame;

/**
 * A read-only {@link HederaNativeOperations} based on a {@link QueryContext}.
 */
@QueryScope
public class QueryHederaNativeOperations implements HederaNativeOperations {

    private final QueryContext context;

    private final EntityIdFactory entityIdFactory;

    @Override
    public boolean checkForCustomFees(@NonNull final CryptoTransferTransactionBody op) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Inject
    public QueryHederaNativeOperations(@NonNull final QueryContext context, @NonNull final EntityIdFactory entityIdFactory) {
        this.context = Objects.requireNonNull(context);
        this.entityIdFactory = Objects.requireNonNull(entityIdFactory);
    }

    @Override
    @NonNull
    public ReadableNftStore readableNftStore() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public ReadableTokenRelationStore readableTokenRelationStore() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public ReadableTokenStore readableTokenStore() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public ReadableAccountStore readableAccountStore() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public ReadableScheduleStore readableScheduleStore() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public WritableEvmHookStore writableEvmHookStore() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setNonce(final long contractNumber, final long nonce) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ResponseCodeEnum createHollowAccount(@NonNull final Bytes evmAddress) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void finalizeHollowAccountAsContract(@NonNull final Bytes evmAddress) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean canScheduleContractCall(final long expiry, final long gasLimit, @NonNull final AccountID payerId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ResponseCodeEnum transferWithReceiverSigCheck(final long amount, final AccountID fromEntityId, final AccountID toEntityId, @NonNull final VerificationStrategy strategy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void trackSelfDestructBeneficiary(final AccountID deletedId, final AccountID beneficiaryId, @NonNull final MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TransactionID getTransactionID() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public EntityIdFactory entityIdFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Configuration configuration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
