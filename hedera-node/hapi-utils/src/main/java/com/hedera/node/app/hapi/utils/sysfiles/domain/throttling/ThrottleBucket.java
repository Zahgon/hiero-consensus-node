// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.utils.sysfiles.domain.throttling;

import static com.hedera.node.app.hapi.utils.sysfiles.domain.throttling.HapiThrottleUtils.lcm;
import static com.hedera.node.app.hapi.utils.sysfiles.validation.ErrorCodeUtils.exceptionMsgFor;
import static com.hederahashgraph.api.proto.java.ResponseCodeEnum.BUCKET_CAPACITY_OVERFLOW;
import static com.hederahashgraph.api.proto.java.ResponseCodeEnum.BUCKET_HAS_NO_THROTTLE_GROUPS;
import static com.hederahashgraph.api.proto.java.ResponseCodeEnum.NODE_CAPACITY_NOT_SUFFICIENT_FOR_OPERATION;
import static com.hederahashgraph.api.proto.java.ResponseCodeEnum.OPERATION_REPEATED_IN_BUCKET_GROUPS;
import static com.hederahashgraph.api.proto.java.ResponseCodeEnum.THROTTLE_GROUP_HAS_ZERO_OPS_PER_SEC;
import static java.util.Collections.disjoint;
import com.hedera.node.app.hapi.utils.throttles.BucketThrottle;
import com.hedera.node.app.hapi.utils.throttles.DeterministicThrottle;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.apache.commons.lang3.tuple.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class ThrottleBucket<E extends Enum<E>> {

    private static final Logger log = LogManager.getLogger(ThrottleBucket.class);

    private static final String BUCKET_PREFIX = "Bucket ";

    private int burstPeriod;

    private long burstPeriodMs;

    private String name;

    private List<ThrottleGroup<E>> throttleGroups = new ArrayList<>();

    private boolean highVolume;

    public ThrottleBucket() {
        // Needed by Jackson
    }

    public ThrottleBucket(long burstPeriodMs, String name, List<ThrottleGroup<E>> throttleGroups) {
        this(burstPeriodMs, name, throttleGroups, false);
    }

    public ThrottleBucket(long burstPeriodMs, String name, List<ThrottleGroup<E>> throttleGroups, boolean highVolume) {
        this.burstPeriodMs = burstPeriodMs;
        this.name = name;
        this.throttleGroups = throttleGroups;
        this.highVolume = highVolume;
    }

    public long getBurstPeriodMs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBurstPeriodMs(final long burstPeriodMs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getBurstPeriod() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBurstPeriod(final int burstPeriod) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setName(final String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ThrottleGroup<E>> getThrottleGroups() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setThrottleGroups(List<ThrottleGroup<E>> throttleGroups) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isHighVolume() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setHighVolume(final boolean highVolume) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Pair<DeterministicThrottle, List<Pair<E, Integer>>> asThrottleMapping(final long capacitySplit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private long logicalMtps() {
        try {
            return requiredLogicalMilliTpsToAccommodateAllGroups();
        } catch (ArithmeticException overflow) {
            throw new IllegalStateException(exceptionMsgFor(BUCKET_CAPACITY_OVERFLOW, BUCKET_PREFIX + name + " overflows with given throttle groups!"));
        }
    }

    private Pair<DeterministicThrottle, List<Pair<E, Integer>>> mappingWith(final long mtps, final long capacitySplit) {
        final var throttle = throttleFor(mtps, capacitySplit);
        final var totalCapacityUnits = throttle.capacity();
        final Set<E> seenSoFar = new HashSet<>();
        final List<Pair<E, Integer>> opsReqs = new ArrayList<>();
        for (final var throttleGroup : throttleGroups) {
            updateOpsReqs(capacitySplit, mtps, totalCapacityUnits, throttleGroup, seenSoFar, opsReqs);
        }
        return Pair.of(throttle, opsReqs);
    }

    private void updateOpsReqs(final long capacitySplit, final long mtps, final long totalCapacity, final ThrottleGroup<E> group, final Set<E> seenSoFar, final List<Pair<E, Integer>> opsReqs) {
        final var opsReq = (int) (mtps / group.impliedMilliOpsPerSec());
        final var capacityReq = DeterministicThrottle.capacityRequiredFor(opsReq);
        if (capacityReq < 0 || capacityReq > totalCapacity) {
            throw new IllegalStateException(exceptionMsgFor(NODE_CAPACITY_NOT_SUFFICIENT_FOR_OPERATION, BUCKET_PREFIX + name + " contains an unsatisfiable milliOpsPerSec with " + capacitySplit + " nodes!"));
        }
        final var functions = group.getOperations();
        if (disjoint(seenSoFar, functions)) {
            final Set<E> listedSoFar = new HashSet<>();
            for (final var function : functions) {
                if (!listedSoFar.contains(function)) {
                    opsReqs.add(Pair.of(function, opsReq));
                    listedSoFar.add(function);
                }
            }
            seenSoFar.addAll(functions);
        } else {
            throw new IllegalStateException(exceptionMsgFor(OPERATION_REPEATED_IN_BUCKET_GROUPS, BUCKET_PREFIX + name + " assigns an operation to multiple groups!"));
        }
    }

    private DeterministicThrottle throttleFor(final long mtps, final long capacitySplit) {
        try {
            final var effBurstPeriodMs = autoScaledBurstPeriodMs(capacitySplit);
            return DeterministicThrottle.withMtpsAndBurstPeriodMsNamed(mtpsSplitBy(mtps, capacitySplit), effBurstPeriodMs, name);
        } catch (final IllegalArgumentException unsatisfiable) {
            if (unsatisfiable.getMessage().startsWith("Cannot free")) {
                throw new IllegalStateException(exceptionMsgFor(BUCKET_CAPACITY_OVERFLOW, BUCKET_PREFIX + name + " overflows with given throttle groups!"));
            } else {
                throw new IllegalStateException(exceptionMsgFor(NODE_CAPACITY_NOT_SUFFICIENT_FOR_OPERATION, BUCKET_PREFIX + name + " contains an unsatisfiable milliOpsPerSec with " + capacitySplit + " nodes!"));
            }
        }
    }

    long autoScaledBurstPeriodMs(final long capacitySplit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private long mtpsSplitBy(final long mtps, final long splitFactor) {
        return Math.max(1, mtps / splitFactor);
    }

    public static long quotientRoundedUp(final long lhs, final long rhs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void assertMinimalOpsPerSec() {
        for (final var group : throttleGroups) {
            if (group.impliedMilliOpsPerSec() == 0) {
                throw new IllegalStateException(exceptionMsgFor(THROTTLE_GROUP_HAS_ZERO_OPS_PER_SEC, BUCKET_PREFIX + name + " contains a group with zero milliOpsPerSec!"));
            }
        }
    }

    private long requiredLogicalMilliTpsToAccommodateAllGroups() {
        var lcm = throttleGroups.get(0).impliedMilliOpsPerSec();
        for (int i = 1, n = throttleGroups.size(); i < n; i++) {
            lcm = lcm(lcm, throttleGroups.get(i).impliedMilliOpsPerSec());
        }
        return lcm;
    }

    public long impliedBurstPeriodMs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
