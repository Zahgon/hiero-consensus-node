// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.token;

import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.ContractID;
import com.hedera.hapi.node.state.token.Account;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;

/**
 * Provides read-only methods for interacting with the underlying data storage mechanisms for
 * working with Accounts.
 */
public interface ReadableAccountStore {

    /**
     * Fetches an {@link Account} object from state with the given {@link AccountID}. If the account could not be
     * fetched because the given account doesn't exist, returns {@code null}. It doesn't look up in alias state
     * to find the account.
     *
     * @param accountID given account id
     * @return {@link Account} object if successfully fetched or {@code null} if the account doesn't exist
     */
    @Nullable
    Account getAccountById(@NonNull AccountID accountID);

    /**
     * Fetches an {@link Account} object from state with the given {@link AccountID}. If the account could not be
     * fetched because the given account doesn't exist, returns {@code null}. It looks up in alias state
     * to find the account.
     *
     * @param accountID given account id or alias
     * @return {@link Account} object if successfully fetched or {@code null} if the account doesn't exist
     */
    @Nullable
    Account getAliasedAccountById(@NonNull AccountID accountID);

    /**
     * Fetches an {@link Account} object from state with the given alias. If the account could not be
     * fetched because the given account doesn't exist, returns {@code null}.
     *
     * @param alias    alias
     * @param shardNum the shard number
     * @param realmNum the realm number
     * @return AccountID object if successfully fetched or {@code null} if the account doesn't exist
     */
    @Nullable
    AccountID getAccountIDByAlias(final long shardNum, final long realmNum, @NonNull Bytes alias);

    /**
     * Gets whether the given alias is known to this store. It is known if it is present in the alias-to-accountID
     * map.
     * @param shardNum the shard number
     * @param realmNum the realm number
     * @param alias The alias to check.
     * @return true if the given alias has a mapping to an AccountID in this store
     */
    boolean containsAlias(final long shardNum, final long realmNum, @NonNull Bytes alias);

    /**
     * Returns true if the given account ID exists in state.
     *
     * @param accountID the ID to check
     * @return true if the account exists in state
     */
    boolean contains(@NonNull AccountID accountID);

    default boolean isMissing(@NonNull final AccountID accountID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the number of accounts in state.
     *
     * @return the number of accounts in state
     */
    long getNumberOfAccounts();

    @Nullable
    default Account getContractById(@NonNull final ContractID contractID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the number of entities in the account state.
     *
     * @return the size of the account state
     */
    long sizeOfAccountState();

    default void warm(@NonNull final AccountID accountID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
