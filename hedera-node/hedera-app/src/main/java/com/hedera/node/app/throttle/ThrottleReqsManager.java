// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.throttle;

import com.hedera.node.app.hapi.utils.sysfiles.domain.throttling.ScaleFactor;
import com.hedera.node.app.hapi.utils.throttles.BucketThrottle;
import com.hedera.node.app.hapi.utils.throttles.DeterministicThrottle;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;
import org.apache.commons.lang3.tuple.Pair;

/**
 * Manages a set of throttles and their requirements.
 * This enforces all required buckets per function must pass.
 */
public class ThrottleReqsManager {

    private final boolean[] passedReq;

    private final List<Pair<DeterministicThrottle, Integer>> allReqs;

    public ThrottleReqsManager(List<Pair<DeterministicThrottle, Integer>> allReqs) {
        this.allReqs = allReqs;
        passedReq = new boolean[allReqs.size()];
    }

    public boolean allReqsMetAt(Instant now, @Nullable final List<ThrottleUsage> throttleUsages) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean allReqsMetAt(Instant now, int nTransactions, ScaleFactor scaleFactor, @Nullable final List<ThrottleUsage> throttleUsages) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void undoClaimedReqsFor(int nTransactions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean allVerboseReqsMetAt(Instant now, int nTransactions, ScaleFactor scaleFactor, @Nullable final List<ThrottleUsage> throttleUsages) {
        var allPassed = true;
        for (int i = 0; i < passedReq.length; i++) {
            var req = allReqs.get(i);
            var opsRequired = req.getRight();
            if (scaleFactor != null) {
                opsRequired = scaleFactor.scaling(nTransactions * opsRequired);
            }
            passedReq[i] = req.getLeft().allow(opsRequired, now);
            if (throttleUsages != null && passedReq[i]) {
                throttleUsages.add(new DeterministicThrottleUsage(req.getLeft(), opsRequired));
            }
            allPassed &= passedReq[i];
        }
        return allPassed;
    }

    public List<DeterministicThrottle> managedThrottles() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String asReadableRequirements() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String readable(Pair<DeterministicThrottle, Integer> req) {
        var throttle = req.getLeft();
        return approximateTps(req.getRight(), throttle.mtps()) + " tps (" + throttle.name() + ")";
    }

    private String approximateTps(int logicalTpsReq, long bucketMtps) {
        return String.format("%.2f", (1.0 * bucketMtps) / 1000.0 / logicalTpsReq);
    }
}
