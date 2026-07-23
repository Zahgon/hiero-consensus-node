// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.fees.usage.file;

import static com.hedera.node.app.hapi.fees.usage.file.FileOpsUsage.asKey;
import static com.hedera.node.app.hapi.utils.fee.FeeBuilder.getAccountKeyStorageSize;
import com.hederahashgraph.api.proto.java.KeyList;
import java.nio.charset.StandardCharsets;

public class ExtantFileContext {

    private final long currentSize;

    private final long currentExpiry;

    private final String currentMemo;

    private final KeyList currentWacl;

    private ExtantFileContext(final ExtantFileContext.Builder builder) {
        currentMemo = builder.currentMemo;
        currentSize = builder.currentSize;
        currentExpiry = builder.currentExpiry;
        currentWacl = builder.currentWacl;
    }

    public long currentNonBaseSb() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long currentSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long currentExpiry() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String currentMemo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public KeyList currentWacl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder newBuilder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Builder {

        private static final int SIZE_MASK = 1 << 0;

        private static final int EXPIRY_MASK = 1 << 1;

        private static final int MEMO_MASK = 1 << 2;

        private static final int WACL_MASK = 1 << 3;

        private static final int ALL_FIELDS_MASK = SIZE_MASK | EXPIRY_MASK | MEMO_MASK | WACL_MASK;

        private int mask = 0;

        private long currentSize;

        private long currentExpiry;

        private String currentMemo;

        private KeyList currentWacl;

        private Builder() {
        }

        public ExtantFileContext build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public ExtantFileContext.Builder setCurrentSize(final long currentSize) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public ExtantFileContext.Builder setCurrentExpiry(final long currentExpiry) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public ExtantFileContext.Builder setCurrentMemo(final String currentMemo) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public ExtantFileContext.Builder setCurrentWacl(final KeyList currentWacl) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
