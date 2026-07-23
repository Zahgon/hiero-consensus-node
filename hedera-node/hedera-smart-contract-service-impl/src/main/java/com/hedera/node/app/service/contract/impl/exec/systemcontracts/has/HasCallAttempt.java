// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.systemcontracts.has;

import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.isLongZero;
import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.numberOfLongZero;
import static java.util.Objects.requireNonNull;
import com.esaulpaugh.headlong.abi.Function;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.state.token.Account;
import com.hedera.node.app.service.contract.impl.exec.systemcontracts.HasSystemContract;
import com.hedera.node.app.service.contract.impl.exec.systemcontracts.common.AbstractCall;
import com.hedera.node.app.service.contract.impl.exec.systemcontracts.common.AbstractCallAttempt;
import com.hedera.node.app.service.contract.impl.exec.systemcontracts.common.Call;
import com.hedera.node.app.service.contract.impl.exec.systemcontracts.common.CallAttemptOptions;
import com.hedera.node.app.service.contract.impl.exec.utils.SystemContractMethod;
import com.hedera.node.app.service.contract.impl.exec.utils.SystemContractMethod.SystemContract;
import com.hedera.node.app.spi.signatures.SignatureVerifier;
import com.hedera.node.config.data.HederaConfig;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import org.apache.tuweni.bytes.Bytes;
import org.hyperledger.besu.datatypes.Address;

/**
 * Manages the call attempted by a {@link Bytes} payload received by the {@link HasSystemContract}.
 * Translates a valid attempt into an appropriate {@link AbstractCall} subclass, giving the {@link Call}
 * everything it will need to execute.
 */
public class HasCallAttempt extends AbstractCallAttempt<HasCallAttempt> {

    /**
     * Selector for redirectForAccount(address,bytes) method.
     */
    public static final Function REDIRECT_FOR_ACCOUNT = new Function("redirectForAccount(address,bytes)");

    @Nullable
    private final Account redirectAccount;

    @NonNull
    private final SignatureVerifier signatureVerifier;

    public HasCallAttempt(@NonNull final Bytes input, @NonNull final CallAttemptOptions<HasCallAttempt> options, @NonNull final SignatureVerifier signatureVerifier) {
        super(input, options, REDIRECT_FOR_ACCOUNT);
        if (isRedirect()) {
            this.redirectAccount = linkedAccount(requireNonNull(redirectAddress));
        } else {
            this.redirectAccount = null;
        }
        this.signatureVerifier = requireNonNull(signatureVerifier);
    }

    @Override
    protected SystemContract systemContractKind() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected HasCallAttempt self() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public Account redirectAccount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public AccountID redirectAccountId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public Account linkedAccount(@NonNull final Address accountAddress) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public SignatureVerifier signatureVerifier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
