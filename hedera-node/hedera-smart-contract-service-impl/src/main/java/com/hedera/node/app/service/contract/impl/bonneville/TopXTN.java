// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.bonneville;

import com.hedera.hapi.streams.SidecarType;
import com.hedera.node.app.service.contract.impl.exec.ActionSidecarContentTracer;
import com.hedera.node.app.service.contract.impl.exec.utils.FrameUtils;
import com.swirlds.config.api.Configuration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.function.Supplier;
import org.apache.tuweni.bytes.Bytes;
import org.apache.tuweni.units.bigints.UInt256;
import org.hyperledger.besu.datatypes.Address;
import org.hyperledger.besu.evm.frame.MessageFrame;

// The top level execution of a series of (possibly) nested transactions,
// running Bonneville/BEVM instances as they nest down the stack.  The whole
// stack atomically executes or not.  This class executes single-threaded.
// spotless:off
public class TopXTN {

    // The One True Bonneville, shared across all threads
    public final BonnevilleEVM _bonneville;

    // Make a new Top-level transaction processor, one per thread
    TopXTN(BonnevilleEVM bonneville) {
        _bonneville = bonneville;
    }

    // ---------------
    // Fields that change with each top-level XTN execution
    // Some context flags
    Address _hookOwner;

    Configuration _config;

    // An ASCTracer, changes with each execution.
    ActionSidecarContentTracer _tracer;

    // Tracking side-car data per-frame
    boolean _hasSideCar;

    // Tracking side-car state per-load/store
    boolean _hasStateSideCar;

    // ---------------
    // A collection of BEVM's, to be reused as contracts nest
    public final ArrayList<BEVM> _bevms = new ArrayList<>();

    // Number of BEVMs in-use
    private int _nbevms;

    public void run(MessageFrame frame, ActionSidecarContentTracer tracer, CodeV2 code) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Run a nested BEVM.  This function is called recursively.
    void runNestedBEVM(MessageFrame frame, CodeV2 code, Address parentContract) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ---------------
    // Top-level shared UInt256 cache.  These are commonly used during
    // execution but commonly vary in different XTNs - as they commonly hold
    // hashes.  Interning them helps the later caches use a faster plain ==
    // check instead of equals().
    private short _n256s;

    private long[] _x0s = new long[1], _x1s = new long[1], _x2s = new long[1], _x3s = new long[1];

    private UInt256[] _u256s = new UInt256[1];

    long x0(int x) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    long x1(int x) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    long x2(int x) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    long x3(int x) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    UInt256 uint256(long x0, long x1, long x2, long x3) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Need to allocate a cache slot.  Grow if needed
    private void grow() {
        if (_n256s < _x0s.length)
            return;
        // More than 32K of these in a top-level contract?  Revisit assumptions.
        assert _n256s < 32767;
        _x0s = Arrays.copyOf(_x0s, _n256s << 1);
        _x1s = Arrays.copyOf(_x1s, _n256s << 1);
        _x2s = Arrays.copyOf(_x2s, _n256s << 1);
        _x3s = Arrays.copyOf(_x3s, _n256s << 1);
        _u256s = Arrays.copyOf(_u256s, _n256s << 1);
    }

    // Intern an existing UInt256, and return an index into cache
    short ui256x(UInt256 u) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Get 1 of 4 longs out of a UInt26.  Utility to support a long-striped
    // stack in Bonneville.
    private static long getLong(UInt256 u, int idx) {
        long x = 0;
        for (int i = 0; i < 8; i++) x |= ((long) (u.get((idx << 3) + i) & 0xFF)) << ((7 - i) << 3);
        return x;
    }

    // A Supplier for BESU libs.  Used to make 1-shot wrapped UInt256's that do
    // not allocate.
    public static class Wrap implements Supplier<UInt256> {

        UInt256 _u;

        @Override
        public UInt256 get() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    // ---------------
    // Storage "slots" are keyed by (Address,UInt256) and are cold until first
    // touched.  "cold" is reset at top-level contracts, and "warm" is passed
    // down to all child contract calls.  Reverted contracts undo their
    // "warming" touches as if they never happened.
    // Top-level single-threaded shared-by-BEVMs warm-address stack.
    // Number of stack entries
    int _adrkeys;

    private Address[] _adrs = new Address[1];

    // Index into the above UInt256 key array OR -1 for the null or missing
    // UInt256.
    private short[] _keyxs = new short[1];

    boolean isWarm(Address adr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean isWarm(Address adr, UInt256 key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
// spotless:on
