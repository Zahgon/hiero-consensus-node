// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.token.impl;

import static com.hedera.node.app.service.token.impl.schemas.V0490TokenSchema.STAKING_NETWORK_REWARDS_STATE_ID;
import static com.hedera.node.app.service.token.impl.schemas.V0610TokenSchema.NODE_REWARDS_STATE_ID;
import static com.hedera.node.app.service.token.impl.schemas.V0700TokenSchema.NODE_PAYMENTS_STATE_ID;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.state.token.NetworkStakingRewards;
import com.hedera.hapi.node.state.token.NodePayments;
import com.hedera.hapi.node.state.token.NodeRewards;
import com.hedera.node.app.service.token.TokenService;
import com.hedera.node.app.service.token.impl.calculator.CryptoApproveAllowanceFeeCalculator;
import com.hedera.node.app.service.token.impl.calculator.CryptoCreateFeeCalculator;
import com.hedera.node.app.service.token.impl.calculator.CryptoDeleteAllowanceFeeCalculator;
import com.hedera.node.app.service.token.impl.calculator.CryptoDeleteFeeCalculator;
import com.hedera.node.app.service.token.impl.calculator.CryptoGetAccountBalanceFeeCalculator;
import com.hedera.node.app.service.token.impl.calculator.CryptoGetAccountRecordsFeeCalculator;
import com.hedera.node.app.service.token.impl.calculator.CryptoGetInfoFeeCalculator;
import com.hedera.node.app.service.token.impl.calculator.CryptoTransferFeeCalculator;
import com.hedera.node.app.service.token.impl.calculator.CryptoUpdateFeeCalculator;
import com.hedera.node.app.service.token.impl.calculator.TokenAirdropFeeCalculator;
import com.hedera.node.app.service.token.impl.calculator.TokenAssociateFeeCalculator;
import com.hedera.node.app.service.token.impl.calculator.TokenBurnFeeCalculator;
import com.hedera.node.app.service.token.impl.calculator.TokenCancelAirdropFeeCalculator;
import com.hedera.node.app.service.token.impl.calculator.TokenClaimAirdropFeeCalculator;
import com.hedera.node.app.service.token.impl.calculator.TokenCreateFeeCalculator;
import com.hedera.node.app.service.token.impl.calculator.TokenDeleteFeeCalculator;
import com.hedera.node.app.service.token.impl.calculator.TokenDissociateFeeCalculator;
import com.hedera.node.app.service.token.impl.calculator.TokenFeeScheduleUpdateFeeCalculator;
import com.hedera.node.app.service.token.impl.calculator.TokenFreezeAccountFeeCalculator;
import com.hedera.node.app.service.token.impl.calculator.TokenGetInfoFeeCalculator;
import com.hedera.node.app.service.token.impl.calculator.TokenGetNftInfoFeeCalculator;
import com.hedera.node.app.service.token.impl.calculator.TokenGrantKycFeeCalculator;
import com.hedera.node.app.service.token.impl.calculator.TokenMintFeeCalculator;
import com.hedera.node.app.service.token.impl.calculator.TokenPauseFeeCalculator;
import com.hedera.node.app.service.token.impl.calculator.TokenRejectFeeCalculator;
import com.hedera.node.app.service.token.impl.calculator.TokenRevokeKycFeeCalculator;
import com.hedera.node.app.service.token.impl.calculator.TokenUnfreezeAccountFeeCalculator;
import com.hedera.node.app.service.token.impl.calculator.TokenUnpauseFeeCalculator;
import com.hedera.node.app.service.token.impl.calculator.TokenUpdateFeeCalculator;
import com.hedera.node.app.service.token.impl.calculator.TokenUpdateNftsFeeCalculator;
import com.hedera.node.app.service.token.impl.calculator.TokenWipeFeeCalculator;
import com.hedera.node.app.service.token.impl.schemas.V0490TokenSchema;
import com.hedera.node.app.service.token.impl.schemas.V0530TokenSchema;
import com.hedera.node.app.service.token.impl.schemas.V0610TokenSchema;
import com.hedera.node.app.service.token.impl.schemas.V0700TokenSchema;
import com.hedera.node.app.spi.AppContext;
import com.hedera.node.app.spi.fees.QueryFeeCalculator;
import com.hedera.node.app.spi.fees.ServiceFeeCalculator;
import com.swirlds.config.api.Configuration;
import com.swirlds.state.lifecycle.SchemaRegistry;
import com.swirlds.state.spi.WritableStates;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.time.ZoneId;
import java.util.Set;

/**
 * An implementation of the {@link TokenService} interface.
 */
public class TokenServiceImpl implements TokenService {

    public static final long THREE_MONTHS_IN_SECONDS = 7776000L;

    public static final long MAX_SERIAL_NO_ALLOWED = 0xFFFFFFFFL;

    public static final long HBARS_TO_TINYBARS = 100_000_000L;

    public static final ZoneId ZONE_UTC = ZoneId.of("UTC");

    public TokenServiceImpl(@NonNull final AppContext appContext) {
        requireNonNull(appContext);
    }

    @Override
    public void registerSchemas(@NonNull final SchemaRegistry registry) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean doGenesisSetup(@NonNull final WritableStates writableStates, @NonNull final Configuration configuration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<ServiceFeeCalculator> serviceFeeCalculators() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<QueryFeeCalculator> queryFeeCalculators() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
