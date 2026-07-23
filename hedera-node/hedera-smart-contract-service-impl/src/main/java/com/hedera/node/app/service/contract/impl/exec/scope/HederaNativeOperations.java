// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.scope;

import static com.hedera.node.app.spi.key.KeyVerifier.NO_AUTHORIZING_KEYS;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.ContractID;
import com.hedera.hapi.node.base.Key;
import com.hedera.hapi.node.base.NftID;
import com.hedera.hapi.node.base.ResponseCodeEnum;
import com.hedera.hapi.node.base.ScheduleID;
import com.hedera.hapi.node.base.TokenID;
import com.hedera.hapi.node.base.TransactionID;
import com.hedera.hapi.node.state.schedule.Schedule;
import com.hedera.hapi.node.state.token.Account;
import com.hedera.hapi.node.state.token.Nft;
import com.hedera.hapi.node.state.token.Token;
import com.hedera.hapi.node.state.token.TokenRelation;
import com.hedera.hapi.node.token.CryptoTransferTransactionBody;
import com.hedera.node.app.service.contract.impl.state.DispatchingEvmFrameState;
import com.hedera.node.app.service.contract.impl.state.WritableEvmHookStore;
import com.hedera.node.app.service.entityid.EntityIdFactory;
import com.hedera.node.app.service.schedule.ReadableScheduleStore;
import com.hedera.node.app.service.token.ReadableAccountStore;
import com.hedera.node.app.service.token.ReadableNftStore;
import com.hedera.node.app.service.token.ReadableTokenRelationStore;
import com.hedera.node.app.service.token.ReadableTokenStore;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.swirlds.config.api.Configuration;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.SortedSet;
import org.hyperledger.besu.evm.frame.MessageFrame;

/**
 * Provides Hedera operations using PBJ types to allow a {@link DispatchingEvmFrameState} to access and change
 * the state of the world (including all changes up to and including the current frame).
 */
public interface HederaNativeOperations {

    long MISSING_ENTITY_NUMBER = -1L;

    long NON_CANONICAL_REFERENCE_NUMBER = -2L;

    /**
     * Returns the {@link ReadableTokenStore} for this {@link HederaNativeOperations}.
     *
     * @return the {@link ReadableTokenStore}
     */
    @NonNull
    ReadableNftStore readableNftStore();

    /**
     * Returns the {@link ReadableTokenRelationStore} for this {@link HederaNativeOperations}.
     *
     * @return the {@link ReadableTokenRelationStore}
     */
    @NonNull
    ReadableTokenRelationStore readableTokenRelationStore();

    /**
     * Returns the {@link ReadableTokenStore} for this {@link HederaNativeOperations}.
     *
     * @return the {@link ReadableTokenStore}
     */
    @NonNull
    ReadableTokenStore readableTokenStore();

    /**
     * Returns the {@link ReadableAccountStore} for this {@link HederaNativeOperations}.
     *
     * @return the {@link ReadableAccountStore}
     */
    @NonNull
    ReadableAccountStore readableAccountStore();

    /**
     * Returns the {@link ReadableScheduleStore} for this {@link HederaNativeOperations}.
     *
     * @return the {@link ReadableScheduleStore}
     */
    @NonNull
    ReadableScheduleStore readableScheduleStore();

    /**
     * Returns the {@link WritableEvmHookStore} for this {@link HederaNativeOperations}.
     *
     * @return the {@link WritableEvmHookStore}
     */
    @NonNull
    WritableEvmHookStore writableEvmHookStore();

    @Nullable
    default Account getAccount(final ContractID contractID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    default Account getAccount(final AccountID accountID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    default Key getAccountKey(@NonNull final AccountID accountId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    default Token getToken(@NonNull final TokenID tokenID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    default TokenRelation getTokenRelation(@NonNull final AccountID accountID, @NonNull final TokenID tokenID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    default Nft getNft(@NonNull final TokenID tokenID, final long serialNo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    default Schedule getSchedule(@NonNull final ScheduleID scheduleID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default long resolveAlias(long shard, long realm, @NonNull final Bytes evmAddress) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Assigns the given {@code nonce} to the given {@code contractNumber}.
     *
     * @param contractNumber the contract number
     * @param nonce          the new nonce
     * @throws IllegalArgumentException if there is no valid contract with the given {@code contractNumber}
     */
    void setNonce(long contractNumber, final long nonce);

    /**
     * Creates a new hollow account with the given EVM address. The implementation of this call should
     * consume a new entity number for the created new account.
     * <p>
     * If this fails due to some non-EVM resource constraint (for example, insufficient preceding child
     * records), returns the corresponding failure code, and {@link ResponseCodeEnum#OK} otherwise.
     *
     * @param evmAddress the EVM address of the new hollow account
     * @return the result of the creation
     */
    ResponseCodeEnum createHollowAccount(@NonNull Bytes evmAddress);

    /**
     * Finalizes an existing hollow account with the given address as a contract by setting
     * {@code isContract=true}, {@code key=Key{contractID=...}}, and {@code nonce=1}.
     *
     * @param evmAddress the EVM address of the hollow account to finalize as a contract
     */
    void finalizeHollowAccountAsContract(@NonNull Bytes evmAddress);

    /**
     * @param expiry the consensus second at which the call is to be scheduled
     * @param gasLimit the gas limit for the contract call
     * @param payerId the ID of the account that will pay for the contract call
     */
    boolean canScheduleContractCall(long expiry, long gasLimit, @NonNull AccountID payerId);

    /**
     * Transfers value from one account or contract to another without creating a record in this {@link HandleHederaOperations},
     * performing signature verification for a receiver with {@code receiverSigRequired=true} by giving priority
     * to the included {@code VerificationStrategy}.
     *
     * @param amount           the amount to transfer
     * @param fromEntityId the id of the entity to transfer from
     * @param toEntityId   the id of the entity to transfer to
     * @param strategy         the {@link VerificationStrategy} to use
     * @return the result of the transfer attempt
     */
    ResponseCodeEnum transferWithReceiverSigCheck(long amount, AccountID fromEntityId, AccountID toEntityId, @NonNull VerificationStrategy strategy);

    /**
     * Tracks the self-destruction of a contract and the beneficiary that should receive any staking awards otherwise
     * earned by the deleted contract.
     *
     * @param deletedId the number of the deleted contract
     * @param beneficiaryId the number of the beneficiary
     * @param frame the frame in which to track the self-destruct
     */
    void trackSelfDestructBeneficiary(AccountID deletedId, AccountID beneficiaryId, @NonNull MessageFrame frame);

    /**
     * Checks if the given transfer operation uses custom fees.
     *
     * @param op the transfer operation check
     * @return true if the given transaction body has custom fees, false otherwise
     */
    boolean checkForCustomFees(@NonNull CryptoTransferTransactionBody op);

    default SortedSet<Key> authorizingSimpleKeys() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the {@link TransactionID} for the top level transaction.
     * @return the transaction ID
     */
    TransactionID getTransactionID();

    /**
     * Returns the {@link EntityIdFactory}
     * @return the {@link EntityIdFactory}
     */
    EntityIdFactory entityIdFactory();

    /**
     * Returns the {@link Configuration} for this node.
     * @return the {@link Configuration}
     */
    Configuration configuration();
}
