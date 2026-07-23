// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.addressbook;

import com.hedera.node.app.spi.RpcService;
import com.hedera.node.app.spi.ServiceFactory;
import com.hedera.pbj.runtime.RpcServiceDefinition;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.ServiceLoader;
import java.util.Set;

/**
 * Implements the HAPI <a
 * href="https://github.com/hashgraph/hedera-protobufs/blob/main/services/address_book_service.proto">Address Book Service</a>.
 */
public interface AddressBookService extends RpcService {

    String NAME = "AddressBookService";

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
    static AddressBookService getInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default int migrationOrder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
