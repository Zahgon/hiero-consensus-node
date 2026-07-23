// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.state;

import com.hedera.hapi.node.base.AccountID;
import com.hedera.node.app.service.contract.ContractService;
import com.hedera.node.app.service.contract.impl.exec.scope.HandleHederaNativeOperations;
import com.hedera.node.app.service.contract.impl.exec.scope.VerificationStrategy;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Map;
import java.util.NavigableMap;
import org.apache.tuweni.bytes.Bytes32;
import org.apache.tuweni.units.bigints.UInt256;
import org.hyperledger.besu.datatypes.Hash;
import org.hyperledger.besu.datatypes.Wei;
import org.hyperledger.besu.evm.account.Account;
import org.hyperledger.besu.evm.account.AccountStorageEntry;
import org.hyperledger.besu.evm.account.MutableAccount;

/**
 * Provides implementation support for Hedera accounts by overriding the unsupported Besu API methods
 * to throw {@link UnsupportedOperationException}. These methods are,
 * <ul>
 *     <li>{@link Account#getAddressHash()} - We don't store accounts in state by hash.</li>
 *     <li>{@link Account#storageEntriesFrom(Bytes32, int)}} - As above.</li>
 *     <li>{@link MutableAccount#setBalance(Wei)} - Message call processors should dispatch value transfers.</li>
 *     <li>{@link MutableAccount#clearStorage()} - A re-used {@code CREATE2} address will be a different account.</li>
 *     <li>{@link MutableAccount#getUpdatedStorage()} - The {@link EvmFrameState} manages transaction boundaries.</li>
 *  </ul>
 */
public abstract class AbstractMutableEvmAccount implements HederaEvmAccount {

    @Override
    public Hash getAddressHash() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NavigableMap<Bytes32, AccountStorageEntry> storageEntriesFrom(Bytes32 startKeyHash, int limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setBalance(@NonNull final Wei value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void clearStorage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<UInt256, UInt256> getUpdatedStorage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getCodeSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public com.hedera.pbj.runtime.io.buffer.Bytes getCodePBJ() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
