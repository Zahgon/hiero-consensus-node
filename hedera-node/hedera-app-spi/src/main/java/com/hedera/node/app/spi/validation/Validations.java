// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.spi.validation;

import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.ResponseCodeEnum;
import com.hedera.node.app.spi.workflows.PreCheckException;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;

/**
 * A utility class, similar in concept {@link java.util.Objects#requireNonNull(Object)}, to validate or throw
 * exceptions.
 */
public final class Validations {

    /**
     * No instantiation permitted
     */
    private Validations() {
    }

    public static <T> T mustExist(@Nullable final T subject, @NonNull final ResponseCodeEnum code) throws PreCheckException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static AccountID validateAccountID(@Nullable final AccountID subject, @Nullable ResponseCodeEnum responseCodeEnum) throws PreCheckException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public static AccountID validateNullableAccountID(@Nullable final AccountID subject) throws PreCheckException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
