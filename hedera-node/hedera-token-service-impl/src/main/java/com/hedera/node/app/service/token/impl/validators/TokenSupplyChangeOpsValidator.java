// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.token.impl.validators;

import static com.hedera.hapi.node.base.ResponseCodeEnum.BATCH_SIZE_LIMIT_EXCEEDED;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_NFT_ID;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_TOKEN_ID;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_TRANSACTION_BODY;
import static com.hedera.hapi.node.base.ResponseCodeEnum.METADATA_TOO_LONG;
import static com.hedera.node.app.spi.workflows.HandleException.validateTrue;
import static com.hedera.node.app.spi.workflows.PreCheckException.validateFalsePreCheck;
import static com.hedera.node.app.spi.workflows.PreCheckException.validateTruePreCheck;
import com.hedera.hapi.node.base.ResponseCodeEnum;
import com.hedera.node.app.spi.workflows.HandleException;
import com.hedera.node.app.spi.workflows.PreCheckException;
import com.hedera.node.config.data.TokensConfig;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.List;
import java.util.function.ToIntFunction;
import javax.inject.Inject;

/**
 * This class contains validations to be done in handle for Token Mint and
 * Token Burn operations in handle.
 */
public class TokenSupplyChangeOpsValidator {

    /**
     * Default constructor for injection.
     */
    @Inject
    public TokenSupplyChangeOpsValidator() {
        // Dagger
    }

    public void validateMint(final long fungibleCount, final List<Bytes> metaDataList, final TokensConfig tokensConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void validateBurn(final long fungibleCount, @NonNull final List<Long> nftSerialNums, @NonNull final TokensConfig tokensConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void verifyTokenInstanceAmounts(final long fungibleAmount, @NonNull final List<Long> serialNums, final boolean hasToken, @NonNull final ResponseCodeEnum invalidAmountResponseCode) throws PreCheckException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void validateWipe(final long fungibleCount, @NonNull final List<Long> nftSerialNums, @NonNull final TokensConfig tokensConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Perform common validation checks for token operations mint, wipe, and burn given the attributes
     * of the transaction.
     *
     * @param fungibleCount The number of fungible common token to mint/wipe/burn.
     * @param nftCount the number of NFTs the operation will be performed on.
     * @param batchSizeGetter The function to get the corresponding batch size for the token operation.
     */
    private void validateCommon(final long fungibleCount, final int nftCount, @NonNull final ToIntFunction<TokensConfig> batchSizeGetter, final TokensConfig tokensConfig) {
        // Get needed configurations
        final var maxNftBatchOpSize = batchSizeGetter.applyAsInt(tokensConfig);
        // Validate the NFT count and fungible count are valid
        validateCounts(nftCount, fungibleCount, maxNftBatchOpSize);
    }

    /**
     * Validate the fungible amount and metadata size for a token mint or burn operation.
     * @param nftCount  The number of nfts to mint/burn.
     * @param fungibleCount The amount of fungible common token to mint/burn.
     * @param maxBatchSize The max batch size for the nft operation (based on config).
     */
    private void validateCounts(final int nftCount, final long fungibleCount, final long maxBatchSize) {
        if (fungibleCount <= 0 && nftCount > 0) {
            validateTrue(nftCount <= maxBatchSize, BATCH_SIZE_LIMIT_EXCEEDED);
        }
    }

    /**
     * Validate the metadata size for token operations mint.
     * @param metaDataList The metadata list of the nfts to mint.
     * @param maxNftMetadataBytes The max metadata size for nft mint based on config.
     */
    private void validateMetaData(final List<Bytes> metaDataList, final int maxNftMetadataBytes) {
        for (var bytes : metaDataList) {
            validateTrue(bytes.toByteArray().length <= maxNftMetadataBytes, METADATA_TOO_LONG);
        }
    }
}
