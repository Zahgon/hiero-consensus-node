// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.fees;

import static java.math.BigInteger.valueOf;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.FileID;
import com.hedera.hapi.node.base.ResponseCodeEnum;
import com.hedera.hapi.node.transaction.ExchangeRate;
import com.hedera.hapi.node.transaction.ExchangeRateSet;
import com.hedera.node.app.fees.schemas.V0490FeeSchema;
import com.hedera.node.app.spi.fees.ExchangeRateInfo;
import com.hedera.node.app.spi.workflows.HandleException;
import com.hedera.node.app.util.FileUtilities;
import com.hedera.node.config.ConfigProvider;
import com.hedera.node.config.data.AccountsConfig;
import com.hedera.node.config.data.FilesConfig;
import com.hedera.node.config.data.HederaConfig;
import com.hedera.node.config.data.RatesConfig;
import com.hedera.pbj.runtime.ParseException;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.swirlds.state.State;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.math.BigInteger;
import java.time.Instant;
import java.util.stream.LongStream;
import javax.inject.Inject;
import javax.inject.Singleton;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Parses the exchange rate information and makes it available to the workflows.
 *
 * <p>All fees in Hedera are based on the exchange rate between HBAR and USD. Fees are paid in HBAR, but based on the
 * current USD price of the HBAR. The "ERT", exchange rate tool, is responsible for tracking the exchange rate of
 * various exchanges, and updating the {@link ExchangeRateSet} on a periodic basis. Currently, this is in a special
 * file, but could be from any other source. The encoded {@link Bytes} are passed to the {@link #update(Bytes, AccountID)} method.
 * This <strong>MUST</strong> be done on the same thread that this manager is used by -- the manager is not threadsafe.
 *
 * <p>The {@link ExchangeRateSet} has two rates -- a "current" rate and the "next" rate. Each rate has an expiration
 * time, in <strong>consensus</strong> seconds since the epoch. During "handle", we know the consensus time. We will
 * ask the manager for the "active" rate, which is the "current" rate if the consensus time is before the expiration
 * time of the current rate, or the "next" rate if the consensus time is after the expiration time of the current rate.
 *
 * <p>If the consensus time is after the expiration time of the "next" rate, then we simply continue to use the "next"
 * rate, since we have nothing more recent to rely on.
 */
@Singleton
public final class ExchangeRateManager {

    private static final Logger log = LogManager.getLogger(ExchangeRateManager.class);

    private static final BigInteger ONE_HUNDRED = BigInteger.valueOf(100);

    private final ConfigProvider configProvider;

    private ExchangeRateInfo currentExchangeRateInfo;

    private ExchangeRateSet midnightRates;

    @Inject
    public ExchangeRateManager(@NonNull final ConfigProvider configProvider) {
        this.configProvider = requireNonNull(configProvider, "configProvider must not be null");
    }

    public void init(@NonNull final State state, @NonNull final Bytes bytes, @NonNull final ExchangeRateSet midnightRateSet) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void update(@NonNull final Bytes bytes, @NonNull AccountID payerId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void systemUpdate(@NonNull final Bytes bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void internalUpdate(@NonNull final Bytes bytes, @Nullable AccountID payerId) {
        requireNonNull(bytes, "bytes must not be null");
        // Parse the exchange rate file. If we cannot parse it, we just continue with whatever our previous rate was.
        final ExchangeRateSet proposedRates;
        try {
            proposedRates = ExchangeRateSet.PROTOBUF.parseStrict(bytes.toReadableSequentialData());
        } catch (final ParseException e) {
            throw new HandleException(ResponseCodeEnum.INVALID_EXCHANGE_RATE_FILE);
        }
        // Validate mandatory fields
        if (!(proposedRates.hasCurrentRate() && proposedRates.currentRateOrThrow().hasExpirationTime() && proposedRates.hasNextRate())) {
            throw new HandleException(ResponseCodeEnum.INVALID_EXCHANGE_RATE_FILE);
        }
        // Check bounds
        final var ratesConfig = configProvider.getConfiguration().getConfigData(RatesConfig.class);
        final var accountsConfig = configProvider.getConfiguration().getConfigData(AccountsConfig.class);
        final var isSuperUser = isSuperUser(payerId, accountsConfig);
        if (!isSuperUser) {
            final var limitPercent = ratesConfig.intradayChangeLimitPercent();
            if (!isNormalIntradayChange(midnightRates, proposedRates, limitPercent)) {
                throw new HandleException(ResponseCodeEnum.EXCHANGE_RATE_CHANGE_LIMIT_EXCEEDED);
            }
        }
        // Update the current ExchangeRateInfo and eventually the midnightRates
        this.currentExchangeRateInfo = new ExchangeRateInfoImpl(proposedRates);
        if (isAdminUser(payerId, accountsConfig)) {
            midnightRates = proposedRates;
        }
    }

    private boolean isSuperUser(@NonNull final AccountID accountID, AccountsConfig accountsConfig) {
        if (accountID == null)
            return true;
        if (!accountID.hasAccountNum())
            return false;
        long num = accountID.accountNumOrThrow();
        return num == accountsConfig.treasury() || num == accountsConfig.systemAdmin();
    }

    private boolean isAdminUser(@NonNull final AccountID accountID, AccountsConfig accountsConfig) {
        if (accountID == null)
            return true;
        if (!accountID.hasAccountNum())
            return false;
        long num = accountID.accountNumOrThrow();
        return num == accountsConfig.systemAdmin();
    }

    public void updateMidnightRates(@NonNull final State state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public ExchangeRateSet exchangeRates() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public ExchangeRate activeRate(@NonNull final Instant consensusTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public ExchangeRateInfo exchangeRateInfo(@NonNull final State state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean isNormalIntradayChange(@NonNull final ExchangeRateSet midnightRates, @NonNull final ExchangeRateSet proposedRates, final int limitPercent) {
        return canonicalTest(limitPercent, midnightRates.currentRate().centEquiv(), midnightRates.currentRate().hbarEquiv(), proposedRates.currentRate().centEquiv(), proposedRates.currentRate().hbarEquiv()) && canonicalTest(limitPercent, midnightRates.nextRate().centEquiv(), midnightRates.nextRate().hbarEquiv(), proposedRates.nextRate().centEquiv(), proposedRates.nextRate().hbarEquiv());
    }

    private static boolean canonicalTest(final long bound, final long oldC, final long oldH, final long newC, final long newH) {
        final var b100 = valueOf(bound).add(ONE_HUNDRED);
        final var oC = valueOf(oldC);
        final var oH = valueOf(oldH);
        final var nC = valueOf(newC);
        final var nH = valueOf(newH);
        return LongStream.of(bound, oldC, oldH, newC, newH).allMatch(i -> i > 0) && oC.multiply(nH).multiply(b100).subtract(nC.multiply(oH).multiply(ONE_HUNDRED)).signum() >= 0 && oH.multiply(nC).multiply(b100).subtract(nH.multiply(oC).multiply(ONE_HUNDRED)).signum() >= 0;
    }

    public long getTinybarsFromTinycents(final long amount, @NonNull final Instant consensusTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static long getAFromB(final long bAmount, final int aEquiv, final int bEquiv) {
        final var aMultiplier = BigInteger.valueOf(aEquiv);
        final var bDivisor = BigInteger.valueOf(bEquiv);
        return BigInteger.valueOf(bAmount).multiply(aMultiplier).divide(bDivisor).longValueExact();
    }
}
