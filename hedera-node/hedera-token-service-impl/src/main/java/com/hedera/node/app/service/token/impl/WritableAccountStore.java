// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.token.impl;

import static com.hedera.hapi.node.base.AccountID.AccountOneOfType.ACCOUNT_NUM;
import static com.hedera.node.app.service.token.AliasUtils.asKeyFromAlias;
import static com.hedera.node.app.service.token.AliasUtils.extractEvmAddress;
import static com.hedera.node.app.service.token.AliasUtils.isAlias;
import static com.hedera.node.app.service.token.AliasUtils.isOfEvmAddressSize;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.ContractID;
import com.hedera.hapi.node.contract.ContractNonceInfo;
import com.hedera.hapi.node.state.primitives.ProtoBytes;
import com.hedera.hapi.node.state.token.Account;
import com.hedera.node.app.hapi.utils.EntityType;
import com.hedera.node.app.service.entityid.WritableEntityCounters;
import com.hedera.node.app.service.token.api.ContractChangeSummary;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.swirlds.state.spi.WritableKVState;
import com.swirlds.state.spi.WritableStates;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/**
 * Provides write methods for modifying underlying data storage mechanisms for working with
 * accounts.
 *
 * <p>This class is not exported from the module. It is an internal implementation detail. This
 * class is not complete, it will be extended with other methods like remove, update etc.,
 */
public class WritableAccountStore extends ReadableAccountStoreImpl {

    private final WritableEntityCounters entityCounters;

    /**
     * Create a new {@link WritableAccountStore} instance.
     *
     * @param states The state to use.
     */
    public WritableAccountStore(@NonNull final WritableStates states, @NonNull final WritableEntityCounters entityCounters) {
        super(states, entityCounters);
        this.entityCounters = entityCounters;
    }

    @Override
    protected WritableKVState<AccountID, Account> accountState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected WritableKVState<ProtoBytes, AccountID> aliases() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void put(@NonNull final Account account) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void putAndIncrementCount(@NonNull final Account account) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void putAlias(@NonNull final Bytes alias, final AccountID accountId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void putAndIncrementCountAlias(@NonNull final Bytes alias, final AccountID accountId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeAlias(@NonNull final Bytes alias) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public Account get(@NonNull final AccountID accountID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public Account getOriginalValue(@NonNull final AccountID id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Set<AccountID> modifiedAccountsInState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public ContractChangeSummary summarizeContractChanges() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Set<ProtoBytes> modifiedAliasesInState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void requireNotDefault(@NonNull final AccountID accountId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void requireNotDefault(@NonNull final Bytes alias) {
        if (alias.equals(Bytes.EMPTY)) {
            throw new IllegalArgumentException("Account ID cannot be default");
        }
    }
}
