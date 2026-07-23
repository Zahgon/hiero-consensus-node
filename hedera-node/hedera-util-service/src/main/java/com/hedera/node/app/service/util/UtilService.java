// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.util;

import com.hedera.node.app.spi.RpcService;
import com.hedera.node.app.spi.ServiceFactory;
import com.hedera.pbj.runtime.RpcServiceDefinition;
import com.swirlds.state.lifecycle.SchemaRegistry;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.ServiceLoader;
import java.util.Set;

/**
 * Implements the HAPI <a
 * href="https://github.com/hashgraph/hedera-protobufs/blob/main/services/util_service.proto">Util
 * Service</a>.
 */
public interface UtilService extends RpcService {

    String NAME = "UtilService";

    @NonNull
    @Override
    default String getServiceName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    default Set<RpcServiceDefinition> rpcDefinitions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    static UtilService getInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default void registerSchemas(@NonNull SchemaRegistry registry) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
