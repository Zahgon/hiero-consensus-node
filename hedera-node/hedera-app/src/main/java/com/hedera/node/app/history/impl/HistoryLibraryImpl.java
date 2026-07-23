// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.history.impl;

import static com.hedera.cryptography.wraps.WRAPSLibraryBridge.SigningProtocolPhase.Aggregate;
import static com.hedera.cryptography.wraps.WRAPSLibraryBridge.SigningProtocolPhase.R1;
import static com.hedera.cryptography.wraps.WRAPSLibraryBridge.SigningProtocolPhase.R2;
import static com.hedera.cryptography.wraps.WRAPSLibraryBridge.SigningProtocolPhase.R3;
import static java.util.Objects.requireNonNull;
import com.hedera.cryptography.wraps.Proof;
import com.hedera.cryptography.wraps.SchnorrKeys;
import com.hedera.cryptography.wraps.WRAPSLibraryBridge;
import com.hedera.cryptography.wraps.WRAPSVerificationKey;
import com.hedera.node.app.history.HistoryLibrary;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Set;
import java.util.SplittableRandom;
import java.util.StringJoiner;

/**
 * Default implementation of the {@link HistoryLibrary}.
 */
public class HistoryLibraryImpl implements HistoryLibrary {

    private static final int SCHNORR_PUBLIC_KEY_LENGTH = (int) HistoryLibrary.MISSING_SCHNORR_KEY.length();

    public static final SplittableRandom RANDOM = new SplittableRandom();

    public static final WRAPSLibraryBridge WRAPS = WRAPSLibraryBridge.getInstance();

    public static final int WRAPS_VERIFICATION_KEY_LENGTH = 1768;

    public HistoryLibraryImpl() {
    }

    @Override
    public byte[] wrapsVerificationKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SchnorrKeys newSchnorrKeyPair() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte[] hashAddressBook(@NonNull final AddressBook addressBook) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte[] computeWrapsMessage(@NonNull final AddressBook addressBook, @NonNull final byte[] hintsVerificationKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte[] runWrapsPhaseR1(@NonNull final byte[] entropy, @NonNull final byte[] message, @NonNull final byte[] privateKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte[] runWrapsPhaseR2(@NonNull final byte[] entropy, @NonNull final byte[] message, @NonNull final byte[][] r1Messages, @NonNull final byte[] privateKey, @NonNull final AddressBook currentBook, @NonNull final Set<Long> r1NodeIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte[] runWrapsPhaseR3(@NonNull final byte[] entropy, @NonNull final byte[] message, @NonNull final byte[][] r1Messages, @NonNull final byte[][] r2Messages, @NonNull final byte[] privateKey, @NonNull final AddressBook currentBook, @NonNull final Set<Long> r1NodeIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte[] runAggregationPhase(@NonNull final byte[] message, @NonNull final byte[][] r1Messages, @NonNull final byte[][] r2Messages, @NonNull final byte[][] r3Messages, @NonNull final AddressBook currentBook, @NonNull final Set<Long> r1NodeIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean verifyAggregateSignature(@NonNull final byte[] message, @NonNull final long[] nodeIds, @NonNull final byte[][] publicKeys, @NonNull final long[] weights, @NonNull final byte[] signature) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Proof constructGenesisWrapsProof(@NonNull final byte[] genesisAddressBookHash, @NonNull final byte[] genesisHintsVerificationKey, @NonNull final byte[] aggregatedSignature, @NonNull final Set<Long> signers, @NonNull final AddressBook addressBook) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Proof constructIncrementalWrapsProof(@NonNull final byte[] genesisAddressBookHash, @NonNull final byte[] sourceProof, @NonNull final AddressBook sourceAddressBook, @NonNull final AddressBook targetAddressBook, @NonNull final byte[] targetHintsVerificationKey, @NonNull final byte[] aggregatedSignature, @NonNull final Set<Long> signers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean wrapsProverReady() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean verifyCompressedProof(@NonNull final byte[] compressedProof, @NonNull final byte[] ledgerId, @NonNull final byte[] metadata) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String hashAddressBookFailureDetails(@NonNull final AddressBook addressBook) {
        final var publicKeys = addressBook.publicKeys();
        final var weights = addressBook.weights();
        final var nodeIds = addressBook.nodeIds();
        final var publicKeyCount = publicKeys.length;
        final var weightCount = weights.length;
        final var nodeIdCount = nodeIds.length;
        final boolean publicKeyCountWithinMax = publicKeyCount <= WRAPSLibraryBridge.MAX_AB_SIZE;
        final boolean publicKeyCountMatchesWeights = publicKeyCount == weightCount;
        final boolean publicKeyCountMatchesNodeIds = publicKeyCount == nodeIdCount;
        final var weightValidation = describeWeightValidation(weights);
        final var publicKeyValidation = describePublicKeyValidation(publicKeys);
        final boolean bridgePrechecksPassed = publicKeyCountWithinMax && publicKeyCountMatchesWeights && publicKeyCountMatchesNodeIds && weightValidation.valid() && publicKeyValidation.valid();
        return "WRAPS.hashAddressBook() returned null. Validation details: " + "schnorrPublicKeys.length=" + publicKeyCount + ", weights.length=" + weightCount + ", nodeIds.length=" + nodeIdCount + ", schnorrPublicKeys.length<=" + WRAPSLibraryBridge.MAX_AB_SIZE + "=" + publicKeyCountWithinMax + ", schnorrPublicKeys.length==weights.length=" + publicKeyCountMatchesWeights + ", schnorrPublicKeys.length==nodeIds.length=" + publicKeyCountMatchesNodeIds + ", validateWeightsSum=" + weightValidation.valid() + " (" + weightValidation.details() + ")" + ", validateSchnorrPublicKeys=" + publicKeyValidation.valid() + " (" + publicKeyValidation.details() + ")" + ", bridgePrechecksPassed=" + bridgePrechecksPassed;
    }

    private static ValidationResult describeWeightValidation(@NonNull final long[] weights) {
        boolean allNonNegative = true;
        boolean overflowed = false;
        long sum = 0;
        final var negativeWeights = new StringJoiner(", ", "[", "]");
        for (int i = 0; i < weights.length; i++) {
            final var weight = weights[i];
            if (weight < 0) {
                allNonNegative = false;
                negativeWeights.add("#" + i + "=" + weight);
            }
            if (!overflowed) {
                try {
                    sum = Math.addExact(sum, weight);
                } catch (final ArithmeticException e) {
                    overflowed = true;
                }
            }
        }
        final boolean valid = allNonNegative && !overflowed;
        return new ValidationResult(valid, "allWeightsNonNegative=" + allNonNegative + ", negativeWeights=" + negativeWeights + ", sumOverflowed=" + overflowed + ", sum=" + (overflowed ? "overflow" : sum));
    }

    private static ValidationResult describePublicKeyValidation(@NonNull final byte[][] publicKeys) {
        boolean allNonNull = true;
        boolean allExpectedLength = true;
        final var details = new StringJoiner(", ", "[", "]");
        for (int i = 0; i < publicKeys.length; i++) {
            final var publicKey = publicKeys[i];
            final boolean nonNull = publicKey != null;
            final var length = nonNull ? Integer.toString(publicKey.length) : "null";
            final boolean expectedLength = nonNull && publicKey.length == SCHNORR_PUBLIC_KEY_LENGTH;
            allNonNull &= nonNull;
            allExpectedLength &= expectedLength;
            details.add("#" + i + "(nonNull=" + nonNull + ", length=" + length + ", length==" + SCHNORR_PUBLIC_KEY_LENGTH + "=" + expectedLength + ")");
        }
        final boolean valid = allNonNull && allExpectedLength;
        return new ValidationResult(valid, "allPublicKeysNonNull=" + allNonNull + ", allPublicKeysLength==" + SCHNORR_PUBLIC_KEY_LENGTH + "=" + allExpectedLength + ", publicKeyDetails=" + details);
    }

    private record ValidationResult(boolean valid, @NonNull String details) {
    }
}
