// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.bonneville;

import com.hedera.hapi.node.base.ContractID;
import com.hedera.node.app.service.contract.impl.exec.ActionSidecarContentTracer;
import com.hedera.node.app.service.contract.impl.exec.AddressChecks;
import com.hedera.node.app.service.contract.impl.exec.operations.CustomSelfDestructOperation;
import com.hedera.node.app.service.contract.impl.exec.utils.FrameUtils;
import com.hedera.node.app.service.contract.impl.infra.StorageAccessTracker;
import com.hedera.node.app.service.contract.impl.state.AbstractMutableEvmAccount;
import com.hedera.node.app.service.contract.impl.state.ProxyWorldUpdater;
import com.hedera.node.app.service.contract.impl.utils.ConversionUtils;
import com.hedera.node.app.service.contract.impl.utils.TODO;
import com.hedera.node.config.data.ContractsConfig;
import java.io.PrintStream;
import java.math.BigInteger;
import java.util.*;
import org.apache.tuweni.bytes.Bytes;
import org.apache.tuweni.units.bigints.UInt256;
import org.hyperledger.besu.datatypes.Address;
import org.hyperledger.besu.datatypes.Wei;
import org.hyperledger.besu.evm.blockhash.BlockHashLookup;
import org.hyperledger.besu.evm.frame.BlockValues;
import org.hyperledger.besu.evm.frame.ExceptionalHaltReason;
import org.hyperledger.besu.evm.frame.MessageFrame;
import org.hyperledger.besu.evm.gascalculator.GasCalculator;
import org.hyperledger.besu.evm.log.Log;
import org.hyperledger.besu.evm.log.LogTopic;
import org.hyperledger.besu.evm.operation.BlockHashOperation;
import org.hyperledger.besu.evm.operation.Operation;

/**
 * Main Interpreter Loop and Instance
 */
// spotless:off
class BEVM {

    final TopXTN _top;

    final GasCalculator _gasCalc;

    // per-contract temp storage
    final Memory _mem;

    // Wrap a UInt256 in a Supplier for short-term usage, without allocating
    // per-bytecode.
    final TopXTN.Wrap _wrap0 = new TopXTN.Wrap(), _wrap1 = new TopXTN.Wrap();

    // Per-invocation fields
    MessageFrame _frame;

    // Contract bytecodes
    CodeV2 _code;

    // Gas available, runs down to zero
    long _gas;

    // Map from Address to Account
    ProxyWorldUpdater _updater;

    // Recipient
    // Receiver Address
    Address _recvAddr;

    // Receiver Account
    AbstractMutableEvmAccount _recvAcct;

    // Tracker for load/store
    StorageAccessTracker _tracker;

    // Frame is static (no sender)
    boolean _isStatic;

    // Warmed-up (Address,UInt256) key pairs, Stack depth on entry, used to unwind on Revert
    int _adrkeys;

    // Last Storage key, value.  Used to inform the Frame that storage was updated.
    UInt256 _lastSKey, _lastSVal;

    // Input data
    byte[] _callData;

    ContractID _contractId;

    // BEVMs are allocated once per executing frame and are recycled via a
    // thread-local pool managed by Bonneville.
    BEVM(TopXTN top) /*BonnevilleEVM bevm, Operation[] operations*/
    {
        _top = top;
        // Faster access for a common field
        _gasCalc = top._bonneville.getGasCalculator();
        // If SSTore minimum gas is ever not-zero, will need to check in sStore
        if (_gasCalc.getVeryLowTierGasCost() > 10)
            throw new TODO("Need to restructure how gas is computed");
        // Local temp storage
        _mem = new Memory();
    }

    // Setup for a new contract execution
    BEVM init(CodeV2 code, MessageFrame frame, Address parentContract) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void reset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ExceptionalHaltReason useGas(long used) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // -----------------------------------------------------------
    // The Stack Implementation
    public final int MAX_STACK_SIZE = 1024;

    // The stack pointer
    int _sp;

    // The stack is a struct-of-arrays.
    // There are no "stack value" objects.
    // 256b elements are 4 longs.
    private final long[] STK0 = new long[MAX_STACK_SIZE];

    private final long[] STK1 = new long[MAX_STACK_SIZE];

    private final long[] STK2 = new long[MAX_STACK_SIZE];

    private final long[] STK3 = new long[MAX_STACK_SIZE];

    // Push a 256b
    private ExceptionalHaltReason push(long x0, long x1, long x2, long x3) {
        if (_sp == MAX_STACK_SIZE)
            return ExceptionalHaltReason.TOO_MANY_STACK_ITEMS;
        STK0[_sp] = x0;
        STK1[_sp] = x1;
        STK2[_sp] = x2;
        STK3[_sp] = x3;
        _sp++;
        return null;
    }

    // Push a long
    ExceptionalHaltReason push(long x) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Push an immediate 0 to stack
    ExceptionalHaltReason push0() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Push a UInt256
    private ExceptionalHaltReason push(UInt256 val) {
        int x = _top.ui256x(val);
        //if( x < 0 ) return push(-x-1);
        return push(_top.x0(x), _top.x1(x), _top.x2(x), _top.x3(x));
    }

    // Address.delegate
    // -- delegate is ArrayWrappingBytes
    // -- -- wrapped bytes have offset 0, len== 20 == bytes[].length
    // 4 calls to getLong() accumulating bytes
    //
    ExceptionalHaltReason push(Address adr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Push a byte array little-endian; short arrays are zero-filled high.
    private ExceptionalHaltReason push(byte[] src, int off, int len) {
        // Caller range-checked already
        assert src != null && off >= 0 && len >= 0 && off + len <= src.length;
        long x0 = getLong(src, off, len);
        len -= 8;
        long x1 = getLong(src, off, len);
        len -= 8;
        long x2 = getLong(src, off, len);
        len -= 8;
        long x3 = getLong(src, off, len);
        return push(x0, x1, x2, x3);
    }

    private ExceptionalHaltReason push(BigInteger bi) {
        var bytes = bi.toByteArray();
        var len = Math.min(32, bytes.length);
        return push(bytes, bytes.length - len, len);
    }

    // TODO, common case, optimize
    private ExceptionalHaltReason push32(byte[] src) {
        assert src.length == 32;
        return push(src, 0, 32);
    }

    // Misaligned long load, which might be short.
    // TODO: Unsafe or ByteBuffer
    private static long getLong(byte[] src, int off, int len) {
        long adr = 0;
        if (len <= 0)
            return adr;
        adr |= (src[--len + off] & 0xFF);
        if (len == 0)
            return adr;
        adr |= (long) (src[--len + off] & 0xFF) << 8;
        if (len == 0)
            return adr;
        adr |= (long) (src[--len + off] & 0xFF) << 16;
        if (len == 0)
            return adr;
        adr |= (long) (src[--len + off] & 0xFF) << 24;
        if (len == 0)
            return adr;
        adr |= (long) (src[--len + off] & 0xFF) << 32;
        if (len == 0)
            return adr;
        adr |= (long) (src[--len + off] & 0xFF) << 40;
        if (len == 0)
            return adr;
        adr |= (long) (src[--len + off] & 0xFF) << 48;
        if (len == 0)
            return adr;
        adr |= (long) (src[--len + off] & 0xFF) << 56;
        return adr;
    }

    // Pop an unsigned long.  Larger values are clamped at Long.MAX_VALUE.
    long popLong() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Pop an unsigned int.  Larger values are clamped at Integer.MAX_VALUE.
    int popInt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Expensive
    Bytes popBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Expensive
    Address popAddress() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private UInt256 popUInt256() {
        // Caller already checked for stack underflow
        assert _sp > 0;
        long x0 = STK0[--_sp], x1 = STK1[_sp], x2 = STK2[_sp], x3 = STK3[_sp];
        return _top.uint256(x0, x1, x2, x3);
    }

    Wei popWei() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // -----------------------------------------------------------
    // Execute bytecodes until done
    BEVM run(boolean topLevel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void preTrace(int pc, int op) {
        if (_top._bonneville._trace != null)
            _top._bonneville._trace.p("0x").hex2(pc).p(" ").p(BonnevilleEVM.OPNAME(op)).p(" ").hex4((int) _gas).p(" ").hex2(_sp).p(" -> ");
    }

    void postTrace() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ---------------------
    // Arithmetic
    // Add
    private ExceptionalHaltReason add() {
        long lhs0 = STK0[--_sp], lhs1 = STK1[_sp], lhs2 = STK2[_sp], lhs3 = STK3[_sp];
        long rhs0 = STK0[--_sp], rhs1 = STK1[_sp], rhs2 = STK2[_sp], rhs3 = STK3[_sp];
        return add(lhs0, lhs1, lhs2, lhs3, rhs0, rhs1, rhs2, rhs3);
    }

    private ExceptionalHaltReason add(long lhs0, long lhs1, long lhs2, long lhs3, long rhs0, long rhs1, long rhs2, long rhs3) {
        // If both sign bits are the same and differ from the result, we overflowed
        long add0 = lhs0 + rhs0;
        long add1 = lhs1 + rhs1;
        if (overflowAdd(lhs0, rhs0, add0))
            add1++;
        long add2 = lhs2 + rhs2;
        if (overflowAdd(lhs1, rhs1, add1))
            add2++;
        long add3 = lhs3 + rhs3;
        if (overflowAdd(lhs2, rhs2, add2))
            add3++;
        // Math is mod 256, so ignore the last overflow
        return push(add0, add1, add2, add3);
    }

    // Check the relationship amongst the sign bits only; the lower 63 bits are
    // computed but ignored.
    private static boolean overflowAdd(long x, long y, long sum) {
        return ((x & y) | ((x ^ y) & ~sum)) < 0;
    }

    private ExceptionalHaltReason mul() {
        long lhs0 = STK0[--_sp], lhs1 = STK1[_sp], lhs2 = STK2[_sp], lhs3 = STK3[_sp];
        long rhs0 = STK0[--_sp], rhs1 = STK1[_sp], rhs2 = STK2[_sp], rhs3 = STK3[_sp];
        return mul(lhs0, lhs1, lhs2, lhs3, rhs0, rhs1, rhs2, rhs3);
    }

    private ExceptionalHaltReason mul(long lhs0, long lhs1, long lhs2, long lhs3, long rhs0, long rhs1, long rhs2, long rhs3) {
        // Multiply by 0,1,2^n shortcuts
        if ((lhs1 | lhs2 | lhs3) == 0) {
            if (lhs0 == 0)
                return push0();
            if (lhs0 == 1)
                return push(rhs0, rhs1, rhs2, rhs3);
        }
        if ((rhs1 | rhs2 | rhs3) == 0) {
            if (rhs0 == 0)
                return push0();
            if (rhs0 == 1)
                return push(lhs0, lhs1, lhs2, lhs3);
        }
        // Multiply as shifts
        int lbc0 = Long.bitCount(lhs0), lbc1 = Long.bitCount(lhs1), lbc2 = Long.bitCount(lhs2), lbc3 = Long.bitCount(lhs3);
        if (lbc0 + lbc1 + lbc2 + lbc3 == 1) {
            int shf = shf(lbc0, lbc1, lbc2, lbc3, lhs0, lhs1, lhs2, lhs3);
            return shl(shf, rhs0, rhs1, rhs2, rhs3);
        }
        int rbc0 = Long.bitCount(rhs0), rbc1 = Long.bitCount(rhs1), rbc2 = Long.bitCount(rhs2), rbc3 = Long.bitCount(rhs3);
        if (rbc0 + rbc1 + rbc2 + rbc3 == 1) {
            int shf = shf(rbc0, rbc1, rbc2, rbc3, rhs0, rhs1, rhs2, rhs3);
            return shl(shf, lhs0, lhs1, lhs2, lhs3);
        }
        // Long-hand
        if ((rhs1 | rhs2 | rhs3) == 0) {
            // Long-hand
            long val0 = lhs0 * rhs0;
            long val1 = lhs1 * rhs0 + Math.unsignedMultiplyHigh(lhs0, rhs0);
            long val2 = lhs2 * rhs0 + Math.unsignedMultiplyHigh(lhs1, rhs0);
            long val3 = lhs3 * rhs0 + Math.unsignedMultiplyHigh(lhs2, rhs0);
            return push(val0, val1, val2, val3);
        }
        // BigInteger fallback
        // Re-push bytes
        _sp += 2;
        var lhs = new BigInteger(1, popBytes().toArrayUnsafe());
        var rhs = new BigInteger(1, popBytes().toArrayUnsafe());
        return push(lhs.multiply(rhs));
    }

    // Subtract
    private ExceptionalHaltReason sub() {
        long lhs0 = STK0[--_sp], lhs1 = STK1[_sp], lhs2 = STK2[_sp], lhs3 = STK3[_sp];
        long rhs0 = STK0[--_sp], rhs1 = STK1[_sp], rhs2 = STK2[_sp], rhs3 = STK3[_sp];
        // Unsigned 256-bit subtraction with borrow propagation (mod 2^256)
        long sub0 = lhs0 - rhs0;
        long borrow = (Long.compareUnsigned(lhs0, rhs0) < 0) ? 1L : 0L;
        long rhs1b = rhs1 + borrow;
        long sub1 = lhs1 - rhs1b;
        borrow = (borrow != 0L && rhs1b == 0L) || (Long.compareUnsigned(lhs1, rhs1b) < 0) ? 1L : 0L;
        long rhs2b = rhs2 + borrow;
        long sub2 = lhs2 - rhs2b;
        borrow = (borrow != 0L && rhs2b == 0L) || (Long.compareUnsigned(lhs2, rhs2b) < 0) ? 1L : 0L;
        long rhs3b = rhs3 + borrow;
        long sub3 = lhs3 - rhs3b;
        // Math is mod 256, so ignore the last overflow
        return push(sub0, sub1, sub2, sub3);
    }

    private int shf(int rbc0, int rbc1, int rbc2, int rbc3, long rhs0, long rhs1, long rhs2, long rhs3) {
        if (rbc0 != 0)
            return Long.numberOfTrailingZeros(rhs0);
        if (rbc1 != 0)
            return Long.numberOfTrailingZeros(rhs1) + 64;
        if (rbc2 != 0)
            return Long.numberOfTrailingZeros(rhs2) + 128;
        return Long.numberOfTrailingZeros(rhs3) + 192;
    }

    // Unsigned divide
    private ExceptionalHaltReason div() {
        long lhs0 = STK0[--_sp], lhs1 = STK1[_sp], lhs2 = STK2[_sp], lhs3 = STK3[_sp];
        long rhs0 = STK0[--_sp], rhs1 = STK1[_sp], rhs2 = STK2[_sp], rhs3 = STK3[_sp];
        // Divide by 0 or 1
        if ((lhs1 | lhs2 | lhs3) == 0) {
            if (lhs0 == 0)
                return push0();
        }
        if ((rhs1 | rhs2 | rhs3) == 0) {
            if (rhs0 == 0)
                return push0();
            if (rhs0 == 1)
                return push(lhs0, lhs1, lhs2, lhs3);
        }
        // Divide by 2^n
        int rbc0 = Long.bitCount(rhs0), rbc1 = Long.bitCount(rhs1), rbc2 = Long.bitCount(rhs2), rbc3 = Long.bitCount(rhs3);
        if (rbc0 + rbc1 + rbc2 + rbc3 == 1) {
            int shf = shf(rbc0, rbc1, rbc2, rbc3, rhs0, rhs1, rhs2, rhs3);
            return shr(shf, lhs0, lhs1, lhs2, lhs3);
        }
        // Divide by self
        if (lhs0 == rhs0 && lhs1 == rhs1 && lhs2 == rhs2 && lhs3 == rhs3)
            return push(1);
        // BigInteger fallback
        // Re-push bytes
        _sp += 2;
        var dividend = new BigInteger(1, popBytes().toArrayUnsafe());
        var divisor = new BigInteger(1, popBytes().toArrayUnsafe());
        return push(dividend.divide(divisor));
    }

    private ExceptionalHaltReason sdiv() {
        long lhs0 = STK0[--_sp], lhs1 = STK1[_sp], lhs2 = STK2[_sp], lhs3 = STK3[_sp];
        long rhs0 = STK0[--_sp], rhs1 = STK1[_sp], rhs2 = STK2[_sp], rhs3 = STK3[_sp];
        // Divide by 0,1,2^n shortcuts
        if ((lhs1 | lhs2 | lhs3) == 0) {
            if (lhs0 == 0)
                return push0();
        }
        if ((rhs1 | rhs2 | rhs3) == 0) {
            if (rhs0 == 0)
                return push0();
            if (rhs0 == 1)
                return push(lhs0, lhs1, lhs2, lhs3);
        }
        int rbc0 = Long.bitCount(rhs0), rbc1 = Long.bitCount(rhs1), rbc2 = Long.bitCount(rhs2), rbc3 = Long.bitCount(rhs3);
        if (rbc0 + rbc1 + rbc2 + rbc3 == 1) {
            int shf = shf(rbc0, rbc1, rbc2, rbc3, rhs0, rhs1, rhs2, rhs3);
            return sar(shf, lhs0, lhs1, lhs2, lhs3);
        }
        if (lhs0 == rhs0 && lhs1 == rhs1 && lhs2 == rhs2 && lhs3 == rhs3)
            return push(1);
        // BigInteger fallback
        // Re-push bytes
        _sp += 2;
        var dividend = new BigInteger((int) (lhs3 >> 63), popBytes().toArrayUnsafe());
        var divisor = new BigInteger((int) (rhs3 >> 63), popBytes().toArrayUnsafe());
        return push(dividend.divide(divisor));
    }

    // Unsigned mod
    private ExceptionalHaltReason mod() {
        long num0 = STK0[--_sp], num1 = STK1[_sp], num2 = STK2[_sp], num3 = STK3[_sp];
        long div0 = STK0[--_sp], div1 = STK1[_sp], div2 = STK2[_sp], div3 = STK3[_sp];
        return mod(num0, num1, num2, num3, div0, div1, div2, div3);
    }

    private ExceptionalHaltReason mod(long num0, long num1, long num2, long num3, long div0, long div1, long div2, long div3) {
        // Mod by power of 2?
        int dbc0 = Long.bitCount(div0), dbc1 = Long.bitCount(div1), dbc2 = Long.bitCount(div2), dbc3 = Long.bitCount(div3);
        if (dbc0 + dbc1 + dbc2 + dbc3 == 1) {
            int shf = shf(dbc0, dbc1, dbc2, dbc3, div0, div1, div2, div3);
            if (shf < 64)
                return push(((1L << shf) - 1) & num0, 0, 0, 0);
        }
        // Mod of self is 0
        if (num0 == div0 && num1 == div1 && num2 == div2 && num3 == div3)
            return push(0);
        // BigInteger fallback
        // Re-push bytes
        _sp += 2;
        var dividend = new BigInteger(1, popBytes().toArrayUnsafe());
        var divisor = new BigInteger(1, popBytes().toArrayUnsafe());
        return push(dividend.mod(divisor));
    }

    // Signed mod
    private ExceptionalHaltReason smod() {
        long lhs0 = STK0[--_sp], lhs1 = STK1[_sp], lhs2 = STK2[_sp], lhs3 = STK3[_sp];
        long rhs0 = STK0[--_sp], rhs1 = STK1[_sp], rhs2 = STK2[_sp], rhs3 = STK3[_sp];
        if ((lhs0 | lhs1 | lhs2 | lhs3) == 0)
            return push0();
        if (lhs0 == rhs0 && lhs1 == rhs1 && lhs2 == rhs2 && lhs3 == rhs3)
            return push(1);
        // BigInteger fallback
        // Re-push bytes
        _sp += 2;
        var dividend = new BigInteger((int) (lhs3 >> 63), popBytes().toArrayUnsafe());
        var divisor = new BigInteger((int) (rhs3 >> 63), popBytes().toArrayUnsafe());
        return push(dividend.mod(divisor));
    }

    private ExceptionalHaltReason addmod() {
        long lhs0 = STK0[--_sp], lhs1 = STK1[_sp], lhs2 = STK2[_sp], lhs3 = STK3[_sp];
        long rhs0 = STK0[--_sp], rhs1 = STK1[_sp], rhs2 = STK2[_sp], rhs3 = STK3[_sp];
        long div0 = STK0[--_sp], div1 = STK1[_sp], div2 = STK2[_sp], div3 = STK3[_sp];
        if ((div1 | div2 | div3) == 0) {
            if (div0 == 0)
                return push0();
        }
        add(lhs0, lhs1, lhs2, lhs3, rhs0, rhs1, rhs2, rhs3);
        long num0 = STK0[--_sp], num1 = STK1[_sp], num2 = STK2[_sp], num3 = STK3[_sp];
        return mod(num0, num1, num2, num3, div0, div1, div2, div3);
    }

    private ExceptionalHaltReason mulmod() {
        long lhs0 = STK0[--_sp], lhs1 = STK1[_sp], lhs2 = STK2[_sp], lhs3 = STK3[_sp];
        long rhs0 = STK0[--_sp], rhs1 = STK1[_sp], rhs2 = STK2[_sp], rhs3 = STK3[_sp];
        long div0 = STK0[--_sp], div1 = STK1[_sp], div2 = STK2[_sp], div3 = STK3[_sp];
        if ((div1 | div2 | div3) == 0) {
            if (div0 == 0)
                return push0();
        }
        mul(lhs0, lhs1, lhs2, lhs3, rhs0, rhs1, rhs2, rhs3);
        long num0 = STK0[--_sp], num1 = STK1[_sp], num2 = STK2[_sp], num3 = STK3[_sp];
        return mod(num0, num1, num2, num3, div0, div1, div2, div3);
    }

    // Exponent
    private ExceptionalHaltReason exp() {
        long base0 = STK0[--_sp], base1 = STK1[_sp], base2 = STK2[_sp], base3 = STK3[_sp];
        long pow0 = STK0[--_sp], pow1 = STK1[_sp], pow2 = STK2[_sp], pow3 = STK3[_sp];
        int numBits = pow3 != 0 ? 24 * 8 + (64 - Long.numberOfLeadingZeros(pow3)) : pow2 != 0 ? 16 * 8 + (64 - Long.numberOfLeadingZeros(pow2)) : pow1 != 0 ? 8 * 8 + (64 - Long.numberOfLeadingZeros(pow1)) : (64 - Long.numberOfLeadingZeros(pow0));
        int numBytes = (numBits + 7) >> 3;
        var halt = useGas(_gasCalc.expOperationGasCost(numBytes));
        if (halt != null)
            return halt;
        if ((pow1 | pow2 | pow3) == 0) {
            if (// base^0 == 1
            pow0 == 0)
                return push(1, 0, 0, 0);
            if ((base1 | base2 | base3) == 0 && 0 <= pow0 && pow0 < 256) {
                if (// 0^pow == 0
                base0 == 0)
                    return push(0, 0, 0, 0);
                if (// 1^pow == 1
                base0 == 1)
                    return push(1, 0, 0, 0);
                // exp2(log2(base^pow)) ==   // identity on exp(log(X))
                // exp2(pow*log2(base)) ==   // power rule
                int log2 = Long.numberOfTrailingZeros(base0);
                if ((1L << log2) == base0 && pow0 * log2 < 256)
                    return shl((int) pow0 * log2, 1, 0, 0, 0);
            }
        }
        // BigInteger fallback
        // Re-push bytes
        _sp += 2;
        var base = new BigInteger(1, popBytes().toArrayUnsafe());
        var pow = new BigInteger(1, popBytes().toArrayUnsafe());
        return push(base.modPow(pow, BonnevilleEVM.MOD_BASE));
    }

    // Sgn extend
    private ExceptionalHaltReason sign() {
        int x = popInt();
        // Push the sign-extend of val, starting from byte x.  If x>=32, then v
        // is used no-change.  If x==31 then we would only extend the high byte.
        if (x >= 31)
            return null;
        long val0 = STK0[--_sp], val1 = STK1[_sp], val2 = STK2[_sp], val3 = STK3[_sp];
        // Shift byte to high position
        x = 31 - x;
        // Bytes to bits
        int shf = x * 8;
        // While shift is large, shift by whole registers
        while (shf >= 64) {
            val3 = val2;
            val2 = val1;
            val1 = val0;
            val0 = 0;
            shf -= 64;
        }
        // Remaining partial shift has to merge across word boundaries
        if (shf != 0) {
            val3 = (val3 << shf) | (val2 >>> (64 - shf));
            val2 = (val2 << shf) | (val1 >>> (64 - shf));
            val1 = (val1 << shf) | (val0 >>> (64 - shf));
            val0 = (val0 << shf);
        }
        // Unwind shift, but sign-extend.
        // While shift is large, shift by whole registers
        shf = x * 8;
        while (shf >= 64) {
            val0 = val1;
            val1 = val2;
            val2 = val3;
            val3 = val3 < 0 ? -1L : 0;
            shf -= 64;
        }
        // Remaining partial shift has to merge across word boundries
        if (shf != 0) {
            val0 = (val0 >>> shf) | (val1 << (64 - shf));
            val1 = (val1 >>> shf) | (val2 << (64 - shf));
            val2 = (val2 >>> shf) | (val3 << (64 - shf));
            // Signed shift
            val3 = (val3 >> shf);
        }
        return push(val0, val1, val2, val3);
    }

    // Pop 2 words and Unsigned compare them.  Caller safety checked.
    private int uCompareTo() {
        long lhs0 = STK0[--_sp], lhs1 = STK1[_sp], lhs2 = STK2[_sp], lhs3 = STK3[_sp];
        long rhs0 = STK0[--_sp], rhs1 = STK1[_sp], rhs2 = STK2[_sp], rhs3 = STK3[_sp];
        int rez = Long.compareUnsigned(lhs3, rhs3);
        if (rez == 0)
            rez = Long.compareUnsigned(lhs2, rhs2);
        if (rez == 0)
            rez = Long.compareUnsigned(lhs1, rhs1);
        if (rez == 0)
            rez = Long.compareUnsigned(lhs0, rhs0);
        return rez;
    }

    // Unsigned Less Than
    private ExceptionalHaltReason ult() {
        return push(uCompareTo() < 0 ? 1 : 0);
    }

    // Unsigned Greater Than
    private ExceptionalHaltReason ugt() {
        return push(uCompareTo() > 0 ? 1 : 0);
    }

    // Pop 2 words and Signed compare them.  Caller safety checked.
    private int sCompareTo() {
        long lhs0 = STK0[--_sp], lhs1 = STK1[_sp], lhs2 = STK2[_sp], lhs3 = STK3[_sp];
        long rhs0 = STK0[--_sp], rhs1 = STK1[_sp], rhs2 = STK2[_sp], rhs3 = STK3[_sp];
        int rez = Long.compare(lhs3, rhs3);
        if (rez == 0)
            rez = Long.compare(lhs2, rhs2);
        if (rez == 0)
            rez = Long.compare(lhs1, rhs1);
        if (rez == 0)
            rez = Long.compare(lhs0, rhs0);
        return rez;
    }

    // Signed Less Than
    private ExceptionalHaltReason slt() {
        return push(sCompareTo() < 0 ? 1 : 0);
    }

    // Signed Greater Than
    private ExceptionalHaltReason sgt() {
        return push(sCompareTo() > 0 ? 1 : 0);
    }

    // Equals
    private ExceptionalHaltReason eq() {
        return push(uCompareTo() == 0 ? 1 : 0);
    }

    // Equals zero
    private ExceptionalHaltReason eqz() {
        long lhs0 = STK0[--_sp], lhs1 = STK1[_sp], lhs2 = STK2[_sp], lhs3 = STK3[_sp];
        return push((lhs0 | lhs1 | lhs2 | lhs3) == 0 ? 1L : 0L);
    }

    // And
    private ExceptionalHaltReason and() {
        long lhs0 = STK0[--_sp], lhs1 = STK1[_sp], lhs2 = STK2[_sp], lhs3 = STK3[_sp];
        long rhs0 = STK0[--_sp], rhs1 = STK1[_sp], rhs2 = STK2[_sp], rhs3 = STK3[_sp];
        return push(lhs0 & rhs0, lhs1 & rhs1, lhs2 & rhs2, lhs3 & rhs3);
    }

    // Or
    private ExceptionalHaltReason or() {
        long lhs0 = STK0[--_sp], lhs1 = STK1[_sp], lhs2 = STK2[_sp], lhs3 = STK3[_sp];
        long rhs0 = STK0[--_sp], rhs1 = STK1[_sp], rhs2 = STK2[_sp], rhs3 = STK3[_sp];
        return push(lhs0 | rhs0, lhs1 | rhs1, lhs2 | rhs2, lhs3 | rhs3);
    }

    // XOR
    private ExceptionalHaltReason xor() {
        long lhs0 = STK0[--_sp], lhs1 = STK1[_sp], lhs2 = STK2[_sp], lhs3 = STK3[_sp];
        long rhs0 = STK0[--_sp], rhs1 = STK1[_sp], rhs2 = STK2[_sp], rhs3 = STK3[_sp];
        return push(lhs0 ^ rhs0, lhs1 ^ rhs1, lhs2 ^ rhs2, lhs3 ^ rhs3);
    }

    // not, bitwise complement (as opposed to a logical not)
    private ExceptionalHaltReason not() {
        long not0 = STK0[--_sp], not1 = STK1[_sp], not2 = STK2[_sp], not3 = STK3[_sp];
        return push(~not0, ~not1, ~not2, ~not3);
    }

    // index byte
    private ExceptionalHaltReason xbyte() {
        int off = 31 - popInt();
        if (off < 0 || off >= 32)
            return push0();
        long val0 = STK0[--_sp], val1 = STK1[_sp], val2 = STK2[_sp], val3 = STK3[_sp];
        while (off >= 8) {
            val0 = val1;
            val1 = val2;
            val2 = val3;
            val3 = 0;
            off -= 8;
        }
        return push((val0 >> (off << 3)) & 0xff);
    }

    // Shl
    private ExceptionalHaltReason shl() {
        int shf = popInt();
        if (shf >= 256)
            return push0();
        long val0 = STK0[--_sp], val1 = STK1[_sp], val2 = STK2[_sp], val3 = STK3[_sp];
        return shl(shf, val0, val1, val2, val3);
    }

    private ExceptionalHaltReason shl(int shf, long val0, long val1, long val2, long val3) {
        // While shift is large, shift by whole registers
        while (shf >= 64) {
            val3 = val2;
            val2 = val1;
            val1 = val0;
            val0 = 0;
            shf -= 64;
        }
        // Remaining partial shift has to merge across word boundaries
        if (shf != 0) {
            val3 = (val3 << shf) | (val2 >>> (64 - shf));
            val2 = (val2 << shf) | (val1 >>> (64 - shf));
            val1 = (val1 << shf) | (val0 >>> (64 - shf));
            val0 = (val0 << shf);
        }
        return push(val0, val1, val2, val3);
    }

    // Shr
    private ExceptionalHaltReason shr() {
        int shf = popInt();
        if (shf >= 256)
            return push0();
        long val0 = STK0[--_sp], val1 = STK1[_sp], val2 = STK2[_sp], val3 = STK3[_sp];
        return shr(shf, val0, val1, val2, val3);
    }

    private ExceptionalHaltReason shr(int shf, long val0, long val1, long val2, long val3) {
        // While shift is large, shift by whole registers
        while (shf >= 64) {
            val0 = val1;
            val1 = val2;
            val2 = val3;
            val3 = 0;
            shf -= 64;
        }
        // Remaining partial shift has to merge across word boundries
        if (shf != 0) {
            val0 = (val0 >>> shf) | (val1 << (64 - shf));
            val1 = (val1 >>> shf) | (val2 << (64 - shf));
            val2 = (val2 >>> shf) | (val3 << (64 - shf));
            val3 = (val3 >>> shf);
        }
        return push(val0, val1, val2, val3);
    }

    private ExceptionalHaltReason sar() {
        int shf = popInt();
        if (shf >= 256)
            return push0();
        long val0 = STK0[--_sp], val1 = STK1[_sp], val2 = STK2[_sp], val3 = STK3[_sp];
        return sar(shf, val0, val1, val2, val3);
    }

    private ExceptionalHaltReason sar(int shf, long val0, long val1, long val2, long val3) {
        // While shift is large, shift by whole registers
        while (shf >= 64) {
            val0 = val1;
            val1 = val2;
            val2 = val3;
            val3 >>= 63;
            shf -= 64;
        }
        // Remaining partial shift has to merge across word boundries
        if (shf != 0) {
            val0 = (val0 >>> shf) | (val1 << (64 - shf));
            val1 = (val1 >>> shf) | (val2 << (64 - shf));
            val2 = (val2 >>> shf) | (val3 << (64 - shf));
            val3 >>= shf;
        }
        return push(val0, val1, val2, val3);
    }

    // ---------------------
    // keccak256
    private ExceptionalHaltReason keccak256() {
        int adr = popInt();
        int len = popInt();
        int nwords = (len + 31) >> 5;
        long gas = nwords * 6 + /*FrontierGasCalculator.KECCAK256_OPERATION_WORD_GAS_COST*/
        30 + /*FrontierGasCalculator.KECCAK256_OPERATION_BASE_COST*/
        memoryExpansionGasCost(adr, len);
        var halt = useGas(gas);
        if (halt != null)
            return halt;
        Bytes bytes = _mem.asBytes(adr, len);
        Bytes keccak = org.hyperledger.besu.crypto.Hash.keccak256(bytes);
        // Base implementation has changed?
        assert keccak.size() == 32;
        return push32(keccak.toArrayUnsafe());
    }

    // ---------------------
    // Call input/output
    // Recipient
    private ExceptionalHaltReason address() {
        return push(_recvAddr);
    }

    // Balance
    private ExceptionalHaltReason balance() {
        var address = popAddress();
        AddressChecks adrChk = _top._bonneville._adrChk;
        boolean isSystem = adrChk != null && adrChk.isSystemAccount(address);
        long gas = _gasCalc.getBalanceOperationGasCost() + ((!isSystem && _top.isWarm(address)) ? _gasCalc.getWarmStorageReadCost() : _gasCalc.getColdAccountAccessCost());
        var halt = useGas(gas);
        if (halt != null)
            return halt;
        if (isSystem)
            return push0();
        AbstractMutableEvmAccount acct = _updater.get(address);
        if (acct == null)
            return push0();
        return push((UInt256) acct.getBalance().toBytes());
    }

    // Push passed originator address
    private ExceptionalHaltReason origin() {
        return push(_frame.getOriginatorAddress());
    }

    // Push passed ETH value
    private ExceptionalHaltReason caller() {
        return push(_frame.getSenderAddress());
    }

    // Push passed ETH value
    private ExceptionalHaltReason callValue() {
        return push((UInt256) _frame.getValue().toBytes());
    }

    // Load 32bytes of the call input data
    private ExceptionalHaltReason callDataLoad() {
        int off = popInt();
        // If start is negative, or very large return a zero word
        if (off > _callData.length)
            return push0();
        // 32 bytes
        int len = Math.min(_callData.length - off, 32);
        if (len == 32)
            return push(_callData, off, 32);
        // Big-endian: short data is placed high, and the low bytes are zero-filled
        long x3 = getLong(_callData, off, len);
        if (0 < len && len < 8)
            x3 <<= ((len + 24) << 3);
        len -= 8;
        long x2 = getLong(_callData, off, len);
        if (0 < len && len < 8)
            x2 <<= ((len + 24) << 3);
        len -= 8;
        long x1 = getLong(_callData, off, len);
        if (0 < len && len < 8)
            x1 <<= ((len + 24) << 3);
        len -= 8;
        long x0 = getLong(_callData, off, len);
        if (0 < len && len < 8)
            x0 <<= ((len + 24) << 3);
        return push(x0, x1, x2, x3);
    }

    // Push size of call data
    private ExceptionalHaltReason callDataSize() {
        return push(_callData.length);
    }

    // Push call data
    private ExceptionalHaltReason callDataCopy() {
        int dstOff = popInt();
        int srcOff = popInt();
        int len = popInt();
        var halt = useGas(copyCost(dstOff, len, 3));
        if (halt != null)
            return halt;
        _mem.write(dstOff, _frame.getInputData(), srcOff, len);
        return null;
    }

    // Push size of code
    private ExceptionalHaltReason codeSize() {
        return push(_code._len);
    }

    // Copy code into Memory
    private ExceptionalHaltReason codeCopy() {
        int memOff = popInt();
        int srcOff = popInt();
        int len = popInt();
        if ((memOff | srcOff | len) < 0)
            return ExceptionalHaltReason.INVALID_OPERATION;
        if ((memOff | srcOff | len) >= Integer.MAX_VALUE)
            return ExceptionalHaltReason.INSUFFICIENT_GAS;
        var halt = useGas(copyCost(memOff, len, 3));
        if (halt != null)
            return halt;
        _mem.write(memOff, _code._codes, srcOff + _code._off, len);
        return null;
    }

    private ExceptionalHaltReason customExtCodeSize() {
        // Fail early if we do not have cold-account gas
        var gas = _gasCalc.getExtCodeSizeOperationGasCost() + _gasCalc.getColdAccountAccessCost();
        if (_gas < gas)
            return ExceptionalHaltReason.INSUFFICIENT_GAS;
        var address = popAddress();
        // Special behavior for long-zero addresses below 0.0.1001
        AddressChecks adrChk = _top._bonneville._adrChk;
        if (adrChk != null) {
            if (adrChk.isNonUserAccount(address))
                return push0();
            assert assertValidSolidity(address);
        }
        // Warmup address; true if already warm.  This is a per-transaction
        // tracking and is only for gas costs.  The actual warming happens if
        // we get past the gas test.
        if (_top.isWarm(address))
            gas = _gasCalc.getExtCodeSizeOperationGasCost() + _gasCalc.getWarmStorageReadCost();
        var halt = useGas(gas);
        if (halt != null)
            return halt;
        AbstractMutableEvmAccount acct = _updater.get(address);
        // No account, zero code size
        if (acct == null)
            return push0();
        return push(acct.getCodeSize());
    }

    private ExceptionalHaltReason customExtCodeCopy() {
        Address address = popAddress();
        int doff = popInt();
        int soff = popInt();
        int len = popInt();
        // Fail early if we do not have cold-account gas
        var gas = copyCost(doff, len, 0) + _gasCalc.getColdAccountAccessCost();
        if (_gas < gas)
            return ExceptionalHaltReason.INSUFFICIENT_GAS;
        // Special behavior for long-zero addresses below 0.0.1001
        AddressChecks adrChk = _top._bonneville._adrChk;
        if (adrChk != null) {
            if (adrChk.isNonUserAccount(address))
                return push0();
            assert assertValidSolidity(address);
        }
        return extCodeCopy(address, doff, soff, len);
    }

    private ExceptionalHaltReason extCodeCopy(Address address, int doff, int soff, int len) {
        // Warmup address; true if already warm.  This is a per-transaction
        // tracking and is only for gas costs.  The actual warming happens if
        // we get past the gas test.
        long gas = copyCost(doff, len, 0) + (_top.isWarm(address) ? _gasCalc.getWarmStorageReadCost() : _gasCalc.getColdAccountAccessCost());
        var halt = useGas(gas);
        if (halt != null)
            return halt;
        AbstractMutableEvmAccount acct = _updater.get(address);
        if (acct != null)
            _mem.write(doff, acct.getCode().toArray(), soff, len);
        return null;
    }

    private ExceptionalHaltReason customExtCodeHash() {
        // Fail early, if we do not have cold-account gas
        var gas = _gasCalc.getExtCodeSizeOperationGasCost() + _gasCalc.getColdAccountAccessCost();
        if (_gas < gas)
            return ExceptionalHaltReason.INSUFFICIENT_GAS;
        var address = popAddress();
        // Special behavior for long-zero addresses below 0.0.1001
        AddressChecks adrChk = _top._bonneville._adrChk;
        if (adrChk != null) {
            if (adrChk.isNonUserAccount(address))
                return push0();
            assert assertValidSolidity(address);
        }
        // Warmup address; true if already warm.  This is a per-transaction
        // tracking and is only for gas costs.  The actual warming happens if
        // we get past the gas test.
        gas = _gasCalc.getExtCodeSizeOperationGasCost() + (_top.isWarm(address) ? _gasCalc.getWarmStorageReadCost() : _gasCalc.getColdAccountAccessCost());
        var halt = useGas(gas);
        if (halt != null)
            return halt;
        AbstractMutableEvmAccount acct = _updater.get(address);
        // No account, zero code size
        if (acct == null)
            return push0();
        return push32(acct.getCodeHash().toArrayUnsafe());
    }

    boolean assertValidSolidity(Address adr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private ExceptionalHaltReason returnDataSize() {
        return push(_frame.getReturnData().size());
    }

    private ExceptionalHaltReason returnDataCopy() {
        int doff = popInt();
        int soff = popInt();
        int len = popInt();
        var halt = useGas(copyCost(doff, len, 3));
        if (halt != null)
            return halt;
        _mem.write(doff, _frame.getReturnData(), soff, len);
        return null;
    }

    // ---------------------
    // Control flow
    // Return from interpreter
    private ExceptionalHaltReason stop() {
        _frame.setOutputData(Bytes.EMPTY);
        _frame.setState(MessageFrame.State.CODE_SUCCESS);
        // Halt interpreter with no error
        return ExceptionalHaltReason.NONE;
    }

    // Return from interpreter with data
    private ExceptionalHaltReason ret() {
        int off = popInt();
        int len = popInt();
        var halt = useGas(memoryExpansionGasCost(off, len));
        if (halt != null)
            return halt;
        if ((off | len) < 0 || off == Integer.MAX_VALUE || len == Integer.MAX_VALUE)
            return ExceptionalHaltReason.INVALID_OPERATION;
        _frame.setOutputData(_mem.copyBytes(off, len));
        _frame.setState(MessageFrame.State.CODE_SUCCESS);
        // Halt interpreter with no error
        return ExceptionalHaltReason.NONE;
    }

    // Revert transaction
    private ExceptionalHaltReason revert() {
        int off = popInt();
        int len = popInt();
        var halt = useGas(memoryExpansionGasCost(off, len));
        if (halt != null)
            return halt;
        Bytes reason = _mem.copyBytes(off, len);
        _frame.setOutputData(reason);
        _frame.setRevertReason(reason);
        _frame.setState(MessageFrame.State.REVERT);
        // Undo all the warmed-up addresses in this contract
        _top._adrkeys = _adrkeys;
        return ExceptionalHaltReason.NONE;
    }

    private ExceptionalHaltReason customSelfDestruct() {
        if (_top._bonneville._operations[0xFF] instanceof CustomSelfDestructOperation csdo) {
            Address beneAdr = popAddress();
            // TODO: Inline & cleanup.
            Operation.OperationResult opr = csdo.execute(_frame, beneAdr);
            var halt = opr.getHaltReason();
            if (halt != null)
                return halt;
            halt = useGas(opr.getGasCost());
            if (halt != null)
                return halt;
        } else {
            // Only when called without the custom op, so e.g. CART
            //Operation.OperationResult opr = csdo.execute(_frame, _bonneville);
        }
        // Successfully halting
        _frame.setState(MessageFrame.State.CODE_SUCCESS);
        return ExceptionalHaltReason.NONE;
    }

    // Conditional jump to named target.  Returns either valid pc
    // or -1 for invalid pc
    private int jumpi(int nextpc) {
        long dst = popLong();
        long cond = popLong();
        // No jump is jump-to-nextpc
        if (cond == 0)
            return nextpc;
        return _code.jumpValid((int) dst) ? // Target
        (int) dst : // Error
        -1;
    }

    private int jump() {
        long dst = popLong();
        return _code.jumpValid((int) dst) ? // Target
        (int) dst : // Error
        -1;
    }

    private ExceptionalHaltReason noop() {
        return null;
    }

    private ExceptionalHaltReason pc(int pc) {
        return push(pc);
    }

    private ExceptionalHaltReason msize() {
        return push(_mem._len);
    }

    private ExceptionalHaltReason gas() {
        return push(_gas);
    }

    private ExceptionalHaltReason tLoad() {
        var halt = useGas(_gasCalc.getTransientLoadOperationGasCost());
        if (halt != null)
            return halt;
        UInt256 slot = popUInt256();
        UInt256 val = (UInt256) _frame.getTransientStorageValue(_recvAddr, slot);
        return push(val);
    }

    private ExceptionalHaltReason tStore() {
        if (_isStatic)
            return ExceptionalHaltReason.ILLEGAL_STATE_CHANGE;
        var halt = useGas(_gasCalc.getTransientStoreOperationGasCost());
        if (halt != null)
            return halt;
        UInt256 key = popUInt256();
        UInt256 val = popUInt256();
        _frame.setTransientStorageValue(_recvAddr, key, val);
        return null;
    }

    private ExceptionalHaltReason mCopy() {
        int dst = popInt();
        int src = popInt();
        int len = popInt();
        var halt = useGas(copyCost(Math.max(src, dst), len, 3));
        if (halt != null)
            return halt;
        _mem.copy(dst, src, len);
        return null;
    }

    private ExceptionalHaltReason gasPrice() {
        return push((UInt256) _frame.getGasPrice().toBytes());
    }

    private ExceptionalHaltReason blockHash() {
        long soughtBlock = popLong();
        if (_top._bonneville._operations[0x40] instanceof BlockHashOperation) {
            if (soughtBlock == Long.MAX_VALUE)
                return push0();
            BlockValues blockValues = _frame.getBlockValues();
            long currentBlockNumber = blockValues.getNumber();
            BlockHashLookup blockHashLookup = _frame.getBlockHashLookup();
            if (!(0L <= soughtBlock && soughtBlock < currentBlockNumber && // Mirror Node has a different blockHash implementation
            // without the 256 lookback limit, and will need a
            // different lookup here.
            soughtBlock >= currentBlockNumber - blockHashLookup.getLookback()))
                return push0();
            var blockHash = blockHashLookup.apply(_frame, soughtBlock);
            return push32(blockHash.toArrayUnsafe());
        }
        // assume custom from TransactionExecutorsTest
        return push(0x1234567890L);
    }

    private ExceptionalHaltReason coinBase() {
        return push(_frame.getMiningBeneficiary());
    }

    private ExceptionalHaltReason timeStamp() {
        return push(_frame.getBlockValues().getTimestamp());
    }

    private ExceptionalHaltReason number() {
        return push(_frame.getBlockValues().getNumber());
    }

    private ExceptionalHaltReason PRNGSeed() {
        com.hedera.pbj.runtime.io.buffer.Bytes entropy = _updater.enhancement().operations().entropy();
        long x0 = entropy.getLong(0);
        long x1 = entropy.getLong(8);
        long x2 = entropy.getLong(16);
        long x3 = entropy.getLong(24);
        return push(x0, x1, x2, x3);
    }

    private ExceptionalHaltReason gasLimit() {
        return push(_frame.getBlockValues().getGasLimit());
    }

    private ExceptionalHaltReason customChainId() {
        // Check for having a custom chain id
        long chainIdAsInt = _top._config != null ? _top._config.getConfigData(ContractsConfig.class).chainId() : // BESU default chain ID
        _top._bonneville._chainID;
        return push(chainIdAsInt);
    }

    private ExceptionalHaltReason selfBalance() {
        return push((UInt256) _recvAcct.getBalance().toBytes());
    }

    private ExceptionalHaltReason baseFee() {
        final Optional<Wei> maybeBaseFee = _frame.getBlockValues().getBaseFee();
        if (maybeBaseFee.isEmpty())
            return ExceptionalHaltReason.INVALID_OPERATION;
        return push((UInt256) maybeBaseFee.orElseThrow().toBytes());
    }

    private ExceptionalHaltReason blobHash() {
        int idx = popInt();
        var maybeVerHashes = _frame.getVersionedHashes();
        if (maybeVerHashes.isEmpty())
            return push0();
        var verHashes = maybeVerHashes.get();
        if (!(0 <= idx && idx < verHashes.size()))
            return push0();
        var verHash = verHashes.get(idx);
        return push((UInt256) verHash.toBytes());
    }

    private ExceptionalHaltReason blobBaseFee() {
        Wei blobGasPrice = _frame.getBlobGasPrice();
        return push((UInt256) blobGasPrice.toBytes());
    }

    // ---------------------
    // Memory ops
    // Memory Load
    private ExceptionalHaltReason mload() {
        int adr = popInt();
        // Fail, out of gas
        if (adr == Integer.MAX_VALUE)
            return useGas(adr);
        var halt = useGas(_gasCalc.getVeryLowTierGasCost() + memoryExpansionGasCost(adr, 32));
        if (halt != null)
            return halt;
        _mem.growMem(adr + 32);
        return push(_mem.read(adr + 24), _mem.read(adr + 16), _mem.read(adr + 8), _mem.read(adr));
    }

    // Memory Store
    private ExceptionalHaltReason mstore() {
        int adr = popInt();
        // Fail, out of gas
        if (adr == Integer.MAX_VALUE)
            return useGas(adr);
        // Memory store gas cost from {@link FrontierGasCalculator} that is
        // decoupled from {@link MemoryFrame}.
        long gas = _gasCalc.getVeryLowTierGasCost() + memoryExpansionGasCost(adr, 32);
        var halt = useGas(gas);
        if (halt != null)
            return halt;
        _mem.write(adr, STK0[--_sp], STK1[_sp], STK2[_sp], STK3[_sp]);
        return null;
    }

    // Memory Store8 - store a *byte*
    private ExceptionalHaltReason mstore8() {
        int adr = popInt();
        // Fail, out of gas
        if (adr == Integer.MAX_VALUE)
            return useGas(adr);
        long gas = 3 + memoryExpansionGasCost(adr, 1);
        var halt = useGas(gas);
        if (halt != null)
            return halt;
        _mem.write1(adr, STK0[--_sp]);
        return null;
    }

    // All arguments are in bytes
    long memoryExpansionGasCost(int adr, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // A version of {@link FrontierGasCalculator.memoryCost} from (used through
    // at least {@link CancunGasCalculator}) using a {@code int} for length.
    // Values larger than an int will fail for gas usage first.
    // Values int or smaller will never overflow a long, and so do not need
    // range checks or clamping.
    private long memoryCost(int len) {
        int nwords = (len + 31) >> 5;
        long words2 = (long) nwords * nwords;
        // divide 512
        long base = words2 >> 9;
        return base + nwords * _gasCalc.getVeryLowTierGasCost();
    }

    private long copyCost(int off, int len, int base) {
        int nwords = (len + 31) >> 5;
        return 3L * /*COPY_WORD_GAS_COST*/
        nwords + base + memoryExpansionGasCost(off, len);
    }

    // ---------------------
    // Permanent Storage ops.
    // Load from the global/permanent store
    private ExceptionalHaltReason customSLoad() {
        UInt256 key = popUInt256();
        // Warmup address; true if already warm.  This is a per-transaction
        // tracking and is only for gas costs.  The actual warming happens if
        // we get past the gas test.
        long gas = _gasCalc.getSloadOperationGasCost() + (_top.isWarm(_recvAddr, key) ? _gasCalc.getWarmStorageReadCost() : _gasCalc.getColdSloadCost());
        var halt = useGas(gas);
        if (halt != null)
            return halt;
        // Get value via the key
        UInt256 val = _recvAcct.getStorageValue(key);
        if (_top._hasStateSideCar && _tracker != null)
            _tracker.trackIfFirstRead(_contractId, key, val);
        return push(val);
    }

    // Store into the global/permanent store
    private ExceptionalHaltReason customSStore() {
        // Mutable version of receiver
        AbstractMutableEvmAccount recv = _updater.getAccount(_recvAddr);
        if (recv == null)
            return ExceptionalHaltReason.ILLEGAL_STATE_CHANGE;
        // Attempt to write to read-only
        if (_isStatic)
            return ExceptionalHaltReason.ILLEGAL_STATE_CHANGE;
        // Intern and wrap key
        UInt256 key = popUInt256();
        UInt256 val = popUInt256();
        _wrap0._u = recv.getStorageValue(key);
        _wrap1._u = recv.getOriginalStorageValue(key);
        // Warmup address; true if already warm.  This is a per-transaction
        // tracking and is only for gas costs.  The actual warming happens if
        // we get past the gas test.
        long gas = _gasCalc.calculateStorageCost(val, _wrap0, _wrap1) + (_top.isWarm(_recvAddr, key) ? 0 : _gasCalc.getColdSloadCost());
        var halt = useGas(gas);
        if (halt != null)
            return halt;
        // Increment the refund counter.
        _frame.incrementGasRefund(_gasCalc.calculateStorageRefundAmount(val, _wrap0, _wrap1));
        // Do the store
        recv.setStorageValue(key, val);
        // Preserve last k/v stored for top-level frame exit
        _lastSKey = key;
        _lastSVal = val;
        // Record update in sidecar
        if (_top._hasStateSideCar && _tracker != null)
            _tracker.trackIfFirstRead(_contractId, key, _wrap1._u);
        return null;
    }

    // ---------------------
    // Simple stack ops
    // Pop
    private ExceptionalHaltReason pop() {
        _sp--;
        return null;
    }

    private ExceptionalHaltReason push0Op() {
        return push(0L);
    }

    // Push an array of immediate bytes onto the stack
    private ExceptionalHaltReason push(int pc, int newpc) {
        return push(_code._codes, pc + _code._off, newpc - pc);
    }

    // Duplicate nth word
    private ExceptionalHaltReason dup(int n) {
        long x0 = STK0[_sp - n], x1 = STK1[_sp - n], x2 = STK2[_sp - n], x3 = STK3[_sp - n];
        return push(x0, x1, x2, x3);
    }

    // Swap nth word
    private ExceptionalHaltReason swap(int n) {
        long tmp0 = STK0[_sp - 1 - n];
        STK0[_sp - 1 - n] = STK0[_sp - 1];
        STK0[_sp - 1] = tmp0;
        long tmp1 = STK1[_sp - 1 - n];
        STK1[_sp - 1 - n] = STK1[_sp - 1];
        STK1[_sp - 1] = tmp1;
        long tmp2 = STK2[_sp - 1 - n];
        STK2[_sp - 1 - n] = STK2[_sp - 1];
        STK2[_sp - 1] = tmp2;
        long tmp3 = STK3[_sp - 1 - n];
        STK3[_sp - 1 - n] = STK3[_sp - 1];
        STK3[_sp - 1] = tmp3;
        return null;
    }

    // ---------------------
    private ExceptionalHaltReason customLog(int ntopics) {
        int off = popInt();
        int len = popInt();
        if (_isStatic)
            return ExceptionalHaltReason.ILLEGAL_STATE_CHANGE;
        var halt = useGas(// Frontier.LOG_OPERATION_BASE_GAS_COST,
        375L + // Frontier.LOG_OPERATION_DATA_BYTE_GAS_COST
        len * 8L + // Frontier.LOG_OPERATION_TOPIC_GAS_COST
        ntopics * 375L + memoryExpansionGasCost(off, len));
        if (halt != null)
            return halt;
        // Copy, since backing Memory will be crushed by later bytecodes
        Bytes data = _mem.copyBytes(off, len);
        ArrayList<LogTopic> ary = new ArrayList<>();
        for (int i = 0; i < ntopics; i++) ary.add(LogTopic.create(popBytes()));
        // Since these are consumed by mirror nodes, which always want to know the Hedera id
        // of the emitting contract, we always resolve to a long-zero address for the log
        var loggerAddress = ConversionUtils.isLongZero(_recvAddr) ? _recvAddr : ConversionUtils.asLongZeroAddress(_updater.getHederaContractId(_recvAddr).contractNumOrThrow());
        _frame.addLog(new Log(loggerAddress, data, ary));
        return null;
    }

    // This call will create the "to" address, so it doesn't need to be present
    boolean mustBePresent(Address to, boolean hasValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Returns true if the address lower 8 bytes, treated as a long, are
    // grandfathered accounts.
    private boolean contractRequired(Address address) {
        byte[] bs = address.toArrayUnsafe();
        Long longZeroAddr = ConversionUtils.isLongZeroAddress(bs) ? ConversionUtils.numberOfLongZero(bs) : null;
        ContractsConfig ccfg = _top._config.getConfigData(ContractsConfig.class);
        return !_top._bonneville._flags.isAllowCallsToNonContractAccountsEnabled(ccfg, longZeroAddr);
    }
}
// spotless:on
