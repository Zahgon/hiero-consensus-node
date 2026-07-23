// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.bonneville;

import com.hedera.node.app.service.contract.impl.state.AbstractMutableEvmAccount;
import com.hedera.node.app.service.contract.impl.utils.TODO;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.tuweni.bytes.Bytes;
import org.hyperledger.besu.datatypes.Hash;
import org.hyperledger.besu.evm.Code;
import org.hyperledger.besu.evm.EVM;
import org.hyperledger.besu.evm.code.CodeSection;

// Bonneville Code object.  Immutable bare byte array.  Cached, hashed and
// interned.  Cheap hash is used because the prior caching spends all its time
// on a crypto-secure hash...  which is strictly not-needed for this perf hack.
// Caches the validation as well.  Implements OutputStream soley so it can get
// the raw backing byte array from a PBJ Bytes object.
// TODO: age-out old contracts from the intern table.  Can be as simple as
// removing a CodeV2 at random - hot ones will just re-install.
// spotless:off
public class CodeV2 extends OutputStream implements Code {

    private static final ConcurrentHashMap<CodeV2, CodeV2> CODES = new ConcurrentHashMap<>();

    private static final ArrayList<CodeV2> FREE = new ArrayList<>();

    public static final CodeV2 EMPTY = make(new byte[0]);

    // EVM bytecodes.  This array is commonly shared and must be immutable
    byte[] _codes;

    // Handles to avoid a copy
    int _off, _len;

    // "Good enough" non-secure fast Hashcode, computed once
    private int _hash;

    // Return an empty CodeV2, from the FREE list if possible
    private static CodeV2 atomicGetFree() {
        // Under lock, pull from the free list
        synchronized (FREE) {
            if (!FREE.isEmpty())
                return FREE.removeLast();
        }
        return new CodeV2();
    }

    // Put an unused CodeV2 back to the FREE list and return the winner
    private CodeV2 atomicPutFree(CodeV2 winner) {
        // Mark it as obviously freed (_codes=null, _hash=0)
        _codes = null;
        _hash = 0;
        // Under lock, push onto the free list
        synchronized (FREE) {
            FREE.add(this);
        }
        return winner;
    }

    // Attempt to intern: if we've seen this before, use the old one.
    // If not, and interning, atomic record as the next "old one".
    private CodeV2 atomicIntern(boolean intern) {
        assert _hash == 0;
        // Set the hash.  Yea Olde String Hash for us.
        int hash = 0;
        for (int i = 0; i < _len; i++) hash = hash * 31 + _codes[i + _off];
        // Avoid the appearance of a not-set zero hash
        if (hash == 0)
            hash = 0xDEADBEEF;
        _hash = hash;
        CodeV2 old = CODES.get(this);
        if (old != null)
            // Got a Winner!
            return atomicPutFree(old);
        // No prior, so do expensive setup.
        setUp();
        // If backing memory has scoped lifetime and will eventually get
        // recycled, do not intern this CodeV2.
        if (!intern)
            return this;
        // Attempt probe again with a full setup code object.  We expect this
        // mostly wins, unless a racing other thread inserts the same shaped
        // code object in the same putIfAbsent
        old = CODES.putIfAbsent(this, this);
        if (// We win?
        old == null)
            // Expected winner: return fresh code
            return this;
        // Unexpected lost race, return old winner and return this to the free list
        return atomicPutFree(old);
    }

    // When called from an internal BEVM Memory array, the backing data will
    // recycle so do not save this array when interning.
    public static CodeV2 make(byte[] codes, int off, int len, boolean intern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CodeV2 make(byte[] codes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Pull the code from an Account withOUT a copy by having CodeV2 mimic an
    // OutputStream, and PBJ Bytes will (without a copy) inject the raw bytes
    // for us.
    public static CodeV2 make(AbstractMutableEvmAccount act) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Set if we are keeping "this"
    private BitSet _jmpDest;

    // Things to do after we interned the Code and before we try to use it.
    private void setUp() {
        // One-time fill jmpDest cache
        _jmpDest = new BitSet();
        for (int i = 0; i < _len; i++) {
            int op = _codes[i + _off] & 0xFF;
            // Set Jump Destination opcodes
            if (op == 0x5B)
                _jmpDest.set(i);
            // Skip immediate bytes
            if (op >= 0x60 && op < 0x80)
                i += op - 0x60 + 1;
        }
        // TODO: Cache the expensive kekkac256 cache
    }

    // Must jump to a jump dest, opcode 91/0x5B
    boolean jumpValid(int dst) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // --------------------------------------
    // Become an OutputStream, so PBJ Bytes can hand us the byte[] directly.
    @Override
    public void write(byte[] b, int off, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void write(byte[] b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void flush() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void write(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // --------------------------------------
    // CodeV2 objects not used if they are not also valid (check is made upon
    // construction).  However, I am trying to avoid implementing all things
    // about Code, and the MessageFrame.Builder constructor calls isValid, and
    // if valid ALSO calls getCodeSection.  If not valid, it sets a PC of 0.
    // Since the PC (and Code) objects are ignored here, the path of least
    // resistance is to return False for a perfectly valid CodeV2.
    @Override
    public boolean isValid() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Called at least by CustomContractCreationProcessor for CODE_SUCCESS with
    // side-car support.  This usage can probably be removed with a rewriting
    // of CCCP (which is already on my TODO-list)
    private Bytes _bytes;

    @Override
    public Bytes getBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Hash _kekhash;

    @Override
    public Hash getCodeHash() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // --------------------------------------
    @Override
    public boolean isJumpDestInvalid(int dst) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getDataSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getDeclaredDataSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CodeSection getCodeSection(int section) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getCodeSectionCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getEofVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getSubcontainerCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<Code> getSubContainer(int index, Bytes auxData, EVM evm) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Bytes getData(int offset, int length) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int readBigEndianI16(int startIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int readBigEndianU16(int startIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int readU8(int startIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String prettyPrint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
// spotless:on
