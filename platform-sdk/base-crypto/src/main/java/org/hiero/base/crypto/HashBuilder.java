// SPDX-License-Identifier: Apache-2.0
package org.hiero.base.crypto;

import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.swirlds.logging.legacy.LogMarker;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Instant;
import java.util.Objects;

public class HashBuilder {

    private MessageDigest digest;

    private DigestType digestType;

    public HashBuilder(final MessageDigest digest) {
        if (digest == null) {
            throw new IllegalArgumentException("digest");
        }
        this.digest = digest;
        detectDigestType();
    }

    public HashBuilder(final DigestType digestType) {
        if (digestType == null) {
            throw new IllegalArgumentException("digestType");
        }
        this.digestType = digestType;
        initializeDigest();
    }

    public HashBuilder update(long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HashBuilder update(int n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HashBuilder update(byte[] t, int offset, int length) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HashBuilder update(Instant i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HashBuilder update(byte[][] t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HashBuilder update(byte[] t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HashBuilder update(final Bytes bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HashBuilder update(final Hash hash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HashBuilder updateRaw(final byte[] data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HashBuilder reset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Hash build() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * initializes the digest object
     */
    private void initializeDigest() {
        try {
            digest = MessageDigest.getInstance(digestType.algorithmName());
        } catch (NoSuchAlgorithmException ex) {
            throw new CryptographyException(ex, LogMarker.EXCEPTION);
        }
    }

    /**
     * checks whether the digestType is valid
     */
    private void detectDigestType() {
        for (DigestType t : DigestType.values()) {
            if (Objects.equals(t.algorithmName(), digest.getAlgorithm())) {
                digestType = t;
                break;
            }
        }
        if (digestType == null) {
            throw new InvalidDigestTypeException(digest.getAlgorithm());
        }
    }
}
