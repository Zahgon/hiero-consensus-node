// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.spi.validation;

import static com.hedera.hapi.node.base.HederaFunctionality.CONSENSUS_SUBMIT_MESSAGE;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_MAX_CUSTOM_FEES;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_ZERO_BYTE_IN_STRING;
import static com.hedera.hapi.node.base.ResponseCodeEnum.MAX_CUSTOM_FEES_IS_NOT_SUPPORTED;
import static com.hedera.hapi.node.base.ResponseCodeEnum.MEMO_TOO_LONG;
import com.hedera.hapi.node.base.HederaFunctionality;
import com.hedera.hapi.node.transaction.CustomFeeLimit;
import com.hedera.node.app.spi.workflows.PreCheckException;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class PreCheckValidator {

    private static final List<HederaFunctionality> FUNCTIONALITIES_WITH_MAX_CUSTOM_FEES = List.of(CONSENSUS_SUBMIT_MESSAGE);

    /**
     * No instantiation permitted
     */
    private PreCheckValidator() {
    }

    public static void checkMemo(@Nullable final String memo, final int maxMemoUtf8Bytes) throws PreCheckException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void checkMaxCustomFees(final List<CustomFeeLimit> maxCustomFeeList, final HederaFunctionality functionality) throws PreCheckException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
