// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.utils.fee;

import com.hederahashgraph.api.proto.java.FeeComponents;
import com.hederahashgraph.api.proto.java.FeeData;
import com.hederahashgraph.api.proto.java.ResponseType;
import com.hederahashgraph.api.proto.java.TransactionBody;
import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * This class includes methods for generating Fee Matrices and calculating Fee for File related
 * Transactions and Query.
 */
@Singleton
public final class FileFeeBuilder extends FeeBuilder {

    @Inject
    public FileFeeBuilder() {
        /* No-op */
    }

    public FeeData getFileContentQueryFeeMatrices(int contentSize, ResponseType responseType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FeeData getSystemDeleteFileTxFeeMatrices(TransactionBody txBody, SigValueObj numSignatures) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FeeData getSystemUnDeleteFileTxFeeMatrices(TransactionBody txBody, SigValueObj numSignatures) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FeeData getFileDeleteTxFeeMatrices(TransactionBody txBody, SigValueObj sigValObj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
