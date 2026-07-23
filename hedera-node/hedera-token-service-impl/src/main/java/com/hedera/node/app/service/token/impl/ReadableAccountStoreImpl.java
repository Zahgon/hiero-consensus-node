// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.token.impl;

import static com.hedera.hapi.node.base.AccountID.AccountOneOfType.ACCOUNT_NUM;
import static com.hedera.node.app.service.token.AliasUtils.asKeyFromAliasOrElse;
import static com.hedera.node.app.service.token.AliasUtils.extractEvmAddress;
import static com.hedera.node.app.service.token.AliasUtils.extractIdFromAddressAlias;
import static com.hedera.node.app.service.token.AliasUtils.isEntityNumAlias;
import static com.hedera.node.app.service.token.impl.schemas.V0490TokenSchema.ACCOUNTS_STATE_ID;
import static com.hedera.node.app.service.token.impl.schemas.V0490TokenSchema.ALIASES_STATE_ID;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.state.primitives.ProtoBytes;
import com.hedera.hapi.node.state.token.Account;
import com.hedera.node.app.hapi.utils.EntityType;
import com.hedera.node.app.service.entityid.ReadableEntityCounters;
import com.hedera.node.app.service.token.ReadableAccountStore;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.swirlds.state.spi.ReadableKVState;
import com.swirlds.state.spi.ReadableStates;
import com.swirlds.state.spi.WritableKVState;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.Optional;

/**
 * Default implementation of {@link ReadableAccountStore}.
 */
public class ReadableAccountStoreImpl implements ReadableAccountStore {

    /**
     * The underlying data storage class that holds the account data.
     */
    private final ReadableKVState<AccountID, Account> accountState;

    /**
     * The underlying data storage class that holds the aliases data built from the state. An alias can only be defined
     * at the time an account (or contract account) is created, and cannot be changed (except when the contract or
     * account is deleted, we could remove it then).
     *
     * <p>An alias may either be:
     * <ul>
     *     <li>A "long-zero" address (sometimes called a "mirror" address). This form takes the [shard].[realm].[num]
     *     and converts it into a single 20-byte long address. It is called "long-zero" because in the default network
     *     where shard and realm are both 0, it looks like a lot of zeros followed by a few bytes of info. Long zero
     *     aliases are not "real", they are not stored in this map, and they are not stored on accounts. They are
     *     computed directly from the account ID.</li>
     *     <li>An EVM address. This is always 20 bytes long. It could be used by accounts or contracts. It can be
     *     specified as part of hollow-account creation or as part of a normal crypto-create transaction.</li>
     *     <li>A protobuf-encoded key. The key can either be an ECDSA SECP256K1 key, or an ED25519 key (or in the future
     *     we may support other types of keys). If, and only if, it is an ECDSA SECP256K1 key, we can extract an EVM
     *     address from the key. Users can refer to their account using either the protobuf-encoded key alias, or
     *     the corresponding EVM address in this one case.</li>
     * </ul>
     *
     * <p>This alias map contains no mappings from long-zero to account ID. Since we can compute the account ID from a
     * long-zero address, we don't need to store it in this map. If we did store it in this map, we would have an entry
     * for every account, NFT, and other entity, which seems utterly wasteful.
     *
     * <p>This alias map will contain a mapping from EVM address to corresponding Account ID, whether the EVM address
     * was the alias on the account, or was derived from an ECDSA SECP256K1 protobuf encoded key alias on the account.
     *
     * <p>This alias map will also contain the raw protobuf-encoded key alias, regardless of what type of
     * protobuf-encoded key was used (ED25519 or ECDSA SECP256K1).
     */
    private final ReadableKVState<ProtoBytes, AccountID> aliases;

    private final ReadableEntityCounters entityCounters;

    /**
     * Create a new {@link ReadableAccountStoreImpl} instance.
     *
     * @param states The state to use.
     */
    public ReadableAccountStoreImpl(@NonNull final ReadableStates states, ReadableEntityCounters entityCounters) {
        this.accountState = states.get(ACCOUNTS_STATE_ID);
        this.aliases = states.get(ALIASES_STATE_ID);
        this.entityCounters = requireNonNull(entityCounters);
    }

    protected <T extends ReadableKVState<AccountID, Account>> T accountState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected <T extends ReadableKVState<ProtoBytes, AccountID>> T aliases() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public Account getAccountById(@NonNull final AccountID accountID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public AccountID getAccountIDByAlias(final long shardNum, final long realmNum, @NonNull final Bytes alias) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean containsAlias(final long shardNum, final long realmNum, @NonNull Bytes alias) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean contains(@NonNull final AccountID accountID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /* Helper methods */
    @Nullable
    protected Account getAccountLeaf(@NonNull final AccountID id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public Account getAliasedAccountById(@NonNull final AccountID accountID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    protected Account getAliasedAccountLeaf(@NonNull final AccountID id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getNumberOfAccounts() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long sizeOfAliasesState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    protected AccountID lookupAliasedAccountId(@NonNull final AccountID id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    private AccountID lookupAlias(final long shardNum, long realmNum, final Bytes alias) {
        // An alias may either be long-zero (in which case it isn't in our alias map), or it may be
        // any other form of valid alias (in which case it will be in the map). So we do a quick check
        // first to see if it is a valid long zero, and if not, then we look it up in the map.
        if (isEntityNumAlias(alias)) {
            return AccountID.newBuilder().shardNum(shardNum).realmNum(realmNum).accountNum(extractIdFromAddressAlias(alias)).build();
        }
        // Since it wasn't long-zero, we will just look up in the aliases map. It may be an EVM address alias,
        // in which case it is in the map, or it may be a protobuf-encoded key alias, in which case it *may*
        // also be in the map. When someone gives us a protobuf-encoded ECDSA key, we store both the alias to
        // the ECDSA key *and* the EVM address in the alias map. But if somebody only gives us the EVM address,
        // we cannot compute the ECDSA key from it, so we only store the EVM address in the alias map. So if we
        // do this look up and cannot find the answer, then we have to check if the key is an ECDSA key, and
        // if it is, we have to compute the EVM address from it, and then look up the EVM address in the map.
        final var found = aliases.get(new ProtoBytes(alias));
        if (found != null)
            return found;
        return aliases.get(new ProtoBytes(extractEvmAddress(asKeyFromAliasOrElse(alias, null))));
    }

    public long sizeOfAccountState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void warm(@NonNull final AccountID accountID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
