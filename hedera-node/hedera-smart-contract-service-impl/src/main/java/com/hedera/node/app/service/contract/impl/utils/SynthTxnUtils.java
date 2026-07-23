// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.utils;

import static com.hedera.node.app.hapi.utils.keys.KeyUtils.IMMUTABILITY_SENTINEL_KEY;
import static com.hedera.node.app.hapi.utils.keys.KeyUtils.isEmpty;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.ContractID;
import com.hedera.hapi.node.base.Duration;
import com.hedera.hapi.node.base.Key;
import com.hedera.hapi.node.contract.ContractCreateTransactionBody;
import com.hedera.hapi.node.state.token.Account;
import com.hedera.hapi.node.token.CryptoCreateTransactionBody;
import com.hedera.node.app.hapi.utils.ethereum.EthTxData;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;

/**
 * Some utilities related to synthetic transaction bodies.
 */
public class SynthTxnUtils {

    public static final long THREE_MONTHS_IN_SECONDS = 7776000L;

    public static final Duration DEFAULT_AUTO_RENEW_PERIOD = Duration.newBuilder().seconds(THREE_MONTHS_IN_SECONDS).build();

    private SynthTxnUtils() {
        throw new UnsupportedOperationException("Utility Class");
    }

    public static CryptoCreateTransactionBody synthAccountCreationFromHapi(@NonNull final ContractID pendingId, @Nullable final com.hedera.pbj.runtime.io.buffer.Bytes evmAddress, @NonNull final ContractCreateTransactionBody body) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ContractCreateTransactionBody synthContractCreationFromParent(@NonNull final ContractID pendingId, @NonNull final Account parent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ContractCreateTransactionBody synthContractCreationForExternalization(@NonNull final ContractID pendingId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean hasNonDegenerateAutoRenewAccountId(@NonNull final Account account) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CryptoCreateTransactionBody synthHollowAccountCreation(@NonNull final Bytes evmAddress, final boolean unlimitedAutoAssociations) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ContractCreateTransactionBody synthEthTxCreation(final long autoRenewPeriod, @NonNull final EthTxData ethTxData) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean isSelfAdmin(@NonNull final Account parent) {
        final long adminNum = parent.keyOrThrow().contractIDOrElse(ContractID.DEFAULT).contractNumOrElse(0L);
        return parent.accountIdOrThrow().accountNumOrThrow() == adminNum;
    }
}
