// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.token.impl.handlers.transfer;

import static com.hedera.node.app.service.token.impl.handlers.transfer.EnsureAliasesStep.isAlias;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.AccountAmount;
import com.hedera.hapi.node.base.NftTransfer;
import com.hedera.hapi.node.base.TokenTransferList;
import com.hedera.hapi.node.base.TransferList;
import com.hedera.hapi.node.token.CryptoTransferTransactionBody;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.ArrayList;
import java.util.List;

/**
 * Replaces aliases with IDs in the crypto transfer operation. This is needed to make rest of the steps in the
 * transfer handler to process easily .
 */
public class ReplaceAliasesWithIDsInOp {

    public CryptoTransferTransactionBody replaceAliasesWithIds(@NonNull final CryptoTransferTransactionBody op, @NonNull final TransferContextImpl transferContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
