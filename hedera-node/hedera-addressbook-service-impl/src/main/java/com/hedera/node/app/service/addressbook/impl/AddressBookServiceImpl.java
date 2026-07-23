// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.addressbook.impl;

import com.hedera.node.app.service.addressbook.AddressBookService;
import com.hedera.node.app.service.addressbook.impl.calculator.NodeCreateFeeCalculator;
import com.hedera.node.app.service.addressbook.impl.calculator.NodeDeleteFeeCalculator;
import com.hedera.node.app.service.addressbook.impl.calculator.NodeUpdateFeeCalculator;
import com.hedera.node.app.service.addressbook.impl.calculator.RegisteredNodeCreateFeeCalculator;
import com.hedera.node.app.service.addressbook.impl.calculator.RegisteredNodeDeleteFeeCalculator;
import com.hedera.node.app.service.addressbook.impl.calculator.RegisteredNodeUpdateFeeCalculator;
import com.hedera.node.app.service.addressbook.impl.schemas.V053AddressBookSchema;
import com.hedera.node.app.service.addressbook.impl.schemas.V068AddressBookSchema;
import com.hedera.node.app.service.addressbook.impl.schemas.V073AddressBookSchema;
import com.hedera.node.app.spi.RpcService;
import com.hedera.node.app.spi.fees.ServiceFeeCalculator;
import com.swirlds.state.lifecycle.SchemaRegistry;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Set;

/**
 * Standard implementation of the {@link AddressBookService} {@link RpcService}.
 */
public final class AddressBookServiceImpl implements AddressBookService {

    @Override
    public void registerSchemas(@NonNull SchemaRegistry registry) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<ServiceFeeCalculator> serviceFeeCalculators() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
