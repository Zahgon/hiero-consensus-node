// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.scope;

import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_SIGNATURE;
import static com.hedera.hapi.node.base.ResponseCodeEnum.OK;
import static com.hedera.node.app.service.contract.impl.exec.utils.FrameUtils.selfDestructBeneficiariesFor;
import static com.hedera.node.app.service.contract.impl.utils.SynthTxnUtils.synthHollowAccountCreation;
import static com.hedera.node.app.spi.fees.NoopFeeCharging.DISPATCH_ONLY_NOOP_FEE_CHARGING;
import static com.hedera.node.app.spi.workflows.DispatchOptions.setupDispatch;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.Key;
import com.hedera.hapi.node.base.ResponseCodeEnum;
import com.hedera.hapi.node.base.TransactionID;
import com.hedera.hapi.node.token.CryptoTransferTransactionBody;
import com.hedera.hapi.node.transaction.TransactionBody;
import com.hedera.node.app.service.contract.impl.annotations.TransactionScope;
import com.hedera.node.app.service.contract.impl.state.WritableEvmHookStore;
import com.hedera.node.app.service.entityid.EntityIdFactory;
import com.hedera.node.app.service.schedule.ReadableScheduleStore;
import com.hedera.node.app.service.schedule.ScheduleServiceApi;
import com.hedera.node.app.service.token.ReadableAccountStore;
import com.hedera.node.app.service.token.ReadableNftStore;
import com.hedera.node.app.service.token.ReadableTokenRelationStore;
import com.hedera.node.app.service.token.ReadableTokenStore;
import com.hedera.node.app.service.token.api.TokenServiceApi;
import com.hedera.node.app.service.token.records.CryptoCreateStreamBuilder;
import com.hedera.node.app.spi.workflows.HandleContext;
import com.hedera.node.app.spi.workflows.HandleException;
import com.hedera.node.config.data.EntitiesConfig;
import com.hedera.node.config.data.HederaConfig;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.swirlds.config.api.Configuration;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.SortedSet;
import javax.inject.Inject;
import org.hyperledger.besu.evm.frame.MessageFrame;

/**
 * A fully-mutable {@link HederaNativeOperations} implemented with a {@link HandleContext}.
 */
@TransactionScope
public class HandleHederaNativeOperations implements HederaNativeOperations {

    private final HandleContext context;

    @Nullable
    private final Key maybeEthSenderKey;

    private final EntityIdFactory entityIdFactory;

    @Inject
    public HandleHederaNativeOperations(@NonNull final HandleContext context, @Nullable final Key maybeEthSenderKey, @NonNull final EntityIdFactory entityIdFactory) {
        this.context = requireNonNull(context);
        this.maybeEthSenderKey = maybeEthSenderKey;
        this.entityIdFactory = requireNonNull(entityIdFactory);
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

    @NonNull
    public WritableEvmHookStore writableEvmHookStore() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setNonce(final long contractNumber, final long nonce) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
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
    @NonNull
    public ResponseCodeEnum transferWithReceiverSigCheck(final long amount, final AccountID fromEntityId, final AccountID toEntityId, @NonNull final VerificationStrategy strategy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void trackSelfDestructBeneficiary(final AccountID deletedId, final AccountID beneficiaryId, @NonNull final MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean checkForCustomFees(@NonNull final CryptoTransferTransactionBody op) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public SortedSet<Key> authorizingSimpleKeys() {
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
