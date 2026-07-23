// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.networkadmin.impl;

import com.hedera.node.app.service.networkadmin.NetworkService;
import com.hedera.node.app.service.networkadmin.impl.calculator.GetByKeyFeeCalculator;
import com.hedera.node.app.service.networkadmin.impl.calculator.GetVersionInfoFeeCalculator;
import com.hedera.node.app.service.networkadmin.impl.calculator.TransactionGetReceiptFeeCalculator;
import com.hedera.node.app.service.networkadmin.impl.calculator.TransactionGetRecordFeeCalculator;
import com.hedera.node.app.service.networkadmin.impl.schemas.V0490NetworkSchema;
import com.hedera.node.app.spi.RpcService;
import com.hedera.node.app.spi.fees.QueryFeeCalculator;
import com.swirlds.state.lifecycle.SchemaRegistry;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Set;

/**
 * Standard implementation of the {@link NetworkService} {@link RpcService}.
 */
public final class NetworkServiceImpl implements NetworkService {

    @Override
    public void registerSchemas(@NonNull final SchemaRegistry registry) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<QueryFeeCalculator> queryFeeCalculators() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
