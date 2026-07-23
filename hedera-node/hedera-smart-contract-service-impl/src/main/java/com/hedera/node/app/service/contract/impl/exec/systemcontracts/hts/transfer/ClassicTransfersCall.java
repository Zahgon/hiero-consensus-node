// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.systemcontracts.hts.transfer;

import static com.hedera.hapi.node.base.HederaFunctionality.CRYPTO_TRANSFER;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_RECEIVING_NODE_ACCOUNT;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_TRANSACTION_BODY;
import static com.hedera.hapi.node.base.ResponseCodeEnum.NOT_SUPPORTED;
import static com.hedera.hapi.node.base.ResponseCodeEnum.SUCCESS;
import static com.hedera.node.app.service.contract.impl.exec.gas.DispatchType.ASSOCIATE;
import static com.hedera.node.app.service.contract.impl.exec.systemcontracts.FullResult.haltResult;
import static com.hedera.node.app.service.contract.impl.exec.systemcontracts.common.Call.PricedResult.gasOnly;
import static com.hedera.node.app.service.contract.impl.exec.systemcontracts.hts.ReturnTypes.encodedRc;
import static com.hedera.node.app.service.contract.impl.exec.utils.FrameUtils.configOf;
import static java.util.Objects.requireNonNull;
import com.google.common.annotations.VisibleForTesting;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.ResponseCodeEnum;
import com.hedera.hapi.node.base.TransferList;
import com.hedera.hapi.node.token.CryptoTransferTransactionBody;
import com.hedera.hapi.node.transaction.TransactionBody;
import com.hedera.node.app.service.contract.impl.exec.gas.DispatchType;
import com.hedera.node.app.service.contract.impl.exec.gas.SystemContractGasCalculator;
import com.hedera.node.app.service.contract.impl.exec.scope.VerificationStrategy;
import com.hedera.node.app.service.contract.impl.exec.systemcontracts.common.AbstractCall;
import com.hedera.node.app.service.contract.impl.hevm.HederaWorldUpdater;
import com.hedera.node.app.service.contract.impl.records.ContractCallStreamBuilder;
import com.hedera.node.app.service.token.ReadableAccountStore;
import com.hedera.node.config.data.ContractsConfig;
import com.hedera.node.config.data.EntitiesConfig;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.swirlds.config.api.Configuration;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import org.hyperledger.besu.evm.frame.MessageFrame;

/**
 * Implements the "classic" HTS transfer calls, which differ from the ERC redirects in three notable ways:
 * <ol>
 *     <li>They accept the token address as an explicit parameter, instead of getting the token id
 *     via a redirect.</li>
 *     <li>They return the ordinal value of a non-successful {@link ResponseCodeEnum} instead of reverting
 *     like the ERC calls do.</li>
 *     <li>The legacy versions that don't support approvals will automatically "retry" their synthetic
 *     transaction using approvals for all non-sender debits if the initial attempt fails with
 *     {@link ResponseCodeEnum#INVALID_SIGNATURE} (which they translate to
 *     {@link ResponseCodeEnum#INVALID_FULL_PREFIX_SIGNATURE_FOR_PRECOMPILE}
 *     for backward compatibility).</li>
 * </ol>
 * But the basic pattern of constructing and dispatching a synthetic {@link CryptoTransferTransactionBody} remains.
 */
public class ClassicTransfersCall extends AbstractCall {

    private final byte[] selector;

    private final AccountID senderId;

    private final ResponseCodeEnum preemptingFailureStatus;

    @Nullable
    private final TransactionBody syntheticTransfer;

    private final Configuration configuration;

    @Nullable
    private final ApprovalSwitchHelper approvalSwitchHelper;

    private final CallStatusStandardizer callStatusStandardizer;

    private final SystemAccountCreditScreen systemAccountCreditScreen;

    private final VerificationStrategy verificationStrategy;

    private final SpecialRewardReceivers specialRewardReceivers;

    /**
     * @param gasCalculator             the gas calculator for the system contract
     * @param enhancement               the enhancement to be used
     * @param selector                  the method selector
     * @param senderId                  the account id of the sender
     * @param preemptingFailureStatus   the response code to revert with
     * @param syntheticTransfer         the body of synthetic transfer operation
     * @param configuration             the configuration to use
     * @param approvalSwitchHelper      the switcher between unauthorized debits to approvals in a synthetic transfer
     * @param callStatusStandardizer    the standardizer of failure statuses to an HTS transfer system contract
     * @param verificationStrategy      the verification strategy to use
     * @param systemAccountCreditScreen the helper to screen if a transfer tries to credit a system account
     * @param specialRewardReceivers    the special reward receiver
     */
    // too many parameters
    @SuppressWarnings("java:S107")
    public ClassicTransfersCall(@NonNull final SystemContractGasCalculator gasCalculator, @NonNull final HederaWorldUpdater.Enhancement enhancement, @NonNull final byte[] selector, @NonNull final AccountID senderId, @Nullable final ResponseCodeEnum preemptingFailureStatus, @Nullable final TransactionBody syntheticTransfer, @NonNull final Configuration configuration, @Nullable ApprovalSwitchHelper approvalSwitchHelper, @NonNull final CallStatusStandardizer callStatusStandardizer, @NonNull final VerificationStrategy verificationStrategy, @NonNull final SystemAccountCreditScreen systemAccountCreditScreen, @NonNull final SpecialRewardReceivers specialRewardReceivers) {
        super(gasCalculator, enhancement, false);
        this.selector = requireNonNull(selector);
        this.senderId = requireNonNull(senderId);
        this.preemptingFailureStatus = preemptingFailureStatus;
        this.syntheticTransfer = syntheticTransfer;
        this.configuration = requireNonNull(configuration);
        this.approvalSwitchHelper = approvalSwitchHelper;
        this.callStatusStandardizer = requireNonNull(callStatusStandardizer);
        this.systemAccountCreditScreen = systemAccountCreditScreen;
        this.verificationStrategy = requireNonNull(verificationStrategy);
        this.specialRewardReceivers = requireNonNull(specialRewardReceivers);
    }

    @Override
    @NonNull
    public PricedResult execute(@NonNull final MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long transferGasRequirement(@NonNull final TransactionBody body, @NonNull final SystemContractGasCalculator systemContractGasCalculator, @NonNull final HederaWorldUpdater.Enhancement enhancement, @NonNull final AccountID payerId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    public static long minimumTinycentPriceGiven(@NonNull final CryptoTransferTransactionBody op, final long baseUnitAdjustTinyCentPrice, final long baseAdjustTinyCentsPrice, final long baseNftTransferTinyCentsPrice, final long baseLazyCreationPrice, @NonNull final ReadableAccountStore extantAccounts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean shouldRetryWithApprovals() {
        return approvalSwitchHelper != null;
    }

    private boolean executionIsNotSupported() {
        return Arrays.equals(selector, ClassicTransfersTranslator.CRYPTO_TRANSFER_V2.selector()) && !configuration.getConfigData(ContractsConfig.class).precompileAtomicCryptoTransferEnabled();
    }
}
