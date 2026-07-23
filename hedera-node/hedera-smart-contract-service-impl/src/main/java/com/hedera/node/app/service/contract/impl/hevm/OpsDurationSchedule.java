// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.hevm;

import com.hedera.node.config.data.OpsDurationConfig;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public record OpsDurationSchedule(/* The main pricing schedule: the index on the list serves as an op code number */
List<Long> opsDurationByOpCode, /* Fallback gas multiplier for op codes that are missing in opsDurationByOpCode */
long opsGasBasedDurationMultiplier, /* Gas multiplier for precompiles */
long precompileGasBasedDurationMultiplier, /* Gas multiplier for system contracts */
long systemContractGasBasedDurationMultiplier, /* Gas multiplier for account lazy creation (see `ProxyWorldUpdater.tryLazyCreation`) */
long accountLazyCreationOpsDurationMultiplier, /* Denominator for all above multipliers (to be able to configure fractional multipliers) */
long multipliersDenominator) {

    private static final OpsDurationSchedule EMPTY = new OpsDurationSchedule(Collections.nCopies(256, 0L), 0, 0, 0, 0, 1);

    private static final long DEFAULT_MULTIPLIERS_DENOMINATOR = 100;

    public static OpsDurationSchedule empty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static OpsDurationSchedule fromConfig(@NonNull final OpsDurationConfig opsDurationConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long opCodeCost(int opCode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
