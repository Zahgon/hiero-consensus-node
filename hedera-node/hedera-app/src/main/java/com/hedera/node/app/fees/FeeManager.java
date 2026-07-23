// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.fees;

import static com.hedera.hapi.node.base.HederaFunctionality.CONTRACT_CALL;
import static com.hedera.hapi.node.base.HederaFunctionality.FREEZE;
import static com.hedera.hapi.node.base.HederaFunctionality.GET_ACCOUNT_DETAILS;
import static com.hedera.hapi.node.base.HederaFunctionality.HOOK_STORE;
import static com.hedera.hapi.node.base.HederaFunctionality.NETWORK_GET_EXECUTION_TIME;
import static com.hedera.hapi.node.base.HederaFunctionality.TOKEN_GET_ACCOUNT_NFT_INFOS;
import static com.hedera.hapi.node.base.HederaFunctionality.TOKEN_GET_NFT_INFOS;
import static com.hedera.hapi.node.base.HederaFunctionality.TRANSACTION_GET_FAST_RECORD;
import static com.hedera.hapi.node.base.ResponseCodeEnum.SUCCESS;
import static com.hedera.node.app.hapi.utils.fee.FeeBuilder.FEE_DIVISOR_FACTOR;
import static java.util.Objects.requireNonNull;
import static org.hiero.hapi.fees.FeeScheduleUtils.isValid;
import com.hedera.hapi.node.base.CurrentAndNextFeeSchedule;
import com.hedera.hapi.node.base.FeeComponents;
import com.hedera.hapi.node.base.FeeData;
import com.hedera.hapi.node.base.FeeSchedule;
import com.hedera.hapi.node.base.HederaFunctionality;
import com.hedera.hapi.node.base.Key;
import com.hedera.hapi.node.base.ResponseCodeEnum;
import com.hedera.hapi.node.base.SubType;
import com.hedera.hapi.node.base.TransactionFeeSchedule;
import com.hedera.hapi.node.transaction.TransactionBody;
import com.hedera.node.app.fees.congestion.CongestionMultipliers;
import com.hedera.node.app.spi.fees.FeeCalculator;
import com.hedera.node.app.spi.fees.QueryFeeCalculator;
import com.hedera.node.app.spi.fees.ServiceFeeCalculator;
import com.hedera.node.app.spi.fees.SimpleFeeCalculator;
import com.hedera.node.app.spi.store.ReadableStoreFactory;
import com.hedera.pbj.runtime.ParseException;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.nio.BufferUnderflowException;
import java.time.Instant;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Singleton;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Creates {@link FeeCalculator} instances based on the current fee schedule. Whenever the fee schedule is updated,
 * the {@link #update(Bytes)} method should be called. Until updated, the fee schedule will be empty, which will
 * manifest as errors in attempting to execute a given transaction (a transaction without an entry in the fee schedule
 * cannot be executed).
 */
@Singleton
public final class FeeManager {

    private static final Logger logger = LogManager.getLogger(FeeManager.class);

    private org.hiero.hapi.support.fees.FeeSchedule simpleFeesSchedule;

    private volatile SimpleFeeCalculator simpleFeeCalculator;

    private final Set<ServiceFeeCalculator> serviceFeeCalculators;

    private final Set<QueryFeeCalculator> queryFeeCalculators;

    private record Entry(HederaFunctionality function, SubType subType) {
    }

    private static final long DEFAULT_FEE = 100_000L;

    /**
     * A set of operations that we do not expect to find the fee schedule. These include
     * privileged operations (which are either rejected at ingest or not charged fees at
     * consensus); and unsupported queries that are never answered.
     */
    private static final Set<HederaFunctionality> INAPPLICABLE_OPERATIONS = EnumSet.of(FREEZE, GET_ACCOUNT_DETAILS, NETWORK_GET_EXECUTION_TIME, TRANSACTION_GET_FAST_RECORD, TOKEN_GET_NFT_INFOS, TOKEN_GET_ACCOUNT_NFT_INFOS);

    private static final FeeComponents DEFAULT_FEE_COMPONENTS = FeeComponents.newBuilder().min(DEFAULT_FEE).max(DEFAULT_FEE).build();

    private static final FeeData DEFAULT_FEE_DATA = FeeData.newBuilder().networkdata(DEFAULT_FEE_COMPONENTS).nodedata(DEFAULT_FEE_COMPONENTS).servicedata(DEFAULT_FEE_COMPONENTS).build();

    /**
     * The current fee schedule, cached for speed.
     */
    private Map<Entry, FeeData> currentFeeDataMap = Collections.emptyMap();

    /**
     * The next fee schedule, cached for speed.
     */
    private Map<Entry, FeeData> nextFeeDataMap = Collections.emptyMap();

    /**
     * The expiration time of the "current" fee schedule, in consensus seconds since the epoch, cached for speed.
     */
    private long currentScheduleExpirationSeconds;

    /**
     * The exchange rate manager to use for the current rate
     */
    private final ExchangeRateManager exchangeRateManager;

    private final CongestionMultipliers congestionMultipliers;

    @Inject
    public FeeManager(@NonNull final ExchangeRateManager exchangeRateManager, @NonNull CongestionMultipliers congestionMultipliers, @NonNull Set<ServiceFeeCalculator> serviceFeeCalculators, @NonNull Set<QueryFeeCalculator> queryFeeCalculators) {
        this.exchangeRateManager = requireNonNull(exchangeRateManager);
        this.congestionMultipliers = requireNonNull(congestionMultipliers);
        this.serviceFeeCalculators = requireNonNull(serviceFeeCalculators);
        this.queryFeeCalculators = requireNonNull(queryFeeCalculators);
    }

    public ResponseCodeEnum update(@NonNull final Bytes bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized ResponseCodeEnum updateSimpleFees(@NonNull final Bytes bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public FeeCalculator createFeeCalculator(@Nullable final TransactionBody txBody, @Nullable final Key payerKey, @Nullable HederaFunctionality functionality, final int numVerifications, final int signatureMapSize, @NonNull final Instant consensusTime, @NonNull final SubType subType, final boolean isInternalDispatch, final ReadableStoreFactory storeFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long congestionMultiplierFor(@NonNull final TransactionBody body, @NonNull final HederaFunctionality functionality, @NonNull final ReadableStoreFactory storeFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public FeeCalculator createFeeCalculator(@NonNull final HederaFunctionality functionality, @NonNull final Instant consensusTime, @NonNull final ReadableStoreFactory storeFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public FeeData getFeeData(@NonNull HederaFunctionality functionality, @NonNull Instant consensusTime, @NonNull SubType subType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getGasPriceInTinyCents(@NonNull final Instant consensusTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public ExchangeRateManager getExchangeRateManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Used during {@link #update(Bytes)} to populate the fee data map based on the configuration.
     *
     * @param feeDataMap The map to populate.
     * @param feeSchedule The fee schedule to use.
     */
    private void populateFeeDataMap(@NonNull final Map<Entry, FeeData> feeDataMap, @NonNull final List<TransactionFeeSchedule> feeSchedule) {
        feeSchedule.forEach(t -> {
            if (!t.fees().isEmpty()) {
                for (final var feeData : t.fees()) {
                    feeDataMap.put(new Entry(t.hederaFunctionality(), feeData.subType()), feeData);
                }
            } else if (t.hasFeeData()) {
                feeDataMap.put(new Entry(t.hederaFunctionality(), SubType.DEFAULT), t.feeDataOrThrow());
            } else {
                logger.warn("Neither `fees` nor `feeData` specified for transaction type {}, ignoring it.", t.hederaFunctionality());
            }
        });
    }

    @NonNull
    public SimpleFeeCalculator getSimpleFeeCalculator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
