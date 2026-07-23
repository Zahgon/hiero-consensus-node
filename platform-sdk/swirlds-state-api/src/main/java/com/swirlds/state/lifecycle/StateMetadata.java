// SPDX-License-Identifier: Apache-2.0
package com.swirlds.state.lifecycle;

import static java.util.Objects.requireNonNull;
import static org.hiero.base.utility.CommonUtils.getNormalisedStringBytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import org.hiero.base.utility.NonCryptographicHashing;

/**
 * Holds metadata related to a registered service's state.
 *
 * @param <K> The type of the state key
 * @param <V> The type of the state value
 */
public final class StateMetadata<K, V> {

    private final String serviceName;

    private final StateDefinition<K, V> stateDefinition;

    /**
     * Create an instance.
     *
     * @param serviceName The name of the service
     * @param stateDefinition The {@link StateDefinition}
     */
    public StateMetadata(@NonNull String serviceName, @NonNull StateDefinition<K, V> stateDefinition) {
        requireNonNull(stateDefinition, "stateDefinition must not be null");
        this.serviceName = validateServiceName(serviceName);
        this.stateDefinition = stateDefinition;
    }

    // Will be moved to `NonCryptographicHashing` with
    // https://github.com/swirlds/swirlds-platform/issues/6421
    public static long hashString(@NonNull final String s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Will be moved to `NonCryptographicHashing` with
    // https://github.com/swirlds/swirlds-platform/issues/6421
    private static long hashBytes(@NonNull final byte[] bytes) {
        // Go through the bytes. Conceptually, we get 8 bytes at a time, joined as a long,
        // and then xor it with our running hash. Then pass that into the hash64 function.
        // First, we divide the byte array into 8-byte blocks, and process them.
        final int numBlocks = bytes.length / 8;
        long hash = 0;
        for (int i = 0; i < (numBlocks * 8); i += 8) {
            hash ^= ((long) bytes[i] << 56);
            hash ^= ((long) bytes[i + 1] << 48);
            hash ^= ((long) bytes[i + 2] << 40);
            hash ^= ((long) bytes[i + 3] << 32);
            hash ^= (bytes[i + 4] << 24);
            hash ^= (bytes[i + 5] << 16);
            hash ^= (bytes[i + 6] << 8);
            hash ^= (bytes[i + 7]);
            hash = NonCryptographicHashing.hash64(hash);
        }
        // There may be 0 <= N <= 7 remaining bytes. Process these bytes
        final int numRemainingBytes = bytes.length - (numBlocks * 8);
        if (numRemainingBytes > 0) {
            for (int shift = numRemainingBytes * 8, i = (numBlocks * 8); i < bytes.length; i++, shift -= 8) {
                hash ^= ((long) bytes[i] << shift);
            }
            hash = NonCryptographicHashing.hash64(hash);
        }
        // We're done!
        return hash;
    }

    @NonNull
    public static String validateServiceName(@NonNull final String serviceName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static String validateStateKey(@NonNull final String stateKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static String validateIdentifier(@NonNull final String stateKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String computeLabel(@NonNull final String serviceName, @NonNull final String stateKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String computeLabel(@NonNull final String serviceName, final int stateId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Simple utility for checking whether the character is an underscore or dash on the ASCII
     * table.
     *
     * @param ch The character to check
     * @return True if the character is the underscore or dash character on the ascii table
     */
    private static boolean isAsciiUnderscoreOrDash(char ch) {
        return ch == '-' || ch == '_';
    }

    /**
     * Simple utility for checking whether the given character is A-Z or a-z on the ascii table.
     *
     * @param ch The character to check
     * @return True if the character is A-Z or a-z
     */
    private static boolean isAsciiLetter(char ch) {
        return (ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z');
    }

    /**
     * Simple utility to check whether the given character is a numeric digit between 0-9
     *
     * @param ch The character to check
     * @return True if the character is between ascii 0-9.
     */
    private static boolean isAsciiNumber(char ch) {
        return ch >= '0' && ch <= '9';
    }

    public String serviceName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public StateDefinition<K, V> stateDefinition() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
