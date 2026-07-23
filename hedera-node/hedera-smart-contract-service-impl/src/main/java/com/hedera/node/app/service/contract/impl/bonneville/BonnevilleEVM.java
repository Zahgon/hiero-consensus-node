// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.bonneville;

import com.hedera.node.app.service.contract.impl.exec.ActionSidecarContentTracer;
import com.hedera.node.app.service.contract.impl.exec.AddressChecks;
import com.hedera.node.app.service.contract.impl.exec.FeatureFlags;
import com.hedera.node.app.service.contract.impl.exec.processors.*;
import com.hedera.node.app.service.contract.impl.hevm.HEVM;
import com.hedera.node.app.service.contract.impl.state.ProxyWorldUpdater;
import com.hedera.node.app.service.contract.impl.utils.TODO;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.math.BigInteger;
import java.util.*;
import org.hyperledger.besu.evm.EvmSpecVersion;
import org.hyperledger.besu.evm.frame.MessageFrame;
import org.hyperledger.besu.evm.gascalculator.GasCalculator;
import org.hyperledger.besu.evm.internal.EvmConfiguration;
import org.hyperledger.besu.evm.operation.ChainIdOperation;
import org.hyperledger.besu.evm.operation.Operation;
import org.hyperledger.besu.evm.operation.OperationRegistry;
import org.hyperledger.besu.evm.tracing.OperationTracer;

// spotless:off
public class BonnevilleEVM extends HEVM {

    public static final String TOP_SEP = "======================================================================";

    final FeatureFlags _flags;

    final AddressChecks _adrChk;

    // new SB(); // For bytecode-by-bytecode tracing
    final SB _trace = null;

    final PrintStream _stdOut = _trace == null ? null : new PrintStream(new FileOutputStream(FileDescriptor.out));

    final Operation[] _operations;

    // ChainID from BESU, not *CustomChainID*
    final long _chainID;

    // A singleton BonnevilleEVM is created for all threads.  In *theory* we
    // might have more than one, specialized by e.g. flags or gasCalc.  In
    // practice, I've only ever seen one per JVM.
    // In practice, the One True Bonneville is shared by many threads.
    public BonnevilleEVM(OperationRegistry operations, GasCalculator gasCalc, EvmConfiguration evmConfiguration, EvmSpecVersion evmSpecVersion, FeatureFlags featureFlags, AddressChecks addressChecks) {
        super(operations, gasCalc, evmConfiguration, evmSpecVersion);
        _flags = featureFlags;
        _adrChk = addressChecks;
        preComputeGasTables();
        _operations = getOperationsUnsafe();
        // ChainID from BESU, if no custom op overrides
        _chainID = _operations[0x46] instanceof ChainIdOperation chain ? chain.getChainId().getLong(0) : 0;
    }

    // -----------------------------------------------------------
    // Hot-loop prechecks (stack + fixed-tier gas)
    //
    // Many opcodes have a very regular prologue:
    //   - check stack depth
    //   - charge a fixed tier gas amount
    //
    // We move that into the interpreter loop using static tables indexed by opcode.
    // Complex/dynamic ops (memory expansion, warm/cold access, EXP, LOG, CALL-family, etc.)
    // "escape" by using GAS_DYNAMIC and keep doing their own gas logic.
    final byte[] _opStackMin = new byte[256];

    final byte[] _opGas = new byte[256];

    private void preComputeGasTables() {
        // Fill in with real gas, depending on the gas calculator used
        var gasCalc = getGasCalculator();
        byte dynamic = -1;
        byte none = 0;
        byte veryLow = checkGas(gasCalc.getVeryLowTierGasCost());
        byte low = checkGas(gasCalc.getLowTierGasCost());
        byte mid = checkGas(gasCalc.getMidTierGasCost());
        byte high = checkGas(gasCalc.getHighTierGasCost());
        byte base = checkGas(gasCalc.getBaseTierGasCost());
        byte jumpDest = checkGas(gasCalc.getJumpDestOperationGasCost());
        // Default: dynamic (method will do checks)
        Arrays.fill(_opGas, dynamic);
        // --- 0x00 STOP
        _opStackMin[0x00] = 0;
        _opGas[0x00] = none;
        // --- Arithmetic / bitwise: fixed tiers, regular stack usage
        // ADD
        _opStackMin[0x01] = 2;
        // ADD
        _opGas[0x01] = veryLow;
        // MUL
        _opStackMin[0x02] = 2;
        // MUL
        _opGas[0x02] = low;
        // SUB
        _opStackMin[0x03] = 2;
        // SUB
        _opGas[0x03] = veryLow;
        // DIV
        _opStackMin[0x04] = 2;
        // DIV
        _opGas[0x04] = low;
        // SDIV
        _opStackMin[0x05] = 2;
        // SDIV
        _opGas[0x05] = low;
        // MOD
        _opStackMin[0x06] = 2;
        // MOD
        _opGas[0x06] = low;
        // SMOD
        _opStackMin[0x07] = 2;
        // SMOD
        _opGas[0x07] = low;
        // ADDMOD
        _opStackMin[0x08] = 3;
        // ADDMOD
        _opGas[0x08] = mid;
        // MULMOD
        _opStackMin[0x09] = 3;
        // MULMOD
        _opGas[0x09] = mid;
        // EXP (dynamic)
        _opStackMin[0x0A] = 2;
        // EXP (dynamic)
        _opGas[0x0A] = dynamic;
        // SIGN
        _opStackMin[0x0B] = 2;
        // SIGN
        _opGas[0x0B] = low;
        // LT
        _opStackMin[0x10] = 2;
        // LT
        _opGas[0x10] = veryLow;
        // GT
        _opStackMin[0x11] = 2;
        // GT
        _opGas[0x11] = veryLow;
        // SLT
        _opStackMin[0x12] = 2;
        // SLT
        _opGas[0x12] = veryLow;
        // SGT
        _opStackMin[0x13] = 2;
        // SGT
        _opGas[0x13] = veryLow;
        // EQ
        _opStackMin[0x14] = 2;
        // EQ
        _opGas[0x14] = veryLow;
        // ISZERO
        _opStackMin[0x15] = 1;
        // ISZERO
        _opGas[0x15] = veryLow;
        // AND
        _opStackMin[0x16] = 2;
        // AND
        _opGas[0x16] = veryLow;
        // OR
        _opStackMin[0x17] = 2;
        // OR
        _opGas[0x17] = veryLow;
        // XOR
        _opStackMin[0x18] = 2;
        // XOR
        _opGas[0x18] = veryLow;
        // NOT
        _opStackMin[0x19] = 1;
        // NOT
        _opGas[0x19] = veryLow;
        // BYTE
        _opStackMin[0x1A] = 2;
        // BYTE
        _opGas[0x1A] = veryLow;
        // SHL
        _opStackMin[0x1B] = 2;
        // SHL
        _opGas[0x1B] = veryLow;
        // SHR
        _opStackMin[0x1C] = 2;
        // SHR
        _opGas[0x1C] = veryLow;
        // SAR
        _opStackMin[0x1D] = 2;
        // SAR
        _opGas[0x1D] = veryLow;
        // --- 0x20 KECCAK256 is dynamic (memory expansion)
        _opStackMin[0x20] = 2;
        _opGas[0x20] = dynamic;
        // --- 0x30...0x4A: mostly dynamic due to warm/cold, external reads, etc.
        // ADDRESS
        _opStackMin[0x30] = 0;
        // ADDRESS
        _opGas[0x30] = base;
        // BALANCE
        _opStackMin[0x31] = 1;
        // BALANCE
        _opGas[0x31] = dynamic;
        // ORIGIN
        _opStackMin[0x32] = 0;
        // ORIGIN
        _opGas[0x32] = base;
        // CALLER
        _opStackMin[0x33] = 0;
        // CALLER
        _opGas[0x33] = base;
        // CALLVALUE
        _opStackMin[0x34] = 0;
        // CALLVALUE
        _opGas[0x34] = base;
        // CALLDATALOAD
        _opStackMin[0x35] = 1;
        // CALLDATALOAD
        _opGas[0x35] = veryLow;
        // CALLDATASIZE
        _opStackMin[0x36] = 0;
        // CALLDATASIZE
        _opGas[0x36] = base;
        // CALLDATALOAD
        _opStackMin[0x37] = 3;
        // CALLDATALOAD
        _opGas[0x37] = dynamic;
        // CODESIZE
        _opStackMin[0x38] = 0;
        // CODESIZE
        _opGas[0x38] = base;
        // CODECOPY
        _opStackMin[0x39] = 3;
        // CODECOPY
        _opGas[0x39] = dynamic;
        // EXTCODESIZE
        _opStackMin[0x3B] = 0;
        // EXTCODESIZE
        _opGas[0x3B] = dynamic;
        // GASPRICE
        _opStackMin[0x3A] = 0;
        // GASPRICE
        _opGas[0x3A] = base;
        // CUSTOMEXTCODECOPY
        _opStackMin[0x3C] = 4;
        // CUSTOMEXTCODECOPY
        _opGas[0x3C] = dynamic;
        // RETURNDATASIZSE
        _opStackMin[0x3D] = 0;
        // RETURNDATASIZSE
        _opGas[0x3D] = base;
        // RETURNDATACOPY
        _opStackMin[0x3E] = 3;
        // RETURNDATACOPY
        _opGas[0x3E] = dynamic;
        // CUSTOMEXTCODEHASH
        _opStackMin[0x3F] = 1;
        // CUSTOMEXTCODEHASH
        _opGas[0x3F] = dynamic;
        // BLOCKHASH
        _opStackMin[0x40] = 2;
        // BLOCKHASH
        _opGas[0x40] = dynamic;
        // COINBASE
        _opStackMin[0x41] = 0;
        // COINBASE
        _opGas[0x41] = base;
        // TIMESTAMP
        _opStackMin[0x42] = 0;
        // TIMESTAMP
        _opGas[0x42] = base;
        // NUMBER
        _opStackMin[0x43] = 0;
        // NUMBER
        _opGas[0x43] = base;
        // PRNGSEED
        _opStackMin[0x44] = 0;
        // PRNGSEED
        _opGas[0x44] = base;
        // GASLIMIT
        _opStackMin[0x45] = 0;
        // GASLIMIT
        _opGas[0x45] = base;
        // CHAINID (custom)
        _opStackMin[0x46] = 0;
        // CHAINID (custom)
        _opGas[0x46] = base;
        // SELFBALANCE
        _opStackMin[0x47] = 0;
        // SELFBALANCE
        _opGas[0x47] = low;
        // BASEFEE
        _opStackMin[0x48] = 0;
        // BASEFEE
        _opGas[0x48] = base;
        // BLOBHASH
        _opStackMin[0x49] = 1;
        // BLOBHASH
        _opGas[0x49] = veryLow;
        // BLOBBASEFEE
        _opStackMin[0x4A] = 0;
        // BLOBBASEFEE
        _opGas[0x4A] = base;
        // --- 0x50...stack/memory helpers
        // POP
        _opStackMin[0x50] = 1;
        // POP
        _opGas[0x50] = base;
        // MLOAD
        _opStackMin[0x51] = 1;
        // MLOAD
        _opGas[0x51] = dynamic;
        // MSTORE
        _opStackMin[0x52] = 2;
        // MSTORE
        _opGas[0x52] = dynamic;
        // MSTORE8
        _opStackMin[0x53] = 2;
        // MSTORE8
        _opGas[0x53] = dynamic;
        // CUSTOMSLOAD
        _opStackMin[0x54] = 1;
        // CUSTOMSLOAD
        _opGas[0x54] = dynamic;
        // CUSTOMSSTORE
        _opStackMin[0x55] = 2;
        // CUSTOMSSTORE
        _opGas[0x55] = dynamic;
        // JUMP (keeps its own special return codes)
        _opStackMin[0x56] = 1;
        // JUMP (keeps its own special return codes)
        _opGas[0x56] = mid;
        // JUMPI
        _opStackMin[0x57] = 2;
        // JUMPI
        _opGas[0x57] = high;
        // PC
        _opStackMin[0x58] = 0;
        // PC
        _opGas[0x58] = base;
        // MSIZE
        _opStackMin[0x59] = 0;
        // MSIZE
        _opGas[0x59] = base;
        // GAS
        _opStackMin[0x5A] = 0;
        // GAS
        _opGas[0x5A] = base;
        // JUMPDEST
        _opStackMin[0x5B] = 0;
        // JUMPDEST
        _opGas[0x5B] = jumpDest;
        // TMPSTORE
        _opStackMin[0x5D] = 2;
        // TMPSTORE
        _opGas[0x5D] = dynamic;
        // MCOPY
        _opStackMin[0x5E] = 3;
        // MCOPY
        _opGas[0x5E] = dynamic;
        // PUSH0
        _opStackMin[0x5F] = 0;
        // PUSH0
        _opGas[0x5F] = base;
        // PUSH1...PUSH32: 0 stack required, fixed very low tier
        for (int op = 0x60; op <= 0x7F; op++) {
            _opStackMin[op] = 0;
            _opGas[op] = veryLow;
        }
        // DUP1...DUP16: require N, cost very-low
        for (int op = 0x80; op <= 0x8F; op++) {
            _opStackMin[op] = (byte) (op - 0x80 + 1);
            _opGas[op] = veryLow;
        }
        // SWAP1...SWAP16: require N+1, cost very-low
        for (int op = 0x90; op <= 0x9F; op++) {
            _opStackMin[op] = (byte) (op - 0x90 + 2);
            _opGas[op] = veryLow;
        }
        // LOG0...LOG4 are dynamic (memory expansion + topics loop)
        for (int op = 0xA0; op <= 0xA4; op++) {
            // topics are checked again in method; this is a cheap early reject
            _opStackMin[op] = (byte) (op - 0xA0 + 2);
            _opGas[op] = dynamic;
        }
        // RET/REVERT are dynamic (memory expansion)
        _opStackMin[0xF3] = 2;
        _opGas[0xF3] = dynamic;
        _opStackMin[0xFD] = 2;
        _opGas[0xFD] = dynamic;
        // SELFDESTRUCT has fixed-ish core gas but also cold/warm beneficiary/etc here; keep dynamic
        _opStackMin[0xFF] = 1;
        _opGas[0xFF] = dynamic;
    }

    private static byte checkGas(long gas) {
        // TODO: Widen gas if we find e.g. very large common tier gas
        assert 0 <= gas && gas < 127;
        return (byte) gas;
    }

    // ---------------------
    // Shared free-list of TopXTNs, to avoid making new with every contract.
    private final ThreadLocal<ArrayDeque<TopXTN>> FREE = ThreadLocal.withInitial(ArrayDeque::new);

    @Override
    public void runToHalt(MessageFrame frame, OperationTracer tracer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ---------------------
    public static String OPNAME(int op) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final String[] OPNAMES = new String[] { /* 00 */
    "stop", "add ", "mul ", "sub ", "div ", "sdiv", "mod ", "smod", "amod", "mmod", "exp ", "sign", "0C  ", "0D  ", "0E  ", "0F  ", /* 10 */
    "ult ", "ugt ", "slt ", "sgt ", "eq  ", "eq0 ", "and ", "or  ", "xor ", "not ", "byte", "shl ", "shr ", "sar ", "1E  ", "1F  ", /* 20 */
    "kecc", "21  ", "22  ", "23  ", "24  ", "25  ", "26  ", "27  ", "28  ", "29  ", "2A  ", "2B  ", "2C  ", "2D  ", "2E  ", "2F  ", /* 30 */
    "addr", "bala", "orig", "calr", "cVal", "Load", "Size", "Data", "cdSz", "Copy", "gasP", "xSiz", "xCop", "retZ", "retC", "hash", /* 40 */
    "blkH", "Coin", "time", "numb", "seed", "limi", "chid", "sbal", "fee ", "msiz", "blbH", "blob", "4C  ", "4D  ", "4E  ", "4F  ", /* 50 */
    "pop ", "mld ", "mst ", "mst8", "Csld", "Csst", "jmp ", "jmpi", "pc  ", "59  ", "gas ", "noop", "tLd ", "tSt ", "mcpy", "psh0" };

    // Used in exp()
    static final BigInteger MOD_BASE = BigInteger.TWO.pow(256);
}
// spotless:on
