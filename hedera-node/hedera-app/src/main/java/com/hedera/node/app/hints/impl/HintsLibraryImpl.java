// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hints.impl;

import static java.util.Objects.requireNonNull;
import com.hedera.cryptography.hints.AggregationAndVerificationKeys;
import com.hedera.cryptography.hints.HintsLibraryBridge;
import com.hedera.node.app.hints.HintsLibrary;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Arrays;
import java.util.Map;
import java.util.SortedMap;
import java.util.SplittableRandom;

/**
 * Default implementation of {@link HintsLibrary}.
 */
public class HintsLibraryImpl implements HintsLibrary {

    private static final SplittableRandom RANDOM = new SplittableRandom();

    private static final HintsLibraryBridge BRIDGE = HintsLibraryBridge.getInstance();

    private static final int MIN_AGGREGATION_KEY_LENGTH = 49;

    public static final int VK_LENGTH = 1096;

    @Override
    public Bytes newCrs(final short n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Bytes updateCrs(@NonNull final Bytes crs, @NonNull final Bytes entropy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean verifyCrsUpdate(@NonNull Bytes oldCrs, @NonNull Bytes newCrs, @NonNull Bytes proof) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Bytes newBlsPrivateKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Bytes computeHints(@NonNull final Bytes crs, @NonNull final Bytes blsPrivateKey, final int partyId, final int n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean validateHintsKey(@NonNull final Bytes crs, @NonNull final Bytes hintsKey, final int partyId, final int n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public AggregationAndVerificationKeys preprocess(@NonNull final Bytes crs, @NonNull final SortedMap<Integer, Bytes> hintsKeys, @NonNull final SortedMap<Integer, Long> weights, final int n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Bytes signBls(@NonNull final Bytes message, @NonNull final Bytes privateKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean verifyBls(@NonNull final Bytes crs, @NonNull final Bytes signature, @NonNull final Bytes message, @NonNull final Bytes aggregationKey, int partyId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Bytes aggregateSignatures(@NonNull final Bytes crs, @NonNull final Bytes aggregationKey, @NonNull final Bytes verificationKey, @NonNull final Map<Integer, Bytes> partialSignatures) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean verifyAggregate(@NonNull final Bytes signature, @NonNull final Bytes message, @NonNull final Bytes verificationKey, final long thresholdNumerator, long thresholdDenominator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
