// SPDX-License-Identifier: Apache-2.0
package com.swirlds.state.lifecycle;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Collection;

/**
 * Provided by the application to the {@link Service}, the {@link SchemaRegistry} is used by the
 * {@link Service} to register all of its {@link Schema}s.
 * @param <V> - version type
 */
public interface SchemaRegistry<V> {

    default SchemaRegistry<V> registerAll(@NonNull Schema<V>... schemas) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Register the given {@link Schema}. {@link Schema}s do not need to be registered in order.
     *
     * @param schema The {@link Schema} to register.
     * @return a reference to this registry instance
     */
    SchemaRegistry<V> register(@NonNull Schema<V> schema);

    default SchemaRegistry<V> registerAll(@NonNull Collection<Schema<V>> schemas) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
