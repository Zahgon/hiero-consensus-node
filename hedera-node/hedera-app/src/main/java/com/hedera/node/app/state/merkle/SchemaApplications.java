// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.state.merkle;

import static com.hedera.node.app.state.merkle.SchemaApplicationType.MIGRATION;
import static com.hedera.node.app.state.merkle.SchemaApplicationType.RESTART;
import static com.hedera.node.app.state.merkle.SchemaApplicationType.STATE_DEFINITIONS;
import static com.hedera.node.app.state.merkle.VersionUtils.alreadyIncludesStateDefs;
import static com.hedera.node.app.state.merkle.VersionUtils.isSameVersion;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.SemanticVersion;
import com.swirlds.config.api.Configuration;
import com.swirlds.state.State;
import com.swirlds.state.lifecycle.Schema;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.EnumSet;
import java.util.Set;

/**
 * Analyzes the ways in which the {@link MerkleSchemaRegistry} should apply a {@link Schema}
 * to the {@link State}.
 *
 * @see SchemaApplicationType
 */
public class SchemaApplications {

    public Set<SchemaApplicationType> computeApplications(@Nullable final SemanticVersion deserializedVersion, @NonNull final SemanticVersion latestVersion, @NonNull final Schema<SemanticVersion> schema, @NonNull final Configuration config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean hasStateDefinitions(@NonNull final Schema<?> schema, @NonNull final Configuration config) {
        return !schema.statesToCreate(config).isEmpty() || !schema.statesToRemove().isEmpty();
    }
}
