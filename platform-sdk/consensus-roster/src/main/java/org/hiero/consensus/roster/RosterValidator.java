// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.roster;

import com.hedera.hapi.node.base.ServiceEndpoint;
import com.hedera.hapi.node.state.roster.Roster;
import com.hedera.hapi.node.state.roster.RosterEntry;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * A Roster validator.
 */
public final class RosterValidator {

    private RosterValidator() {
    }

    public static void validate(@NonNull final Roster roster) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
