// SPDX-License-Identifier: Apache-2.0
package org.hiero.base.crypto;

import static java.util.Objects.requireNonNull;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.IOException;
import java.io.Serializable;
import java.nio.ByteOrder;
import java.util.Objects;
import org.hiero.base.io.SerializableWithKnownLength;
import org.hiero.base.io.exceptions.BadIOException;
import org.hiero.base.io.streams.SerializableDataInputStream;
import org.hiero.base.io.streams.SerializableDataOutputStream;
import org.hiero.base.utility.CommonUtils;

/**
 * A cryptographic hash of some data.
 */
public class Hash implements Comparable<Hash>, SerializableWithKnownLength, Serializable {

    public static final long CLASS_ID = 0xf422da83a251741eL;

    public static final int CLASS_VERSION = 1;

    private Bytes bytes;

    private DigestType digestType;

    /**
     * Zero arg constructor. Creates a hash without any data using the default digest type ({@link DigestType#SHA_384}).
     */
    public Hash() {
        this(DigestType.SHA_384);
    }

    /**
     * Same as {@link #Hash(Bytes, DigestType)} but with an empty byte array.
     */
    public Hash(@NonNull final DigestType digestType) {
        this(Bytes.wrap(new byte[digestType.digestLength()]), digestType);
    }

    /**
     * Same as {@link #Hash(Bytes, DigestType)} but with a digest type ({@link DigestType#SHA_384}) and wrapping the byte array.
     */
    public Hash(@NonNull final byte[] value) {
        this(Bytes.wrap(value), DigestType.SHA_384);
    }

    /**
     * Same as {@link #Hash(Bytes, DigestType)} but with a digest type ({@link DigestType#SHA_384})
     */
    public Hash(@NonNull final Bytes value) {
        this(value, DigestType.SHA_384);
    }

    /**
     * Same as {@link #Hash(Bytes, DigestType)} but with wrapping the byte array.
     */
    public Hash(@NonNull final byte[] value, @NonNull final DigestType digestType) {
        this(Bytes.wrap(value), digestType);
    }

    /**
     * Instantiate a hash with data from a byte array with a specific digest type. This constructor assumes that the
     * array provided will not be modified after this call.
     *
     * @param value
     * 		the hash bytes
     * @param digestType
     * 		the digest type
     */
    public Hash(@NonNull final Bytes value, @NonNull final DigestType digestType) {
        Objects.requireNonNull(value, "value");
        Objects.requireNonNull(digestType, "digestType");
        if ((int) value.length() != digestType.digestLength()) {
            throw new IllegalArgumentException("value: " + value.length());
        }
        this.digestType = digestType;
        this.bytes = value;
    }

    /**
     * Create a hash by copying data from another hash.
     *
     * @param other
     * 		the hash to copy
     */
    public Hash(@NonNull final Hash other) {
        if (other == null) {
            throw new IllegalArgumentException("other");
        }
        this.digestType = other.digestType;
        this.bytes = other.bytes;
    }

    @NonNull
    public byte[] copyToByteArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Bytes getBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Hash copy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getClassId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void serialize(@NonNull final SerializableDataOutputStream out) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getSerializedLength() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void deserialize(@NonNull final SerializableDataInputStream in, final int version) throws IOException {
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
    public int compareTo(@NonNull final Hash that) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public String toHex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public String toHex(final int length) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public DigestType getDigestType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
