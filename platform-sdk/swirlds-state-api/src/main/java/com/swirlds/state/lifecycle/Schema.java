// SPDX-License-Identifier: Apache-2.0
package com.swirlds.state.lifecycle;

import com.hedera.pbj.runtime.Codec;
import com.swirlds.config.api.Configuration;
import com.swirlds.state.spi.ReadableKVState;
import com.swirlds.state.spi.ReadableStates;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Collections;
import java.util.Comparator;
import java.util.Objects;
import java.util.Set;

/**
 * Defines the schema of all states for a specific version of a specific {@link
 * Service} instance. It is necessary to create a new {@link Schema}
 * whenever a new {@link ReadableKVState} is to be created, or an existing one removed, or a
 * migration has to happen. If your service makes use of a forwards and backwards compatible
 * serialization system (such as protobuf), then it is not necessary to define a new {@link Schema}
 * for simple compatible changes to serialization.
 * @param <V> - version type
 */
public abstract class Schema<V> implements Comparable<Schema<V>> {

    /**
     * The version of this schema
     */
    private final V version;

    private final Comparator<V> versionComparator;

    /**
     * Create a new instance
     *
     * @param version The version of this schema
     */
    protected Schema(@NonNull final V version, @NonNull Comparator<V> versionComparator) {
        this.version = Objects.requireNonNull(version);
        this.versionComparator = Objects.requireNonNull(versionComparator);
    }

    @NonNull
    public V getVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @SuppressWarnings("rawtypes")
    public Set<StateDefinition> statesToCreate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @SuppressWarnings("rawtypes")
    public Set<StateDefinition> statesToCreate(@NonNull final Configuration configuration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void migrate(@NonNull final MigrationContext<V> ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Set<Integer> statesToRemove() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void restart(@NonNull final MigrationContext<V> ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int compareTo(Schema<V> o) {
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
