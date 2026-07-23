// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.utils.sysfiles.validation;

import com.hederahashgraph.api.proto.java.ResponseCodeEnum;
import java.util.Optional;

public final class ErrorCodeUtils {

    private static final String EXC_MSG_TPL = "%s :: %s";

    private ErrorCodeUtils() {
        throw new UnsupportedOperationException("Utility Class");
    }

    public static String exceptionMsgFor(final ResponseCodeEnum error, final String details) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Optional<ResponseCodeEnum> errorFrom(final String exceptionMsg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
