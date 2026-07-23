// SPDX-License-Identifier: Apache-2.0
package org.hiero.base.crypto;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.Future;

/**
 * Encapsulates an array of bytes to be hashed using a cryptographic message digest. Overloaded constructors are provided
 * to allow a given range of the array to be hashed instead of the entire array.
 */
public class Message implements Comparable<Message> {

    /**
     * the contents to be hashed (or a range thereof)
     */
    private byte[] payload;

    /**
     * the offset from which to begin hashing
     */
    private int offset;

    /**
     * the number of bytes from offset to hash
     */
    private int length;

    /**
     * the final hash
     */
    private Hash hash;

    /**
     * the digest algorithm requested
     */
    private DigestType digestType;

    /**
     * the future object indicating completion of the hash operation
     */
    private Future<Void> future;

    /**
     * Creates a message instance where the entire array will be hashed.
     *
     * @param payload
     * 		the data to be hashed
     * @throws NullPointerException
     * 		if the {@code payload} parameter is null
     */
    public Message(final byte[] payload) {
        this(payload, 0, (payload != null) ? payload.length : 0, DigestType.SHA_384);
    }

    /**
     * Creates a message instance where the entire array will be hashed.
     *
     * @param payload
     * 		the data to be hashed
     * @param digestType
     * 		the digest algorithm to be used
     * @throws NullPointerException
     * 		if the {@code payload} parameter is null
     */
    public Message(final byte[] payload, final DigestType digestType) {
        this(payload, 0, (payload != null) ? payload.length : 0, digestType);
    }

    /**
     * Creates a message instance where the array starting from offset will be hashed.
     *
     * @param payload
     * 		the data to be hashed
     * @param offset
     * 		the offset in the array from which to begin hashing
     * @throws NullPointerException
     * 		if the {@code payload} parameter is null
     * @throws ArrayIndexOutOfBoundsException
     * 		if the {@code offset} parameter is outside the bounds of the array
     */
    public Message(final byte[] payload, final int offset) {
        this(payload, offset, (payload != null) ? payload.length - offset : 0, DigestType.SHA_384);
    }

    /**
     * Creates a message instance where the array starting from offset will be hashed.
     *
     * @param payload
     * 		the data to be hashed
     * @param offset
     * 		the offset in the array from which to begin hashing
     * @param digestType
     * 		the digest algorithm to be used
     * @throws NullPointerException
     * 		if the {@code payload} parameter is null
     * @throws ArrayIndexOutOfBoundsException
     * 		if the {@code offset} parameter is outside the bounds of the array
     */
    public Message(final byte[] payload, final int offset, final DigestType digestType) {
        this(payload, offset, (payload != null) ? payload.length - offset : 0, digestType);
    }

    /**
     * Creates a message instance where the array starting at offset to length will be hashed.
     *
     * @param payload
     * 		the data to be hashed
     * @param offset
     * 		the offset in the array from which to begin hashing
     * @param length
     * 		the length in bytes starting from offset
     * @throws NullPointerException
     * 		if the {@code payload} parameter is null
     * @throws ArrayIndexOutOfBoundsException
     * 		if the {@code offset} parameter is outside the bounds of the array
     * @throws IllegalArgumentException
     * 		if the {@code length} parameter is less than zero or greater than
     *        {@code payload.length}
     */
    public Message(final byte[] payload, final int offset, final int length) {
        this(payload, offset, length, DigestType.SHA_384);
    }

    /**
     * Creates a message instance where the array starting at offset to length will be hashed.
     *
     * @param payload
     * 		the data to be hashed
     * @param offset
     * 		the offset in the array from which to begin hashing
     * @param length
     * 		the length in bytes starting from offset
     * @param digestType
     * 		the digest algorithm to be used
     * @throws NullPointerException
     * 		if the {@code payload} parameter is null
     * @throws ArrayIndexOutOfBoundsException
     * 		if the {@code offset} parameter is outside the bounds of the array
     * @throws IllegalArgumentException
     * 		if the {@code length} parameter is less than zero or greater than
     *        {@code payload.length}
     */
    public Message(final byte[] payload, final int offset, final int length, final DigestType digestType) {
        if (payload == null) {
            throw new NullPointerException("payload");
        }
        if (length < 0 || length > payload.length) {
            throw new IllegalArgumentException("length");
        }
        if (offset < 0 || offset > payload.length || (offset + length) > payload.length) {
            throw new ArrayIndexOutOfBoundsException("offset");
        }
        if (digestType == null) {
            throw new NullPointerException("digestType");
        }
        this.payload = payload;
        this.offset = offset;
        this.length = length;
        this.digestType = digestType;
    }

    public byte[] getPayload() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte[] getPayloadDirect() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getOffset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getLength() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Hash getHash() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setHash(final Hash hash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized Future<Void> getFuture() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized void setFuture(final Future<Void> future) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized Future<Void> waitForFuture() throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DigestType getDigestType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(final Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int compareTo(final Message that) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
