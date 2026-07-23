// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.utils.sysfiles.domain;

import com.google.common.primitives.Longs;
import com.hedera.node.app.hapi.utils.sysfiles.ParsingUtils;
import java.util.Arrays;
import org.hiero.base.utility.CommonUtils;

public record KnownBlockValues(byte[] hash, long number) {

    private static final int KECCAK256_HASH_LENGTH = 32;

    public static final KnownBlockValues MISSING_BLOCK_VALUES = new KnownBlockValues(new byte[0], 0);

    public static KnownBlockValues from(final String literal) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isMissing() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(final Object other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
