// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.bonneville;

import java.util.Arrays;
import org.apache.tuweni.bytes.Bytes;

// Bonneville memory.
// Tracks size in units of Words (32bytes).
// Must support arbitrary byte-array copies.
// Must support some form of 32byte reads/writes.
// spotless:off
public class Memory {

    // Active, or in-use bytes.  Rounded to 32bytes
    int _len = 0;

    // Raw bytes
    byte[] _mem = new byte[32];

    public void reset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    long read(int adr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Grow to handle len bytes
    // TODO: Only grow backing store on non-zero WRITES.
    void growMem(int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Big-endian read long from any array, zero fill off end
    static long read8(byte[] src, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Big-endian write int to any array, any offset
    static void write4(byte[] dst, int off, int x) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Big-endian write long to any array, any offset
    static void write8(byte[] dst, int off, long x) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Big-endian write 4xlongs
    void write(int adr, long x0, long x1, long x2, long x3) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void write1(int adr, long b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Array write.  Caller checks args are positive.
    // `soff+len` is allowed to be larger than `src.length`;
    // in which case the extra is zero-filled.
    void write(int doff, byte[] src, int soff, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void write(int doff, Bytes src, int soff, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Just wrap as a Bytes array
    Bytes asBytes(int off, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Copy from src to dst for len, extending as needed.
    void copy(int dst, int src, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Bytes copyBytes(int off, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
// spotless:on
