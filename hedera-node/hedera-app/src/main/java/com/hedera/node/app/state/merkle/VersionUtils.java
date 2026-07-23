// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.state.merkle;

import static com.hedera.hapi.util.HapiUtils.SEMANTIC_VERSION_COMPARATOR;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.SemanticVersion;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;

/**
 * A utility class for version comparisons.
 */
public class VersionUtils {

    private VersionUtils() {
        throw new UnsupportedOperationException("Utility Class");
    }

    public static boolean isSameVersion(@Nullable final SemanticVersion a, @Nullable final SemanticVersion b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean alreadyIncludesStateDefs(@Nullable final SemanticVersion stateVersion, @NonNull final SemanticVersion schemaVersion) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isSoOrdered(@Nullable final SemanticVersion maybeBefore, @Nullable final SemanticVersion maybeAfter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
