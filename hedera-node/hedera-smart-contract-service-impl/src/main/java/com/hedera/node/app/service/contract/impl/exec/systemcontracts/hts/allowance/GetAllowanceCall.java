// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.systemcontracts.hts.allowance;

import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_ALLOWANCE_OWNER_ID;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_TOKEN_ID;
import static com.hedera.hapi.node.base.ResponseCodeEnum.SUCCESS;
import static com.hedera.hapi.node.base.TokenType.FUNGIBLE_COMMON;
import static com.hedera.node.app.service.contract.impl.exec.systemcontracts.FullResult.revertResult;
import static com.hedera.node.app.service.contract.impl.exec.systemcontracts.FullResult.successResult;
import static com.hedera.node.app.service.contract.impl.exec.systemcontracts.common.Call.PricedResult.gasOnly;
import static java.util.Objects.requireNonNull;
import com.esaulpaugh.headlong.abi.Address;
import com.esaulpaugh.headlong.abi.Tuple;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.state.token.Account;
import com.hedera.hapi.node.state.token.AccountFungibleTokenAllowance;
import com.hedera.hapi.node.state.token.Token;
import com.hedera.node.app.service.contract.impl.exec.gas.SystemContractGasCalculator;
import com.hedera.node.app.service.contract.impl.exec.systemcontracts.common.AbstractCall;
import com.hedera.node.app.service.contract.impl.exec.systemcontracts.hts.AddressIdConverter;
import com.hedera.node.app.service.contract.impl.hevm.HederaWorldUpdater;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * Implements the token redirect {@code allowance()} call of the HTS system contract.
 */
@Singleton
public class GetAllowanceCall extends AbstractCall {

    private final Address owner;

    private final Address spender;

    private final AddressIdConverter addressIdConverter;

    private final boolean isERCCall;

    private final boolean isStaticCall;

    @Nullable
    private final Token token;

    /**
     * @param addressIdConverter the address ID converter for this call
     * @param gasCalculator the gas calculator to be used
     * @param enhancement the enhancement to be used
     * @param token the token id that the token allowance pertains to
     * @param owner the account id of the token owner
     * @param spender the account id of the token allowance spender
     * @param isERCCall whether this is an ERC call
     * @param isStaticCall whether this is a static call
     */
    @Inject
    public GetAllowanceCall(@NonNull final AddressIdConverter addressIdConverter, @NonNull final SystemContractGasCalculator gasCalculator, @NonNull final HederaWorldUpdater.Enhancement enhancement, @Nullable final Token token, @NonNull final Address owner, @NonNull final Address spender, final boolean isERCCall, final boolean isStaticCall) {
        super(gasCalculator, enhancement, true);
        this.addressIdConverter = requireNonNull(addressIdConverter);
        this.token = token;
        this.owner = requireNonNull(owner);
        this.spender = requireNonNull(spender);
        this.isERCCall = isERCCall;
        this.isStaticCall = isStaticCall;
    }

    @Override
    public boolean allowsStaticFrame() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public PricedResult execute() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    private BigInteger getAllowance(@NonNull final Token token, @NonNull final Account ownerAccount, @NonNull final AccountID spenderID) {
        final var tokenAllowance = requireNonNull(ownerAccount).tokenAllowances().stream().filter(allowance -> allowance.tokenIdOrThrow().equals(token.tokenIdOrThrow()) && allowance.spenderIdOrThrow().equals(spenderID)).findFirst();
        return BigInteger.valueOf(tokenAllowance.map(AccountFungibleTokenAllowance::amount).orElse(0L));
    }

    @NonNull
    private ByteBuffer encodedAllowanceOutput(@NonNull final BigInteger allowance) {
        if (isERCCall) {
            return GetAllowanceTranslator.ERC_GET_ALLOWANCE.getOutputs().encode(Tuple.singleton(allowance));
        } else {
            return GetAllowanceTranslator.GET_ALLOWANCE.getOutputs().encode(Tuple.of((long) SUCCESS.protoOrdinal(), allowance));
        }
    }
}
