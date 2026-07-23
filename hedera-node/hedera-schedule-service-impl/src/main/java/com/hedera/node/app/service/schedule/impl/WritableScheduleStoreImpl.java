// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.schedule.impl;

import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.ScheduleID;
import com.hedera.hapi.node.base.Timestamp;
import com.hedera.hapi.node.base.TimestampSeconds;
import com.hedera.hapi.node.state.primitives.ProtoBytes;
import com.hedera.hapi.node.state.schedule.Schedule;
import com.hedera.hapi.node.state.schedule.ScheduledCounts;
import com.hedera.hapi.node.state.schedule.ScheduledOrder;
import com.hedera.hapi.node.state.throttles.ThrottleUsageSnapshots;
import com.hedera.node.app.hapi.utils.EntityType;
import com.hedera.node.app.service.entityid.WritableEntityCounters;
import com.hedera.node.app.service.schedule.WritableScheduleStore;
import com.hedera.node.app.service.schedule.impl.schemas.V0490ScheduleSchema;
import com.hedera.node.app.service.schedule.impl.schemas.V0570ScheduleSchema;
import com.swirlds.state.spi.WritableKVState;
import com.swirlds.state.spi.WritableStates;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.time.Instant;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * A writable store that wraps a writable key-value state and supports operations required to create or update
 * schedule objects as a result of ScheduleCreate, ScheduleSign, or ScheduleDelete transactions.
 */
public class WritableScheduleStoreImpl extends ReadableScheduleStoreImpl implements WritableScheduleStore {

    private static final Logger logger = LogManager.getLogger(WritableScheduleStoreImpl.class);

    private final WritableKVState<ScheduleID, Schedule> schedulesByIdMutable;

    private final WritableKVState<ProtoBytes, ScheduleID> scheduleIdByEqualityMutable;

    private final WritableKVState<TimestampSeconds, ScheduledCounts> scheduleCountsMutable;

    private final WritableKVState<TimestampSeconds, ThrottleUsageSnapshots> scheduleUsagesMutable;

    private final WritableKVState<ScheduledOrder, ScheduleID> scheduleOrdersMutable;

    private final WritableEntityCounters entityCounters;

    /**
     * Create a new {@link WritableScheduleStoreImpl} instance.
     *
     * @param states The state to use.
     */
    public WritableScheduleStoreImpl(@NonNull final WritableStates states, final WritableEntityCounters entityCounters) {
        super(states, entityCounters);
        schedulesByIdMutable = states.get(V0490ScheduleSchema.SCHEDULES_BY_ID_STATE_ID);
        scheduleCountsMutable = states.get(V0570ScheduleSchema.SCHEDULED_COUNTS_STATE_ID);
        scheduleOrdersMutable = states.get(V0570ScheduleSchema.SCHEDULED_ORDERS_STATE_ID);
        scheduleUsagesMutable = states.get(V0570ScheduleSchema.SCHEDULED_USAGES_STATE_ID);
        scheduleIdByEqualityMutable = states.get(V0570ScheduleSchema.SCHEDULE_ID_BY_EQUALITY_STATE_ID);
        this.entityCounters = entityCounters;
    }

    @Override
    @NonNull
    public Schedule delete(@Nullable final ScheduleID scheduleId, @NonNull final Instant consensusTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void put(@NonNull final Schedule schedule) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void putAndIncrementCount(@NonNull final Schedule schedule) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean purgeByOrder(@NonNull final ScheduledOrder order) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void trackUsage(final long consensusSecond, @NonNull final ThrottleUsageSnapshots usageSnapshots) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void purgeExpiredRangeClosed(final long start, final long end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Purge a schedule from the store.
     *
     * @param scheduleId             The ID of the schedule to purge
     */
    private void purge(@NonNull final ScheduleID scheduleId) {
        final var schedule = schedulesByIdMutable.get(scheduleId);
        if (schedule != null) {
            final ProtoBytes hash = new ProtoBytes(ScheduleStoreUtility.calculateBytesHash(schedule));
            scheduleIdByEqualityMutable.remove(hash);
        } else {
            logger.error("Schedule {} not found in state schedulesByIdMutable.", scheduleId);
        }
        schedulesByIdMutable.remove(scheduleId);
        entityCounters.decrementEntityTypeCounter(EntityType.SCHEDULE);
        logger.debug("Purging expired schedule {} from state.", scheduleId);
    }

    @NonNull
    private Schedule markDeleted(final Schedule schedule, final Instant consensusTime) {
        final Timestamp consensusTimestamp = new Timestamp(consensusTime.getEpochSecond(), consensusTime.getNano());
        return new Schedule(schedule.scheduleId(), true, schedule.executed(), schedule.waitForExpiry(), schedule.memo(), schedule.schedulerAccountId(), schedule.payerAccountId(), schedule.adminKey(), schedule.scheduleValidStart(), schedule.providedExpirationSecond(), schedule.calculatedExpirationSecond(), consensusTimestamp, schedule.scheduledTransaction(), schedule.originalCreateTransaction(), schedule.signatories());
    }
}
