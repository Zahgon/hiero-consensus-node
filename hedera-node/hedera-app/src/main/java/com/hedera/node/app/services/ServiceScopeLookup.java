// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.services;

import com.hedera.hapi.node.transaction.TransactionBody;
import com.hedera.node.app.hints.HintsService;
import com.hedera.node.app.history.HistoryService;
import com.hedera.node.app.records.BlockRecordService;
import com.hedera.node.app.service.addressbook.AddressBookService;
import com.hedera.node.app.service.consensus.ConsensusService;
import com.hedera.node.app.service.contract.ContractService;
import com.hedera.node.app.service.file.FileService;
import com.hedera.node.app.service.networkadmin.FreezeService;
import com.hedera.node.app.service.networkadmin.NetworkService;
import com.hedera.node.app.service.schedule.ScheduleService;
import com.hedera.node.app.service.token.TokenService;
import com.hedera.node.app.service.util.UtilService;
import edu.umd.cs.findbugs.annotations.NonNull;
import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * Provides a mapping from a transaction to the service it belongs to.
 *
 * <p>The initial implementation contains all known mappings hard-coded. In a future version, this will be replaced by a
 * dynamic approach.
 */
@Singleton
public class ServiceScopeLookup {

    private static final String NON_EXISTING_SERVICE = "";

    @Inject
    public ServiceScopeLookup() {
        // dagger
    }

    @NonNull
    public String getServiceName(@NonNull final TransactionBody txBody) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
