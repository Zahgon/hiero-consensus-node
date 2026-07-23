// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.utils.contracts;

import static com.hedera.node.app.hapi.utils.MiscCryptoUtils.keccak256DigestOf;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.AccountAmount;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.ContractID;
import com.hedera.hapi.node.base.NftTransfer;
import com.hedera.hapi.node.base.TokenTransferList;
import com.hedera.hapi.node.base.TransferList;
import com.hedera.hapi.node.hooks.EvmHookMappingEntry;
import com.hedera.hapi.node.token.CryptoTransferTransactionBody;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;

public class HookUtils {

    public static Bytes minimalRepresentationOf(@NonNull final com.hedera.pbj.runtime.io.buffer.Bytes bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Bytes slotKeyOfMappingEntry(@NonNull final com.hedera.pbj.runtime.io.buffer.Bytes leftPaddedMappingSlot, @NonNull final EvmHookMappingEntry entry) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Bytes leftPad32(@NonNull final com.hedera.pbj.runtime.io.buffer.Bytes bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean hasHookExecutions(@NonNull final CryptoTransferTransactionBody op) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static AccountID asAccountId(@NonNull final ContractID contractID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
