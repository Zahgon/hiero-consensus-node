// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.token.impl.handlers.transfer.customfees;

import static com.hedera.hapi.node.base.ResponseCodeEnum.INSUFFICIENT_SENDER_ACCOUNT_BALANCE_FOR_CUSTOM_FEE;
import static com.hedera.node.app.service.token.impl.handlers.transfer.customfees.CustomFeeExemptions.isPayerExempt;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.ResponseCodeEnum;
import com.hedera.hapi.node.base.TokenID;
import com.hedera.hapi.node.state.token.Token;
import com.hedera.hapi.node.transaction.CustomFee;
import com.hedera.hapi.node.transaction.FixedFee;
import com.hedera.node.app.spi.workflows.HandleException;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;

/**
 * Utility class for custom fee adjustments.
 */
public class AdjustmentUtils {

    /**
     * Factory for creating adjustments map for a given token.
     */
    public static final Function<TokenID, Map<AccountID, Long>> ADJUSTMENTS_MAP_FACTORY = ignore -> new LinkedHashMap<>();

    private AdjustmentUtils() {
        throw new UnsupportedOperationException("Utility Class");
    }

    public static long safeFractionMultiply(final long numerator, final long denominator, final long amount) throws ArithmeticException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CustomFee asFixedFee(final long unitsToCollect, final TokenID tokenDenomination, final AccountID feeCollector, final boolean allCollectorsAreExempt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void adjustHtsFees(final AssessmentResult result, final AccountID sender, final AccountID collector, final Token token, final long amount, final TokenID denominatingToken) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Adds HTS adjustment to given adjustments map. It makes 2 adjustments a debit
     * for sender and credit to collector
     * If there is already an entry merges the new change with it, otherwise creates a new entry.
     * @param htsAdjustments given adjustments map
     * @param sender sender account
     * @param collector collector account
     * @param amount amount to be charged
     * @param denominatingToken token denomination
     */
    private static void addHtsAdjustment(final Map<TokenID, Map<AccountID, Long>> htsAdjustments, final AccountID sender, final AccountID collector, final long amount, final TokenID denominatingToken) {
        final var denominatingTokenMap = htsAdjustments.computeIfAbsent(denominatingToken, ADJUSTMENTS_MAP_FACTORY);
        denominatingTokenMap.merge(sender, -amount, AdjustmentUtils::addExactOrThrow);
        denominatingTokenMap.merge(collector, amount, AdjustmentUtils::addExactOrThrow);
        htsAdjustments.put(denominatingToken, denominatingTokenMap);
    }

    public static Map<AccountID, Long> getFungibleTokenCredits(final Map<AccountID, Long> tokenIdChanges) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Map<AccountID, Long> getNonExemptTokenDebits(@NonNull final Map<AccountID, Long> tokenIdChanges, @NonNull final Token token, @NonNull final CustomFee fee) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<ExchangedValue> getFungibleCredits(final AssessmentResult result, final AccountID sender) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Represents the exchanged value between accounts. It can be hbar or fungible token adjustments.
     * It is used to track the credits that can be used to deduct the custom royalty fees for an NFT transfer.
     * If there are no fungible units to the receiver, and if there is a fallback fee on NFT then receiver
     * should pay the fallback fee.
     * @param account The account ID of the receiver
     * @param tokenId The token ID of the fungible token
     * @param amount The amount exchanged
     */
    public record ExchangedValue(AccountID account, TokenID tokenId, long amount) {
    }

    public static void adjustHbarFees(final AssessmentResult result, final AccountID sender, final CustomFee hbarFee) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long addExactOrThrow(final long addendA, final long addendB) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long addExactOrThrowReason(final long addendA, final long addendB, @NonNull final ResponseCodeEnum failureReason) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
