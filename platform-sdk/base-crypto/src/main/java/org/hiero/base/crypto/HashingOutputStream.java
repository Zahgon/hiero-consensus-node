// SPDX-License-Identifier: Apache-2.0
package org.hiero.base.crypto;

import java.io.IOException;
import java.io.OutputStream;
import java.security.MessageDigest;

/**
 * An OutputStream which creates a hash of all the bytes that go through it
 */
public class HashingOutputStream extends OutputStream {

    OutputStream out = null;

    MessageDigest md;

    /**
     * A constructor used to create an OutputStream that only does hashing
     *
     * @param md
     * 		the MessageDigest object that does the hashing
     */
    public HashingOutputStream(MessageDigest md) {
        super();
        this.md = md;
    }

    /**
     * A constructor used to create an OutputStream that hashes all the bytes that go though it, and also
     * writes them to the next OutputStream
     *
     * @param md
     * 		the MessageDigest object that will hash all bytes of the stream
     * @param out
     * 		the OutputStream where bytes will be sent to after being added to the hash
     */
    public HashingOutputStream(MessageDigest md, OutputStream out) {
        super();
        this.out = out;
        this.md = md;
    }

    @Override
    public void write(int arg0) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void write(byte[] b, int off, int len) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void resetDigest() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte[] getDigest() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
