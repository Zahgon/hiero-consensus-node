// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.fees.usage.schedule;

import static com.hedera.node.app.hapi.fees.usage.schedule.entities.ScheduleEntitySizes.SCHEDULE_ENTITY_SIZES;
import static com.hedera.node.app.hapi.utils.fee.FeeBuilder.BASIC_ENTITY_ID_SIZE;
import static com.hedera.node.app.hapi.utils.fee.FeeBuilder.BASIC_RICH_INSTANT_SIZE;
import static com.hedera.node.app.hapi.utils.fee.FeeBuilder.BASIC_TX_ID_SIZE;
import static com.hedera.node.app.hapi.utils.fee.FeeBuilder.BOOL_SIZE;
import static com.hedera.node.app.hapi.utils.fee.FeeBuilder.getAccountKeyStorageSize;
import com.hederahashgraph.api.proto.java.Key;
import com.hederahashgraph.api.proto.java.SchedulableTransactionBody;
import java.nio.charset.StandardCharsets;

public class ExtantScheduleContext {

    static final long METADATA_SIZE = /* The schedule id, the scheduling account, and the responsible payer */
    3 * BASIC_ENTITY_ID_SIZE + /* The expiration time */
    BASIC_RICH_INSTANT_SIZE + /* The scheduled transaction id */
    BASIC_TX_ID_SIZE + BOOL_SIZE;

    private final int numSigners;

    private final Key adminKey;

    private final String memo;

    private final boolean resolved;

    private final SchedulableTransactionBody scheduledTxn;

    private ExtantScheduleContext(final ExtantScheduleContext.Builder builder) {
        resolved = builder.resolved;
        numSigners = builder.numSigners;
        memo = builder.memo;
        adminKey = builder.adminKey;
        scheduledTxn = builder.scheduledTxn;
    }

    public long nonBaseRb() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Key adminKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int numSigners() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String memo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isResolved() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SchedulableTransactionBody scheduledTxn() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ExtantScheduleContext.Builder newBuilder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Builder {

        private static final int IS_RESOLVED_MASK = 1 << 0;

        private static final int SCHEDULED_TXN_MASK = 1 << 1;

        private static final int MEMO_MASK = 1 << 2;

        private static final int ADMIN_KEY_MASK = 1 << 3;

        private static final int NUM_SIGNERS_MASK = 1 << 4;

        private static final int ALL_FIELDS_MASK = NUM_SIGNERS_MASK | SCHEDULED_TXN_MASK | MEMO_MASK | ADMIN_KEY_MASK | IS_RESOLVED_MASK;

        private int mask = 0;

        private int numSigners;

        private Key adminKey;

        private String memo;

        private boolean resolved;

        private SchedulableTransactionBody scheduledTxn;

        private Builder() {
        }

        public ExtantScheduleContext build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public ExtantScheduleContext.Builder setNumSigners(final int numSigners) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public ExtantScheduleContext.Builder setScheduledTxn(final SchedulableTransactionBody scheduledTxn) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public ExtantScheduleContext.Builder setMemo(final String memo) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public ExtantScheduleContext.Builder setAdminKey(final Key adminKey) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public ExtantScheduleContext.Builder setNoAdminKey() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public ExtantScheduleContext.Builder setResolved(final boolean flag) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
