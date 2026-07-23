// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.systemcontracts.common;

import static java.util.Objects.requireNonNull;
import com.esaulpaugh.headlong.abi.Function;
import com.esaulpaugh.headlong.abi.Tuple;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.ContractID;
import com.hedera.node.app.service.contract.impl.exec.gas.SystemContractGasCalculator;
import com.hedera.node.app.service.contract.impl.exec.scope.HederaNativeOperations;
import com.hedera.node.app.service.contract.impl.exec.scope.VerificationStrategy;
import com.hedera.node.app.service.contract.impl.exec.systemcontracts.hts.AddressIdConverter;
import com.hedera.node.app.service.contract.impl.exec.utils.SystemContractMethod;
import com.hedera.node.app.service.contract.impl.exec.utils.SystemContractMethod.SystemContract;
import com.hedera.node.app.service.contract.impl.exec.utils.SystemContractMethodRegistry;
import com.hedera.node.app.service.contract.impl.hevm.HederaWorldUpdater;
import com.swirlds.config.api.Configuration;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.nio.BufferUnderflowException;
import java.util.Arrays;
import java.util.Optional;
import org.apache.tuweni.bytes.Bytes;
import org.hyperledger.besu.datatypes.Address;

/**
 * Base class for HTS and HAS system contract call attempts.
 * @param <T> the type of the abstract call attempt
 */
public abstract class AbstractCallAttempt<T extends AbstractCallAttempt<T>> {

    protected final CallAttemptOptions<T> options;

    // The id of the sender in the EVM frame
    protected final AccountID senderId;

    protected final Bytes input;

    protected final byte[] selector;

    // If non-null, the address of a non-contract entity (e.g., account or token) whose
    // "bytecode" redirects all calls to a system contract address, and was determined
    // to be the redirecting entity for this call attempt
    @Nullable
    protected final Address redirectAddress;

    /**
     * @param input the input in bytes
     * @param options the AbstractCallAttempt parameters and options
     * @param redirectFunction the redirect function
     */
    public AbstractCallAttempt(// we are keeping the 'input' out of the 'options' for not duplicate and keep close to related params
    @NonNull final Bytes input, @NonNull final CallAttemptOptions<T> options, @NonNull final Function redirectFunction) {
        requireNonNull(input);
        requireNonNull(redirectFunction);
        this.options = requireNonNull(options);
        this.senderId = options.addressIdConverter().convertSender(options.senderAddress());
        if (isRedirectSelector(redirectFunction.selector(), input.toArrayUnsafe())) {
            Tuple abiCall = null;
            try {
                // First try to decode the redirect with standard ABI encoding using a 32-byte address
                abiCall = redirectFunction.decodeCall(input.toArrayUnsafe());
            } catch (IllegalArgumentException | BufferUnderflowException | IndexOutOfBoundsException ignore) {
                // Otherwise use the "packed" encoding with a 20-byte address
            }
            if (abiCall != null) {
                this.redirectAddress = Address.fromHexString(abiCall.get(0).toString());
                this.input = Bytes.wrap((byte[]) abiCall.get(1));
            } else {
                this.redirectAddress = Address.wrap(input.slice(4, 20));
                this.input = input.slice(24);
            }
        } else {
            this.redirectAddress = null;
            this.input = input;
        }
        this.selector = this.input.slice(0, 4).toArrayUnsafe();
    }

    protected abstract SystemContract systemContractKind();

    protected abstract T self();

    @NonNull
    public VerificationStrategy defaultVerificationStrategy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public HederaWorldUpdater.Enhancement enhancement() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public SystemContractGasCalculator systemContractGasCalculator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public HederaNativeOperations nativeOperations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public Call asExecutableCall() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public AccountID senderId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Address senderAddress() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AddressIdConverter addressIdConverter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Configuration configuration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte[] selector() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Bytes input() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte[] inputBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isStaticCall() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isRedirect() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSelector(@NonNull final Function... functions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSelector(@NonNull final SystemContractMethod... methods) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Optional<SystemContractMethod> isMethod(@NonNull final SystemContractMethod... methods) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSelectorIfConfigEnabled(final boolean configEnabled, @NonNull final SystemContractMethod... methods) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns whether this call attempt is a selector for any of the given functions.
     * @param functionSelector bytes of the function selector
     * @param input input bytes
     * @return true if the function selector at the start of the input bytes
     */
    private boolean isRedirectSelector(@NonNull final byte[] functionSelector, @NonNull final byte[] input) {
        return Arrays.equals(input, 0, functionSelector.length, functionSelector, 0, functionSelector.length);
    }

    public boolean isOnlyDelegatableContractKeysActive() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SystemContractMethodRegistry getSystemContractMethodRegistry() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ContractID systemContractID() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
