// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.roster.internal;

import com.hedera.pbj.runtime.Codec;
import com.hedera.pbj.runtime.io.WritableSequentialData;
import com.hedera.pbj.runtime.io.stream.WritableStreamingData;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.IOException;
import java.security.MessageDigest;
import org.hiero.base.crypto.DigestType;
import org.hiero.base.crypto.Hash;
import org.hiero.base.crypto.HashingOutputStream;

/**
 * A hasher for PBJ records.
 *
 * An instance of this class can be used to hash multiple records sequentially,
 * on a single thread or with external synchronization.
 * The implementation is not thread-safe. The caller code is responsible for synchronization.
 */
public class PbjRecordHasher {

    // The choice of the digest type may be reevaluated in the future based on hashing capabilities of various runtimes
    // (e.g. the EVM.) If necessary, the digest type may become a parameter to this class at that time.
    // However, currently we use the same digest type that is used throughout the majority of this code base.
    private static final DigestType DIGEST_TYPE = DigestType.SHA_384;

    private final MessageDigest digest = DIGEST_TYPE.buildDigest();

    private final WritableSequentialData stream = new WritableStreamingData(new HashingOutputStream(digest));

    @NonNull
    public <T> Hash hash(@NonNull final T record, @NonNull final Codec<T> codec) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
