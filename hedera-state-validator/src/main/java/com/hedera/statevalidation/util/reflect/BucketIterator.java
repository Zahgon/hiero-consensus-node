// SPDX-License-Identifier: Apache-2.0
package com.hedera.statevalidation.util.reflect;

import com.swirlds.merkledb.files.hashmap.ParsedBucket;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Iterator;

/**
 * Provides iteration over entries in a {@link ParsedBucket} by using reflection to access
 * its internal entries list. This utility enables traversal of bucket entries when direct
 * access is not available through the public API.
 */
public final class BucketIterator {

    private final Iterator<ParsedBucket.BucketEntry> iterator;

    public BucketIterator(@NonNull final ParsedBucket bucket) {
        iterator = bucket.getEntries().iterator();
    }

    public boolean hasNext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ParsedBucket.BucketEntry next() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
