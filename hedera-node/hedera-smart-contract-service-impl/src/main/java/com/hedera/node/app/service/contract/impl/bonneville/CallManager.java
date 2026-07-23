// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.bonneville;

import static com.hedera.hapi.streams.CallOperationType.*;
import com.hedera.hapi.streams.CallOperationType;
import com.hedera.node.app.service.contract.impl.exec.ActionSidecarContentTracer;
import com.hedera.node.app.service.contract.impl.exec.failure.CustomExceptionalHaltReason;
import com.hedera.node.app.service.contract.impl.exec.processors.PublicMessageProcessor;
import com.hedera.node.app.service.contract.impl.exec.systemcontracts.HtsSystemContract;
import com.hedera.node.app.service.contract.impl.exec.utils.FrameUtils;
import com.hedera.node.app.service.contract.impl.hevm.HevmPropagatedCallFailure;
import com.hedera.node.app.service.contract.impl.state.AbstractMutableEvmAccount;
import com.hedera.node.app.service.contract.impl.utils.TODO;
import org.apache.tuweni.bytes.Bytes;
import org.apache.tuweni.bytes.Bytes32;
import org.apache.tuweni.units.bigints.UInt256;
import org.hyperledger.besu.datatypes.Address;
import org.hyperledger.besu.datatypes.Wei;
import org.hyperledger.besu.evm.frame.ExceptionalHaltReason;
import org.hyperledger.besu.evm.frame.MessageFrame;
import org.hyperledger.besu.evm.gascalculator.TangerineWhistleGasCalculator;

// spotless:off
public abstract class CallManager {

    static ExceptionalHaltReason create(BEVM bevm, SB trace, boolean hasSalt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final Bytes CREATE2_PREFIX = Bytes.fromHexString("0xFF");

    private static Address saltContract(Address sender, Bytes salt, CodeV2 code) {
        // The original called kekkek256 *twice*, once on the code bytes, and
        // then again on the concatenated whole.  kekkek256 is a big part of
        // the profiles, and I have a theory that it is it not needed to be called
        // *twice*.  The exact salted value is tested in the
        // Create2OperationSuite and so cannot just be changed yet.
        // {FF, [sender 20bytes], [salt 32bytes], [code hash, 32bytes] }
        Bytes bytes = Bytes.concatenate(CREATE2_PREFIX, sender, salt, code.getCodeHash());
        Bytes32 hash = org.hyperledger.besu.crypto.Hash.keccak256(bytes);
        return Address.extract(hash);
    }

    // Custom Delegate Call 6->1
    static ExceptionalHaltReason customDelegateCall(BEVM bevm, SB trace) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Custom Delegate Call 6->1
    static ExceptionalHaltReason customStaticCall(BEVM bevm, SB trace) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Call Code - same as customCall except skips the custom mustBePresent check
    static ExceptionalHaltReason callCode(BEVM bevm, SB trace) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // CustomCallOperation
    static ExceptionalHaltReason customCall(BEVM bevm, SB trace) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ExceptionalHaltReason _abstractCall(BEVM bevm, SB trace, String str, long stipend, Address recipient, Address contract, Address sender, Wei value, boolean isStatic, CallOperationType opCall) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ExceptionalHaltReason _abstractCall2(BEVM bevm, SB trace, String str, MessageFrame.Type type, long gas, long stipend, boolean getsValueStipend, Address recipient, Address contract, Address sender, Wei value, Bytes src, CodeV2 code, boolean isStatic, int dstOff, int dstLen, PublicMessageProcessor msg, CallOperationType opCall) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static ExceptionalHaltReason childHalted(MessageFrame parent, MessageFrame child) {
        // Reset child state
        FrameUtils.exceptionalHalt(child);
        // Why did child halt
        var haltReason = child.getExceptionalHaltReason().get();
        // Fairly obnoxious back-door signal to propagate a particular
        // failure 1 call level, or not.  From CustomMessageCallProcessor:324
        var maybeFailureToPropagate = FrameUtils.getAndClearPropagatedCallFailure(parent);
        if (maybeFailureToPropagate != null && maybeFailureToPropagate != HevmPropagatedCallFailure.NONE) {
            assert maybeFailureToPropagate.exceptionalHaltReason().get() == haltReason;
            return haltReason;
        }
        // These propagate indefinitely, killing the code at the top level.
        if (haltReason == CustomExceptionalHaltReason.INVALID_CONTRACT_ID || haltReason == CustomExceptionalHaltReason.INSUFFICIENT_CHILD_RECORDS)
            return haltReason;
        return null;
    }

    private static boolean checkHookExec(BEVM bevm) {
        if (bevm._top._hookOwner == null)
            return false;
        // isNotRedirectFromNativeEntity
        final var recipient = bevm._updater.getHederaAccount(bevm._recvAddr);
        return !recipient.isTokenFacade() && !recipient.isScheduleTxnFacade() && !recipient.isRegularAccount();
    }

    private static Address hookSender(BEVM bevm) {
        return bevm._recvAddr.equals(HtsSystemContract.HTS_HOOKS_CONTRACT_ADDRESS) ? bevm._top._hookOwner : bevm._recvAddr;
    }

    public static void complete(MessageFrame frame, MessageFrame child) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void preTraceCall(BEVM bevm, String str) {
        SB trace = bevm._top._bonneville._trace;
        if (trace == null)
            return;
        bevm.postTrace();
        bevm._top._bonneville._stdOut.println(trace.nl().nl().p("CONTRACT ").p(str).nl());
        trace.clear();
    }
}
// spotless:on
