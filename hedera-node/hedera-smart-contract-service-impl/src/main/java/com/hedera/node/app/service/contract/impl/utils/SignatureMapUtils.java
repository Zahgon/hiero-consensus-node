// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.utils;

import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.SignatureMap;
import com.hedera.hapi.node.base.SignaturePair;
import com.hedera.hapi.node.base.SignaturePair.SignatureOneOfType;
import com.hedera.node.app.spi.signatures.SignatureVerifier;
import com.hedera.pbj.runtime.OneOf;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

/**
 * Some utility methods that are useful for processing system contracts.
 */
public class SignatureMapUtils {

    private SignatureMapUtils() {
        // Utility class
        throw new UnsupportedOperationException("Utility Class");
    }

    public static SignatureMap preprocessEcdsaSignatures(@NonNull final SignatureMap sigMap, final int chainId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean validChainId(final byte[] ecSig, final long chainId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static SignatureMap stripRecoveryIdFromEcdsaSignatures(@NonNull final SignatureMap sigMap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
