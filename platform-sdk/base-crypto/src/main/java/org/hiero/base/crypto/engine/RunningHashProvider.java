// SPDX-License-Identifier: Apache-2.0
package org.hiero.base.crypto.engine;

import static com.swirlds.logging.legacy.LogMarker.TESTING_EXCEPTIONS;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.base.crypto.DigestType;
import org.hiero.base.crypto.Hash;
import org.hiero.base.crypto.HashBuilder;

/**
 * Calculates and updates a running Hash each time a new RunningHashable is added.
 */
public class RunningHashProvider extends CachingOperationProvider<Hash, Hash, Hash, HashBuilder, DigestType> {

    private static final Logger logger = LogManager.getLogger(RunningHashProvider.class);

    /**
     * A constant log message used to indicate that a {@code null} value was added as a hash which results in a {@link
     * IllegalArgumentException} being thrown.
     */
    private static final String NEW_HASH_NULL = "RunningHashProvider :: newHashToAdd is null";

    /**
     * update the digest using the given hash
     *
     * @param hashBuilder
     * 		for building hash
     * @param hash
     * 		a hash to be digested
     */
    private static void updateForHash(final HashBuilder hashBuilder, final Hash hash) {
        hashBuilder.update(hash.getClassId());
        hashBuilder.update(hash.getVersion());
        hashBuilder.update(hash);
    }

    @Override
    protected HashBuilder handleAlgorithmRequired(DigestType algorithmType) throws NoSuchAlgorithmException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Hash handleItem(final HashBuilder hashBuilder, final DigestType algorithmType, final Hash runningHash, Hash newHashToAdd) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Hash compute(final Hash runningHash, final Hash newHashToAdd, final DigestType algorithmType) throws NoSuchAlgorithmException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
