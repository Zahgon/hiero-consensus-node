// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.store;

import static java.util.Objects.requireNonNull;
import com.hedera.node.app.service.entityid.WritableEntityIdStore;
import com.hedera.node.app.spi.api.ServiceApiProvider;
import com.hedera.node.app.spi.fees.NodeFeeAccumulator;
import com.hedera.node.app.spi.store.ReadableStoreFactory;
import com.hedera.node.app.spi.store.StoreFactory;
import com.swirlds.config.api.Configuration;
import com.swirlds.state.State;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Map;

/**
 * Factory for creating stores and service APIs. Default implementation of {@link StoreFactory}.
 */
public class StoreFactoryImpl implements StoreFactory {

    private final ReadableStoreFactory readableStoreFactory;

    private final WritableStoreFactory writableStoreFactory;

    private final ServiceApiFactory serviceApiFactory;

    public static StoreFactory from(@NonNull final State state, @NonNull final String serviceName, @NonNull final Configuration configuration, @NonNull final WritableEntityIdStore writableEntityIdStoreImpl, @NonNull final Map<Class<?>, ServiceApiProvider<?>> apiProviders, @NonNull final NodeFeeAccumulator nodeFeeAccumulator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StoreFactoryImpl(@NonNull final ReadableStoreFactory readableStoreFactory, @NonNull final WritableStoreFactory writableStoreFactory, @NonNull final ServiceApiFactory serviceApiFactory) {
        this.readableStoreFactory = requireNonNull(readableStoreFactory);
        this.writableStoreFactory = requireNonNull(writableStoreFactory);
        this.serviceApiFactory = requireNonNull(serviceApiFactory);
    }

    @NonNull
    @Override
    public <T> T readableStore(@NonNull Class<T> storeInterface) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public <T> T writableStore(@NonNull Class<T> storeInterface) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public <T> T serviceApi(@NonNull Class<T> apiInterface) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ReadableStoreFactory asReadOnly() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
