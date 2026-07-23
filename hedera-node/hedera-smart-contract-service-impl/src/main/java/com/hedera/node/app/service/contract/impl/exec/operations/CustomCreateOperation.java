// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.operations;

import static com.hedera.node.app.service.contract.impl.exec.operations.CustomizedOpcodes.CREATE;
import static java.util.Objects.requireNonNull;
import static org.hyperledger.besu.evm.code.CodeV0.EMPTY_CODE;
import com.hedera.node.app.service.contract.impl.state.ProxyWorldUpdater;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.function.Supplier;
import org.hyperledger.besu.datatypes.Address;
import org.hyperledger.besu.evm.code.CodeFactory;
import org.hyperledger.besu.evm.frame.MessageFrame;
import org.hyperledger.besu.evm.gascalculator.GasCalculator;
import org.hyperledger.besu.evm.operation.CreateOperation;

/**
 * A Hedera customization of the Besu {@link org.hyperledger.besu.evm.operation.CreateOperation}.
 */
public class CustomCreateOperation extends AbstractCustomCreateOperation {

    /**
     * Constructor for custom create operations.
     * @param gasCalculator the gas calculator to use
     */
    public CustomCreateOperation(@NonNull final GasCalculator gasCalculator, @NonNull final CodeFactory codeFactory) {
        super(CREATE.opcode(), "ħCREATE", 3, 1, gasCalculator, codeFactory);
    }

    @Override
    protected boolean isEnabled(@NonNull final MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void onSuccess(@NonNull final MessageFrame frame, @NonNull final Address createdAddress) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected long cost(@NonNull final MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    protected Address setupPendingCreation(@NonNull final MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
