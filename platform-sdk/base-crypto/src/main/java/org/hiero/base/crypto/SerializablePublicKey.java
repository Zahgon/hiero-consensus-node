// SPDX-License-Identifier: Apache-2.0
package org.hiero.base.crypto;

import static org.hiero.base.utility.CommonUtils.hex;
import com.swirlds.base.utility.ToStringBuilder;
import com.swirlds.logging.legacy.LogMarker;
import java.io.IOException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.EncodedKeySpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import org.hiero.base.io.SelfSerializable;
import org.hiero.base.io.streams.SerializableDataInputStream;
import org.hiero.base.io.streams.SerializableDataOutputStream;

public class SerializablePublicKey implements SelfSerializable {

    private static final long CLASS_ID = 0x2554c14f4f61cd9L;

    private static final int CLASS_VERSION = 2;

    private static final int MAX_KEY_LENGTH = 6_144;

    private static final int MAX_ALG_LENGTH = 10;

    private PublicKey publicKey;

    private KeyType keyType;

    public SerializablePublicKey() {
    }

    public SerializablePublicKey(PublicKey publicKey) {
        if (publicKey == null) {
            // null will not be supported for the time being, or maybe never
            throw new IllegalArgumentException("publicKey must not be null!");
        }
        this.publicKey = publicKey;
        this.keyType = KeyType.getKeyType(publicKey);
    }

    public PublicKey getPublicKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void serialize(SerializableDataOutputStream out) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void deserialize(SerializableDataInputStream in, int version) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PublicKey bytesToPublicKey(byte[] bytes, String keyType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void deserializeVersion0(SerializableDataInputStream in, String algorithm) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getClassId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
