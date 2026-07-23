// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.systemcontracts.has.isauthorizedraw;

import static com.hedera.hapi.node.base.ResponseCodeEnum.INSUFFICIENT_GAS;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_ACCOUNT_ID;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_SIGNATURE_TYPE_MISMATCHING_KEY;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_TRANSACTION_BODY;
import static com.hedera.hapi.node.base.ResponseCodeEnum.SUCCESS;
import static com.hedera.node.app.service.contract.impl.exec.systemcontracts.FullResult.successResult;
import static com.hedera.node.app.service.contract.impl.exec.systemcontracts.common.Call.PricedResult.gasOnly;
import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.accountNumberForEvmReference;
import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.isLongZero;
import static com.hedera.node.app.service.contract.impl.utils.SignatureMapUtils.stripRecoveryIdFromEcdsaSignatures;
import static java.util.Objects.requireNonNull;
import com.esaulpaugh.headlong.abi.Address;
import com.esaulpaugh.headlong.abi.Tuple;
import com.hedera.hapi.node.base.Key;
import com.hedera.hapi.node.base.ResponseCodeEnum;
import com.hedera.hapi.node.base.SignatureMap;
import com.hedera.hapi.node.base.SignaturePair;
import com.hedera.hapi.node.state.token.Account;
import com.hedera.node.app.service.contract.impl.exec.gas.CustomGasCalculator;
import com.hedera.node.app.service.contract.impl.exec.systemcontracts.common.AbstractCall;
import com.hedera.node.app.service.contract.impl.exec.systemcontracts.has.HasCallAttempt;
import com.hedera.node.app.spi.signatures.SignatureVerifier;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.nio.ByteBuffer;
import java.util.Optional;
import java.util.function.Function;
import org.hyperledger.besu.evm.frame.MessageFrame;

/**
 * HIP-632 method: `isAuthorizedRaw`
 */
public class IsAuthorizedRawCall extends AbstractCall {

    private static final int EIP_155_V_MIN_LENGTH = 1;

    // we limit chainId to fit in a `long`
    private static final int EIP_155_V_MAX_LENGTH = 8;

    private static final int EC_SIGNATURE_WITHOUT_V_LENGTH = 64;

    public static final int EC_SIGNATURE_MIN_LENGTH = EC_SIGNATURE_WITHOUT_V_LENGTH + EIP_155_V_MIN_LENGTH;

    public static final int EC_SIGNATURE_MAX_LENGTH = EC_SIGNATURE_WITHOUT_V_LENGTH + EIP_155_V_MAX_LENGTH;

    public static final int ED_SIGNATURE_LENGTH = 64;

    private final Address address;

    private final byte[] messageHash;

    private final byte[] signature;

    private final CustomGasCalculator customGasCalculator;

    private final SignatureVerifier signatureVerifier;

    public enum SignatureType {

        INVALID, EC, ED
    }

    public IsAuthorizedRawCall(@NonNull final HasCallAttempt attempt, final Address address, @NonNull final byte[] messageHash, @NonNull final byte[] signature, @NonNull final CustomGasCalculator customGasCalculator) {
        super(attempt.systemContractGasCalculator(), attempt.enhancement(), true);
        this.address = requireNonNull(address);
        this.messageHash = requireNonNull(messageHash);
        this.signature = requireNonNull(signature);
        this.customGasCalculator = requireNonNull(customGasCalculator);
        signatureVerifier = requireNonNull(attempt.signatureVerifier());
    }

    @NonNull
    @Override
    public PricedResult execute(@NonNull final MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean validateEcSignature(final Account account) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean validateEdSignature(@NonNull final Account account, @NonNull final Key key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    ByteBuffer encodedAuthorizationOutput(final boolean authorized) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isValidAccount(final long accountNum, @NonNull final SignatureType signatureType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    private SignatureType signatureTypeFromItsLength(@NonNull final byte[] signature) {
        final var len = signature.length;
        if (EC_SIGNATURE_MIN_LENGTH <= len && len <= EC_SIGNATURE_MAX_LENGTH)
            return SignatureType.EC;
        else if (ED_SIGNATURE_LENGTH == len)
            return SignatureType.ED;
        return SignatureType.INVALID;
    }
}
