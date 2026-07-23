// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.utils;

import static com.hedera.node.app.hapi.utils.ByteStringUtils.unwrapUnsafelyIfPossible;
import static com.hedera.node.app.hapi.utils.CommonPbjConverters.fromPbj;
import static com.hedera.node.app.hapi.utils.CommonPbjConverters.toPbj;
import static java.lang.System.arraycopy;
import static java.util.Objects.requireNonNull;
import static org.hiero.base.crypto.Cryptography.NULL_HASH;
import com.google.common.primitives.Longs;
import com.google.protobuf.ByteString;
import com.google.protobuf.InvalidProtocolBufferException;
import com.hedera.hapi.node.base.ScheduleID;
import com.hedera.hapi.util.HapiUtils;
import com.hedera.hapi.util.UnknownHederaFunctionality;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.hederahashgraph.api.proto.java.HederaFunctionality;
import com.hederahashgraph.api.proto.java.SignatureMap;
import com.hederahashgraph.api.proto.java.SignedTransaction;
import com.hederahashgraph.api.proto.java.Timestamp;
import com.hederahashgraph.api.proto.java.TransactionBody;
import com.hederahashgraph.api.proto.java.TransactionOrBuilder;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Instant;
import java.util.Base64;
import org.hiero.base.crypto.DigestType;

public final class CommonUtils {

    private CommonUtils() {
        throw new UnsupportedOperationException("Utility Class");
    }

    public static String base64encode(final byte[] bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ByteString extractTransactionBodyByteString(final TransactionOrBuilder transaction) throws InvalidProtocolBufferException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte[] extractTransactionBodyBytes(final TransactionOrBuilder transaction) throws InvalidProtocolBufferException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TransactionBody extractTransactionBodyUnchecked(final TransactionOrBuilder transaction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TransactionBody extractTransactionBody(final TransactionOrBuilder transaction) throws InvalidProtocolBufferException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SignatureMap extractSignatureMap(final TransactionOrBuilder transaction) throws InvalidProtocolBufferException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static MessageDigest sha384DigestOrThrow() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // SHA-384 hash functions with the default-provided message digest
    // ** BEGIN Bytes Variants **
    // (FUTURE) Rename since 'no throw' is confusing
    public static Bytes noThrowSha384HashOf(@NonNull final Bytes bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Bytes sha384HashOfAll(final Bytes... allBytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Bytes hashOfAll(@NonNull final MessageDigest digest, @NonNull final Bytes... allBytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ** BEGIN byte[] Variants **
    // (FUTURE) Rename since 'no throw' is confusing
    public static byte[] noThrowSha384HashOf(final byte[] byteArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Bytes sha384HashOfAll(final byte[]... bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte[] sha384HashOf(final byte[]... bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Bytes sha384HashOf(@NonNull final Bytes first, @NonNull final Bytes second, @NonNull final byte[] third) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte[] hashOfAll(@NonNull final MessageDigest digest, @NonNull final byte[]... bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean productWouldOverflow(final long multiplier, final long multiplicand) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static HederaFunctionality functionOf(@NonNull final TransactionBody txn) throws UnknownHederaFunctionality {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte[] asEvmAddress(final long num) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Instant timestampToInstant(final Timestamp timestamp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Instant pbjTimestampToInstant(final com.hedera.hapi.node.base.Timestamp timestamp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static com.hederahashgraph.api.proto.java.ScheduleID asScheduleId(final long shard, final long realm, @NonNull final com.esaulpaugh.headlong.abi.Address address) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long clampedAdd(final long addendA, final long addendB) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long clampedMultiply(final long a, final long b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Bytes inputOrNullHash(@Nullable final Bytes maybeHash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
