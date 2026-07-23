// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.state;

import static com.hedera.node.app.service.contract.impl.exec.systemcontracts.common.AbstractNativeSystemContract.FUNCTION_SELECTOR_LENGTH;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Set;
import org.apache.tuweni.bytes.Bytes;
import org.hyperledger.besu.datatypes.Address;
import org.hyperledger.besu.datatypes.Hash;
import org.hyperledger.besu.evm.Code;
import org.hyperledger.besu.evm.account.Account;
import org.hyperledger.besu.evm.account.MutableAccount;
import org.hyperledger.besu.evm.code.CodeFactory;

/**
 * An {@link Account} whose code proxies all calls to the {@code 0x16b} system contract, and thus can
 * never change its storage or nonce.
 *
 * <p>It also cannot have a non-zero balance, as dispatching a {@code transferValue()} with a schedule
 * address as receiver will always fail.
 *
 * <p>Despite this inherent immutability, for convenience still implements {@link MutableAccount} so
 * that instances can be used anywhere the Besu EVM needs a <i>potentially</i> mutable account.
 * Mutability should always turn out to be unnecessary in these cases, however; so the mutator methods
 * on this class do throw {@code UnsupportedOperationException} .
 */
public class ScheduleEvmAccount extends AbstractEvmEntityAccount {

    /*
     * Four byte function selectors for the functions that are eligible for proxy redirection
     * in the Hedera Schedule Service system contract
     */
    private static final Set<Integer> SCHEDULE_PROXY_FUNCTION_SELECTOR = Set.of(// deleteSchedule()
    0xc61dea85, // signSchedule()
    0x06d15889, // getScheduledTransactionInfo()
    0x88af14e3);

    public ScheduleEvmAccount(@NonNull final Address address, @NonNull final DispatchingEvmFrameState state) {
        super(address, state);
    }

    @Override
    public boolean isScheduleTxnFacade() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Bytes getCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public Code getEvmCode(@NonNull final Bytes functionSelector, @NonNull final CodeFactory codeFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Hash getCodeHash() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
