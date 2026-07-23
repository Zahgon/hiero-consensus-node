// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.hevm;

import com.hedera.node.app.service.contract.impl.bonneville.BonnevilleEVM;
import com.hedera.node.app.service.contract.impl.bonneville.SB;
import com.hedera.node.app.service.contract.impl.exec.ActionSidecarContentTracer;
import com.hedera.node.app.service.contract.impl.exec.utils.FrameUtils;
import com.hedera.node.app.service.contract.impl.exec.utils.OpsDurationCounter;
import com.hedera.node.app.service.contract.impl.utils.TODO;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.util.Optional;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.tuweni.bytes.Bytes;
import org.hyperledger.besu.evm.EvmSpecVersion;
import org.hyperledger.besu.evm.frame.ExceptionalHaltReason;
import org.hyperledger.besu.evm.frame.MessageFrame;
import org.hyperledger.besu.evm.frame.MessageFrame.State;
import org.hyperledger.besu.evm.gascalculator.GasCalculator;
import org.hyperledger.besu.evm.internal.EvmConfiguration;
import org.hyperledger.besu.evm.internal.OverflowException;
import org.hyperledger.besu.evm.internal.UnderflowException;
import org.hyperledger.besu.evm.operation.AddModOperation;
import org.hyperledger.besu.evm.operation.AddOperation;
import org.hyperledger.besu.evm.operation.AndOperation;
import org.hyperledger.besu.evm.operation.ByteOperation;
import org.hyperledger.besu.evm.operation.DivOperation;
import org.hyperledger.besu.evm.operation.DupOperation;
import org.hyperledger.besu.evm.operation.ExpOperation;
import org.hyperledger.besu.evm.operation.GtOperation;
import org.hyperledger.besu.evm.operation.InvalidOperation;
import org.hyperledger.besu.evm.operation.IsZeroOperation;
import org.hyperledger.besu.evm.operation.JumpDestOperation;
import org.hyperledger.besu.evm.operation.JumpOperation;
import org.hyperledger.besu.evm.operation.JumpiOperation;
import org.hyperledger.besu.evm.operation.LtOperation;
import org.hyperledger.besu.evm.operation.ModOperation;
import org.hyperledger.besu.evm.operation.MulModOperation;
import org.hyperledger.besu.evm.operation.MulOperation;
import org.hyperledger.besu.evm.operation.NotOperation;
import org.hyperledger.besu.evm.operation.Operation;
import org.hyperledger.besu.evm.operation.OperationRegistry;
import org.hyperledger.besu.evm.operation.OrOperation;
import org.hyperledger.besu.evm.operation.PopOperation;
import org.hyperledger.besu.evm.operation.Push0Operation;
import org.hyperledger.besu.evm.operation.PushOperation;
import org.hyperledger.besu.evm.operation.SDivOperation;
import org.hyperledger.besu.evm.operation.SGtOperation;
import org.hyperledger.besu.evm.operation.SLtOperation;
import org.hyperledger.besu.evm.operation.SModOperation;
import org.hyperledger.besu.evm.operation.SignExtendOperation;
import org.hyperledger.besu.evm.operation.StopOperation;
import org.hyperledger.besu.evm.operation.SubOperation;
import org.hyperledger.besu.evm.operation.SwapOperation;
import org.hyperledger.besu.evm.operation.VirtualOperation;
import org.hyperledger.besu.evm.operation.XorOperation;
import org.hyperledger.besu.evm.tracing.OperationTracer;

/**
 * Adds support for calculating an alternate ops gas schedule tracking.
 */
public class HederaEVM extends HEVM {

    private static final Logger LOG = LogManager.getLogger(HederaEVM.class);

    private final OperationRegistry operations;

    private final GasCalculator gasCalculator;

    private final Operation endOfScriptStop;

    private final EvmSpecVersion evmSpecVersion;

    // Optimized operation flags
    private final boolean enableShanghai;

    // new SB(); // For bytecode-by-bytecode tracing
    private final SB _trace = null;

    private final PrintStream _stdOut = _trace == null ? null : new PrintStream(new FileOutputStream(FileDescriptor.out));

    /**
     * Instantiates a new Evm.
     *
     * @param operations       the operations
     * @param gasCalculator    the gas calculator
     * @param evmConfiguration the evm configuration
     * @param evmSpecVersion   the evm spec version
     */
    public HederaEVM(@NonNull final OperationRegistry operations, @NonNull final GasCalculator gasCalculator, @NonNull final EvmConfiguration evmConfiguration, @NonNull final EvmSpecVersion evmSpecVersion) {
        super(operations, gasCalculator, evmConfiguration, evmSpecVersion);
        this.operations = operations;
        this.gasCalculator = gasCalculator;
        this.endOfScriptStop = new VirtualOperation(new StopOperation(gasCalculator));
        this.evmSpecVersion = evmSpecVersion;
        enableShanghai = EvmSpecVersion.SHANGHAI.ordinal() <= evmSpecVersion.ordinal();
    }

    @Override
    @SuppressWarnings({ "java:S3776", "java:S1479" })
    public void runToHalt(MessageFrame frame, OperationTracer tracing) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // spotless:off
    private void preTrace(MessageFrame frame, int pc, int op) {
        if (_trace != null)
            _trace.p("0x").hex2(pc).p(" ").p(BonnevilleEVM.OPNAME(op)).p(" ").hex4((int) frame.getRemainingGas()).p(" ").hex2(frame.stackSize()).p(" -> ");
    }

    private void postTrace(MessageFrame frame) {
        _trace.hex2(frame.stackSize());
        // Dump TOS
        if (frame.stackSize() > 0) {
            _trace.p(" 0x");
            Bytes bs = frame.getStackItem(0);
            int len = bs.size();
            for (int i = 0; i < 32 - len; i++) _trace.hex1(0);
            for (int i = 0; i < len; i++) _trace.hex1(bs.get(i));
        }
    }

    private static String contractStr(int opcode) {
        return opcode == 0xF0 ? "CREATE" : opcode == 0xF1 ? "CUSTCALL" : opcode == 0xF4 ? "DELEGATE" : opcode == 0xF5 ? "CREATE2" : opcode == 0xFA ? "STATIC" : null;
    }
    // spotless:on
}
