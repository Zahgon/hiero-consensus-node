// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.token.impl.handlers.transfer.customfees;

import static com.hedera.hapi.node.base.ResponseCodeEnum.INSUFFICIENT_SENDER_ACCOUNT_BALANCE_FOR_CUSTOM_FEE;
import static com.hedera.node.app.service.token.impl.handlers.transfer.customfees.AdjustmentUtils.ADJUSTMENTS_MAP_FACTORY;
import static com.hedera.node.app.service.token.impl.handlers.transfer.customfees.AdjustmentUtils.asFixedFee;
import static com.hedera.node.app.service.token.impl.handlers.transfer.customfees.AdjustmentUtils.getFungibleCredits;
import static com.hedera.node.app.service.token.impl.handlers.transfer.customfees.AdjustmentUtils.safeFractionMultiply;
import static com.hedera.node.app.service.token.impl.handlers.transfer.customfees.AssessmentResult.HBAR_TOKEN_ID;
import static com.hedera.node.app.service.token.impl.handlers.transfer.customfees.CustomFeeExemptions.isPayerExempt;
import static com.hedera.node.app.spi.workflows.HandleException.validateTrue;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.TokenID;
import com.hedera.hapi.node.state.token.Token;
import com.hedera.hapi.node.transaction.AssessedCustomFee;
import com.hedera.hapi.node.transaction.CustomFee;
import com.hedera.node.app.spi.workflows.HandleException;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;
import org.apache.commons.lang3.tuple.Pair;

/**
 * Assesses royalty fees for given token transfer. Royalty fees are only charged for NON_FUNGIBLE_TOKEN
 * type. If the nft has already paid royalty in any level of CryptoTransfer, it will not be charged
 * custom fees again.
 * If there is fungible exchange value to the receiver of the NFT,
 */
@Singleton
public class CustomRoyaltyFeeAssessor {

    private final CustomFixedFeeAssessor fixedFeeAssessor;

    /**
     * Constructs a {@link CustomRoyaltyFeeAssessor} instance.
     * @param fixedFeeAssessor the fixed fee assessor
     */
    @Inject
    public CustomRoyaltyFeeAssessor(final CustomFixedFeeAssessor fixedFeeAssessor) {
        this.fixedFeeAssessor = fixedFeeAssessor;
    }

    /**
     * Assesses royalty fees for given token transfer.
     *
     * @param token the token
     * @param sender the sender
     * @param receiver the receiver
     * @param result the assessment result
     */
    // Suppressing the warning about using two "continue" statements and having unused variable
    @SuppressWarnings({ "java:S1854", "java:S135" })
    public void assessRoyaltyFees(@NonNull final Token token, @NonNull final AccountID sender, @NonNull final AccountID receiver, @NonNull final AssessmentResult result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Charges royalty fees to the receiver of the NFT. If the receiver is not receiving any fungible value
     * then the fallback fee is charged to the receiver balance. Otherwise, the royalty fee is charged to the
     * credit value of the receiver.
     * @param exchangedValues fungible values exchanged to the receiver
     * @param fee royalty fee
     * @param result assessment result
     */
    private void chargeRoyalty(@NonNull List<AdjustmentUtils.ExchangedValue> exchangedValues, @NonNull final CustomFee fee, @NonNull final AssessmentResult result) {
        for (final var exchange : exchangedValues) {
            final var account = exchange.account();
            final var amount = exchange.amount();
            final var denom = exchange.tokenId();
            final var royaltySpec = fee.royaltyFeeOrThrow();
            final var feeCollector = fee.feeCollectorAccountIdOrThrow();
            try {
                final var royalty = safeFractionMultiply(royaltySpec.exchangeValueFraction().numerator(), royaltySpec.exchangeValueFraction().denominator(), amount);
                validateTrue(royalty <= amount, INSUFFICIENT_SENDER_ACCOUNT_BALANCE_FOR_CUSTOM_FEE);
                /* The id of the charging token is only used here to avoid recursively charging
                on fees charged in the units of their denominating token; but this is a credit,
                hence the id is irrelevant, and we can use null. */
                if (denom != null) {
                    // exchange is for token
                    redirectHtsRoyaltyFee(result, account, feeCollector, royalty, denom);
                } else {
                    // exchange is for hbar
                    redirectHbarRoyaltyFee(result, account, feeCollector, royalty);
                }
                final var assessedCustomFeeBuilder = AssessedCustomFee.newBuilder().amount(royalty).feeCollectorAccountId(feeCollector).effectivePayerAccountId(account);
                if (denom != null) {
                    // exchange is for token
                    result.addAssessedCustomFee(assessedCustomFeeBuilder.tokenId(denom).build());
                } else {
                    // exchange is for hbar
                    result.addAssessedCustomFee(assessedCustomFeeBuilder.build());
                }
            } catch (final ArithmeticException e) {
                throw new HandleException(INSUFFICIENT_SENDER_ACCOUNT_BALANCE_FOR_CUSTOM_FEE);
            }
        }
    }

    /**
     * Redirects royalty fee from the sender to the fee collector.
     * @param result assessment result
     * @param account sender
     * @param feeCollector fee collector
     * @param royalty royalty fee
     * @param denom token id
     */
    private void redirectHtsRoyaltyFee(@NonNull final AssessmentResult result, @NonNull final AccountID account, @NonNull final AccountID feeCollector, final long royalty, @NonNull final TokenID denom) {
        final var htsAdjustments = result.getHtsAdjustments().computeIfAbsent(denom, ADJUSTMENTS_MAP_FACTORY);
        final var mutableInputHtsAdjustments = result.getMutableInputBalanceAdjustments().get(denom);
        mutableInputHtsAdjustments.merge(account, -royalty, AdjustmentUtils::addExactOrThrow);
        htsAdjustments.merge(feeCollector, royalty, AdjustmentUtils::addExactOrThrow);
    }

    /**
     * Redirects royalty fee from the sender to the fee collector.
     * @param result assessment result
     * @param account sender
     * @param feeCollector fee collector
     * @param royalty royalty fee
     */
    private void redirectHbarRoyaltyFee(@NonNull final AssessmentResult result, @NonNull final AccountID account, @NonNull final AccountID feeCollector, final long royalty) {
        final var hbarAdjustments = result.getHbarAdjustments();
        final var mutableHbarAdjustments = result.getMutableInputBalanceAdjustments().get(HBAR_TOKEN_ID);
        mutableHbarAdjustments.merge(account, -royalty, AdjustmentUtils::addExactOrThrow);
        hbarAdjustments.merge(feeCollector, royalty, AdjustmentUtils::addExactOrThrow);
    }
}
