// SPDX-License-Identifier: Apache-2.0
package org.hiero.base.crypto.engine;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.hiero.base.crypto.DigestType;
import org.hiero.base.crypto.Message;

/**
 * Implementation of a message digest provider. This implementation depends on the JCE {@link MessageDigest} providers
 * and supports all algorithms supported by the JVM.
 */
public class DigestProvider extends CachingOperationProvider<Message, Void, byte[], MessageDigest, DigestType> {

    /**
     * Default Constructor.
     */
    public DigestProvider() {
        super();
    }

    @NonNull
    protected byte[] compute(@NonNull final byte[] msg) throws NoSuchAlgorithmException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    protected byte[] compute(@NonNull final byte[] msg, @NonNull final DigestType algorithmType) throws NoSuchAlgorithmException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Computes the result of the cryptographic transformation using the given subset of bytes from the provided
     * message.  This implementation defaults to an SHA-384 message digest and is provided for convenience.
     *
     * @param msg
     * 		the message for which to compute a message digest
     * @param offset
     * 		the starting offset to begin reading
     * @param length
     * 		the total number of bytes to read
     * @param algorithmType
     * 		the message digest algorithm to be used
     * @return the message digest as an array of the raw bytes
     * @throws NoSuchAlgorithmException
     * 		if an implementation of the required algorithm cannot be located or loaded
     */
    @NonNull
    private byte[] compute(@NonNull final byte[] msg, final int offset, final int length, @NonNull final DigestType algorithmType) throws NoSuchAlgorithmException {
        final MessageDigest algorithm = loadAlgorithm(algorithmType);
        return compute(algorithm, msg, offset, length);
    }

    @Override
    @NonNull
    protected MessageDigest handleAlgorithmRequired(@NonNull final DigestType algorithmType) throws NoSuchAlgorithmException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    protected byte[] handleItem(@NonNull final MessageDigest algorithm, @NonNull final DigestType algorithmType, @NonNull final Message item, @NonNull final Void optionalData) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Computes the result of the cryptographic transformation using the given subset of bytes from the provided
     * message.  This implementation defaults to an SHA-384 message digest and is provided for convenience.
     *
     * @param algorithm
     * 		the required algorithm implemented to be used
     * @param msg
     * 		the message for which to compute a message digest
     * @param offset
     * 		the starting offset to begin reading
     * @param length
     * 		the total number of bytes to read
     * @return the message digest as an array of the raw bytes
     */
    @NonNull
    private byte[] compute(@NonNull final MessageDigest algorithm, @NonNull final byte[] msg, final int offset, final int length) {
        algorithm.reset();
        algorithm.update(msg, offset, length);
        return algorithm.digest();
    }
}
