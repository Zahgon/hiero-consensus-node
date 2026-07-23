// SPDX-License-Identifier: Apache-2.0
package com.hedera.statevalidation.validator;

import static com.hedera.statevalidation.util.ConfigUtils.getVirtualMapValueParseMaxSizeBytes;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.state.token.Account;
import com.hedera.node.app.service.entityid.EntityIdService;
import com.hedera.node.app.service.entityid.ReadableEntityIdStore;
import com.hedera.node.app.service.entityid.impl.ReadableEntityIdStoreImpl;
import com.hedera.node.app.service.token.impl.TokenServiceImpl;
import com.hedera.node.app.service.token.impl.schemas.V0490TokenSchema;
import com.hedera.pbj.runtime.Codec;
import com.hedera.pbj.runtime.ParseException;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.hedera.statevalidation.validator.util.ValidationException;
import com.swirlds.state.merkle.StateKeyUtils;
import com.swirlds.state.merkle.StateValue;
import com.swirlds.state.merkle.VirtualMapState;
import com.swirlds.state.spi.ReadableKVState;
import com.swirlds.virtualmap.VirtualMap;
import com.swirlds.virtualmap.datasource.VirtualLeafBytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * @see LeafBytesValidator
 */
public class AccountAndSupplyValidator implements LeafBytesValidator {

    private static final Logger log = LogManager.getLogger(AccountAndSupplyValidator.class);

    public static final String ACCOUNT_GROUP = "account";

    // 1_000_000_000 tiny bar  = 1 h
    // https://help.hedera.com/hc/en-us/articles/360000674317-What-are-the-official-HBAR-cryptocurrency-denominations-
    // https://help.hedera.com/hc/en-us/articles/360000665518-What-is-the-total-supply-of-HBAR-
    private final long TOTAL_tHBAR_SUPPLY = 5_000_000_000_000_000_000L;

    private final AtomicLong accountsCreated = new AtomicLong(0L);

    private final AtomicLong totalBalance = new AtomicLong(0L);

    private final AtomicLong invalidAccountBalanceCount = new AtomicLong(0);

    private long numAccounts;

    @Override
    @NonNull
    public String getGroup() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void initialize(@NonNull final VirtualMapState state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void processLeafBytes(long dataLocation, @NonNull final VirtualLeafBytes<?> leafBytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void validate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
