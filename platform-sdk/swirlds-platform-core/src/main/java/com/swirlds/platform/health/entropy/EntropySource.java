// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.health.entropy;

import java.security.SecureRandom;

/**
 * Source of entropy using {@link SecureRandom}.
 *
 * @param description
 * 		a description of the source of {@link SecureRandom} entropy
 * @param randomSupplier
 * 		supplies an instance of {@link SecureRandom}
 */
public record EntropySource(String description, SecureRandomSupplier randomSupplier) {

    public static EntropySource systemDefault() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static EntropySource of(final String algorithm, final String provider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static EntropySource strong() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
