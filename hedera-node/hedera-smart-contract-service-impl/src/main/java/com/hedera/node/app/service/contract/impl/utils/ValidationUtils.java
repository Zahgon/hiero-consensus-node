// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.utils;

import com.hedera.node.config.data.ContractsConfig;
import edu.umd.cs.findbugs.annotations.NonNull;

/**
 * Some utilities related to validation of contract transactions.
 */
public final class ValidationUtils {

    private ValidationUtils() {
        throw new UnsupportedOperationException("Utility Class");
    }

    public static long getMaxGasLimit(@NonNull final ContractsConfig contractsConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
