// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.networkadmin;

import com.hedera.node.app.spi.RpcService;
import com.hedera.node.app.spi.ServiceFactory;
import com.hedera.pbj.runtime.RpcServiceDefinition;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.ServiceLoader;
import java.util.Set;

/**
 * Implements the HAPI <a
 * href="https://github.com/hashgraph/hedera-protobufs/blob/main/services/freeze_service.proto">Freeze
 * Service</a>.
 */
public interface FreezeService extends RpcService {

    String NAME = "FreezeService";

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
    static FreezeService getInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
