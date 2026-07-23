// SPDX-License-Identifier: Apache-2.0
package com.swirlds.state.lifecycle;

import static java.util.Objects.requireNonNull;
import com.swirlds.config.api.Configuration;
import com.swirlds.state.spi.WritableStates;
import edu.umd.cs.findbugs.annotations.NonNull;

/**
 * A definition of an interface that will be implemented by each conceptual "service" like
 * crypto-service, token-service etc.,
 */
public interface Service {

    default int migrationOrder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the name of the application state. This name must be unique for each state type deployed on the
     * application.
     *
     * @return the name
     */
    @NonNull
    String getServiceName();

    /**
     * Registers the schemas this application state really uses with the given {@link SchemaRegistry}.
     *
     * @param registry the registry to register the schemas with
     */
    void registerSchemas(@NonNull SchemaRegistry registry);

    default boolean doGenesisSetup(@NonNull final WritableStates writableStates, @NonNull final Configuration configuration, final int networkSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean doGenesisSetup(@NonNull final WritableStates writableStates, @NonNull final Configuration configuration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
