// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.operations;

import static com.hedera.node.app.service.contract.impl.exec.failure.CustomExceptionalHaltReason.CONTRACT_IS_TREASURY;
import static com.hedera.node.app.service.contract.impl.exec.failure.CustomExceptionalHaltReason.CONTRACT_STILL_OWNS_NFTS;
import static com.hedera.node.app.service.contract.impl.exec.failure.CustomExceptionalHaltReason.INVALID_SOLIDITY_ADDRESS;
import static com.hedera.node.app.service.contract.impl.exec.operations.CustomizedOpcodes.SELFDESTRUCT;
import static com.hedera.node.app.service.contract.impl.exec.systemcontracts.HtsSystemContract.HTS_HOOKS_CONTRACT_ADDRESS;
import static com.hedera.node.app.service.contract.impl.exec.utils.FrameUtils.isDelegateCall;
import static java.util.Objects.requireNonNull;
import static org.hyperledger.besu.evm.frame.ExceptionalHaltReason.ILLEGAL_STATE_CHANGE;
import static org.hyperledger.besu.evm.frame.ExceptionalHaltReason.INSUFFICIENT_GAS;
import com.hedera.node.app.service.contract.impl.exec.AddressChecks;
import com.hedera.node.app.service.contract.impl.exec.utils.FrameUtils;
import com.hedera.node.app.service.contract.impl.exec.utils.InvalidAddressContext;
import com.hedera.node.app.service.contract.impl.state.AbstractProxyEvmAccount;
import com.hedera.node.app.service.contract.impl.state.ProxyWorldUpdater;
import com.hedera.node.app.service.contract.impl.state.ScheduleEvmAccount;
import com.hedera.node.app.service.contract.impl.state.TokenEvmAccount;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.Optional;
import java.util.stream.Stream;
import org.hyperledger.besu.datatypes.Address;
import org.hyperledger.besu.datatypes.Wei;
import org.hyperledger.besu.evm.EVM;
import org.hyperledger.besu.evm.account.Account;
import org.hyperledger.besu.evm.account.MutableAccount;
import org.hyperledger.besu.evm.frame.ExceptionalHaltReason;
import org.hyperledger.besu.evm.frame.MessageFrame;
import org.hyperledger.besu.evm.frame.MessageFrame.State;
import org.hyperledger.besu.evm.gascalculator.GasCalculator;
import org.hyperledger.besu.evm.internal.UnderflowException;
import org.hyperledger.besu.evm.internal.Words;
import org.hyperledger.besu.evm.operation.AbstractOperation;
import org.hyperledger.besu.evm.operation.SelfDestructOperation;

/**
 * Hedera {@link SelfDestructOperation} that checks whether there is a Hedera-specific reason to halt
 * execution before proceeding with a self-destruct that uses
 * {@link ProxyWorldUpdater#tryTransfer(Address, Address, long, boolean)}.
 * instead of direct {@link MutableAccount#setBalance(Wei)} calls to
 * ensure Hedera signing requirements are enforced.
 */
public class CustomSelfDestructOperation extends AbstractOperation {

    private static final OperationResult UNDERFLOW_RESPONSE = new OperationResult(0, ExceptionalHaltReason.INSUFFICIENT_STACK_ITEMS);

    /**
     * EIP-6780 changed SELFDESTRUCT semantics so that it always sweeps, but only deletes the
     * contract if the contract was created in the same transaction.
     */
    public enum UseEIP6780Semantics {

        /**
         * Use EIP-6780 behaviour
         */
        NO,
        /**
         * Do not use EIP-6780 behaviour
         */
        YES
    }

    private final UseEIP6780Semantics eip6780Semantics;

    private final AddressChecks addressChecks;

    /**
     * Constructor
     * @param gasCalculator the gas calculator to be used
     * @param addressChecks checks against addresses reserved for Hedera
     * @param eip6780Semantics whether to use EIP-6780 behaviour
     */
    public CustomSelfDestructOperation(@NonNull final GasCalculator gasCalculator, @NonNull final AddressChecks addressChecks, final UseEIP6780Semantics eip6780Semantics) {
        super(SELFDESTRUCT.opcode(), "SELFDESTRUCT", 1, 0, gasCalculator);
        this.eip6780Semantics = eip6780Semantics;
        this.addressChecks = addressChecks;
    }

    @Override
    public OperationResult execute(@NonNull final MessageFrame frame, @NonNull final EVM evm) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Bonneville entry point, with stack access done outside the "execute".
    public OperationResult execute(@NonNull MessageFrame frame, Address beneficiaryAddress) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    protected Optional<ExceptionalHaltReason> validateHederaRestrictionsOnBeneficiary(@NonNull final Address deleted, @NonNull final Address beneficiary, @NonNull final MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    protected Optional<ExceptionalHaltReason> validateHederaRestrictionsOnContract(@NonNull final Address deleted, @NonNull final Address beneficiary, @NonNull final MessageFrame frame, final boolean contractIsToBeDeleted) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    private OperationResult resultFor(final long cost, @Nullable final ExceptionalHaltReason reason) {
        return new OperationResult(cost, reason);
    }

    private long getSelfDestructGas(@Nullable final Account beneficiary, @NonNull final Wei inheritance) {
        return gasCalculator().selfDestructOperationGasCost(beneficiary, inheritance);
    }
}
