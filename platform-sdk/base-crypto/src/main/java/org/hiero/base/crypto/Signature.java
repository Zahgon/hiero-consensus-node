// SPDX-License-Identifier: Apache-2.0
package org.hiero.base.crypto;

import static org.hiero.base.crypto.SignatureType.RSA;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.swirlds.base.utility.ToStringBuilder;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.IOException;
import java.util.Objects;
import org.hiero.base.io.streams.SerializableDataInputStream;
import org.hiero.base.io.streams.SerializableDataOutputStream;

/**
 * Encapsulates a cryptographic signature along with its SignatureType.
 */
public class Signature {

    /**
     * a unique class type identifier
     */
    private static final long CLASS_ID = 0x13dc4b399b245c69L;

    /**
     * the current serialization version
     */
    private static final int CLASS_VERSION = 1;

    /**
     * The type of cryptographic algorithm used to create the signature
     */
    private final SignatureType signatureType;

    /**
     * signature byte array
     */
    private final Bytes signatureBytes;

    public Signature(@NonNull final SignatureType signatureType, @NonNull final byte[] signatureBytes) {
        this(signatureType, Bytes.wrap(signatureBytes));
    }

    public Signature(@NonNull final SignatureType signatureType, @NonNull final Bytes signatureBytes) {
        this.signatureType = Objects.requireNonNull(signatureType, "signatureType should not be null");
        this.signatureBytes = Objects.requireNonNull(signatureBytes, "signatureBytes should not be null");
    }

    @NonNull
    public Bytes getBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public SignatureType getType() {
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

    public static Signature deserialize(final SerializableDataInputStream in, final boolean readClassId) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void serialize(final SerializableDataOutputStream out, final boolean withClassId) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
