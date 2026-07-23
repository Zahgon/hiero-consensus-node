// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.systemcontracts.has.isvalidalias;

import static com.hedera.hapi.node.base.ResponseCodeEnum.SUCCESS;
import static com.hedera.node.app.service.contract.impl.exec.scope.HederaNativeOperations.MISSING_ENTITY_NUMBER;
import static com.hedera.node.app.service.contract.impl.exec.scope.HederaNativeOperations.NON_CANONICAL_REFERENCE_NUMBER;
import static com.hedera.node.app.service.contract.impl.exec.systemcontracts.FullResult.successResult;
import static com.hedera.node.app.service.contract.impl.exec.systemcontracts.common.Call.PricedResult.gasOnly;
import static com.hedera.node.app.service.contract.impl.exec.systemcontracts.has.isvalidalias.IsValidAliasTranslator.IS_VALID_ALIAS;
import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.accountNumberForEvmReference;
import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.isLongZero;
import static java.util.Objects.requireNonNull;
import com.esaulpaugh.headlong.abi.Address;
import com.esaulpaugh.headlong.abi.Tuple;
import com.hedera.node.app.service.contract.impl.exec.scope.HederaNativeOperations;
import com.hedera.node.app.service.contract.impl.exec.systemcontracts.FullResult;
import com.hedera.node.app.service.contract.impl.exec.systemcontracts.common.AbstractCall;
import com.hedera.node.app.service.contract.impl.exec.systemcontracts.has.HasCallAttempt;
import edu.umd.cs.findbugs.annotations.NonNull;

/**
 * Implements the {@code isValidAlias(address)} call of the HAS system contract.
 * This call will return true if the address exists and false otherwise.
 */
public class IsValidAliasCall extends AbstractCall {

    private final Address address;

    public IsValidAliasCall(@NonNull final HasCallAttempt attempt, @NonNull final Address address) {
        super(attempt.systemContractGasCalculator(), attempt.enhancement(), true);
        this.address = requireNonNull(address);
    }

    @Override
    @NonNull
    public PricedResult execute() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // FUTURE: Consider moving `AliasKind` and `getAliasKindForAddressWithAccount` to
    // `com.hedera.node.app.service.token.AliasUtils`
    public enum AliasKind {

        ACCOUNT_NUM_ALIAS_OF_ACCOUNT_WITH_EVM_ALIAS, ACCOUNT_NUM_ALIAS_OF_ACCOUNT_WITHOUT_EVM_ALIAS, EVM_ALIAS_OF_ACCOUNT, EVM_ADDRESS_WITH_NO_ASSOCIATED_ACCOUNT
    }

    @NonNull
    public static AliasKind getAliasKindForAddressWithAccount(@NonNull final Address address, @NonNull final HederaNativeOperations nativeOperations) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    private FullResult fullResultsFor(final boolean result) {
        return successResult(IS_VALID_ALIAS.getOutputs().encode(Tuple.singleton(result)), gasCalculator.viewGasRequirement());
    }
}
