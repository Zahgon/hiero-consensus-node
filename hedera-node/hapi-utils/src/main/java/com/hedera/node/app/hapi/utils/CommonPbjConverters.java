// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.utils;

import static com.hedera.node.app.hapi.utils.ByteStringUtils.unwrapUnsafelyIfPossible;
import static com.hedera.pbj.runtime.Codec.DEFAULT_MAX_DEPTH;
import static com.hederahashgraph.api.proto.java.HederaFunctionality.*;
import static java.util.Objects.requireNonNull;
import com.google.protobuf.ByteString;
import com.google.protobuf.GeneratedMessage;
import com.google.protobuf.InvalidProtocolBufferException;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.ContractID;
import com.hedera.hapi.node.base.FeeComponents;
import com.hedera.hapi.node.base.FeeData;
import com.hedera.hapi.node.base.FileID;
import com.hedera.hapi.node.base.HederaFunctionality;
import com.hedera.hapi.node.base.HookCall;
import com.hedera.hapi.node.base.Key;
import com.hedera.hapi.node.base.KeyList;
import com.hedera.hapi.node.base.ResponseCodeEnum;
import com.hedera.hapi.node.base.ResponseType;
import com.hedera.hapi.node.base.ScheduleID;
import com.hedera.hapi.node.base.ServiceEndpoint;
import com.hedera.hapi.node.base.SubType;
import com.hedera.hapi.node.base.Timestamp;
import com.hedera.hapi.node.base.TokenID;
import com.hedera.hapi.node.base.Transaction;
import com.hedera.hapi.node.scheduled.SchedulableTransactionBody;
import com.hedera.hapi.node.scheduled.ScheduleInfo;
import com.hedera.hapi.node.state.common.EntityNumber;
import com.hedera.hapi.node.state.file.File;
import com.hedera.hapi.node.transaction.CustomFee;
import com.hedera.hapi.node.transaction.ExchangeRate;
import com.hedera.hapi.node.transaction.Query;
import com.hedera.hapi.node.transaction.TransactionBody;
import com.hedera.hapi.node.transaction.TransactionRecord;
import com.hedera.pbj.runtime.Codec;
import com.hedera.pbj.runtime.ParseException;
import com.hedera.pbj.runtime.io.buffer.BufferedData;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.hedera.pbj.runtime.io.stream.WritableStreamingData;
import com.hederahashgraph.api.proto.java.AccountID.AccountCase;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.List;

public class CommonPbjConverters {

    public static final int MAX_PBJ_RECORD_SIZE = 33554432;

    @NonNull
    public static com.hederahashgraph.api.proto.java.Query fromPbj(@NonNull Query query) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static com.hederahashgraph.api.proto.java.HookCall fromPbj(@NonNull final HookCall hookCall) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static com.hederahashgraph.api.proto.java.File fromPbj(@Nullable File file) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static com.hederahashgraph.api.proto.java.EntityNumber fromPbj(@NonNull EntityNumber entityNumber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static com.hederahashgraph.api.proto.java.TransactionBody fromPbj(@NonNull TransactionBody tx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static List<com.hederahashgraph.api.proto.java.ServiceEndpoint> fromPbj(@NonNull final List<ServiceEndpoint> endpoint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static List<ServiceEndpoint> toPbj(@NonNull final List<com.hederahashgraph.api.proto.java.ServiceEndpoint> endpoint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static com.hederahashgraph.api.proto.java.ServiceEndpoint fromPbj(@NonNull ServiceEndpoint endpoint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static com.hederahashgraph.api.proto.java.Key fromPbj(@NonNull Key keyValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> byte[] asBytes(@NonNull Codec<T> codec, @NonNull T tx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static byte[] asBytes(@NonNull Bytes b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static com.hederahashgraph.api.proto.java.ResponseType fromPbjResponseType(@NonNull final ResponseType responseType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T, R extends GeneratedMessage> R pbjToProto(final T pbj, final Class<T> pbjClass, final Class<R> protoClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static com.hederahashgraph.api.proto.java.FileID fromPbj(final FileID someFileId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static com.hederahashgraph.api.proto.java.TransactionRecord fromPbj(@NonNull TransactionRecord tx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static com.hederahashgraph.api.proto.java.CustomFee fromPbj(@NonNull final CustomFee customFee) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private interface ProtoParser<R extends GeneratedMessage> {

        R parseFrom(byte[] bytes) throws InvalidProtocolBufferException;
    }

    private static <T, R extends GeneratedMessage> R explicitPbjToProto(@NonNull final T pbj, @NonNull final Codec<T> pbjCodec, @NonNull final ProtoParser<R> protoParser) {
        requireNonNull(pbj);
        requireNonNull(pbjCodec);
        requireNonNull(protoParser);
        try {
            return protoParser.parseFrom(asBytes(pbjCodec, pbj));
        } catch (InvalidProtocolBufferException e) {
            // Should be impossible
            throw new IllegalStateException("Serialization failure for " + pbj, e);
        }
    }

    @NonNull
    public static com.hederahashgraph.api.proto.java.SubType fromPbj(@NonNull SubType subType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static TokenID toPbj(@NonNull com.hederahashgraph.api.proto.java.TokenID tokenID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static ScheduleID toPbj(@NonNull com.hederahashgraph.api.proto.java.ScheduleID tokenID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static AccountID toPbj(@NonNull com.hederahashgraph.api.proto.java.AccountID accountID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static ContractID toPbj(@NonNull com.hederahashgraph.api.proto.java.ContractID contractID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static EntityNumber toPbj(@NonNull com.hederahashgraph.api.proto.java.EntityNumber entityNumber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static <T extends GeneratedMessage, R> R protoToPbj(@NonNull final T proto, @NonNull final Class<R> pbjClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static HederaFunctionality toPbj(@NonNull com.hederahashgraph.api.proto.java.HederaFunctionality function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static com.hederahashgraph.api.proto.java.HederaFunctionality fromPbj(@NonNull final HederaFunctionality function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static SubType toPbj(@NonNull com.hederahashgraph.api.proto.java.SubType subType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static ResponseCodeEnum toPbj(@NonNull com.hederahashgraph.api.proto.java.ResponseCodeEnum code) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static com.hederahashgraph.api.proto.java.ContractID fromPbj(@NonNull final ContractID contractID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static ByteString fromPbj(@NonNull Bytes bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static com.hederahashgraph.api.proto.java.Timestamp fromPbj(@NonNull Timestamp now) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static com.hederahashgraph.api.proto.java.ScheduleInfo fromPbj(@NonNull ScheduleInfo pbjValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static com.hederahashgraph.api.proto.java.Transaction fromPbj(@NonNull Transaction pbjValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static com.hederahashgraph.api.proto.java.FeeData fromPbj(@NonNull FeeData feeData) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static com.hederahashgraph.api.proto.java.FeeComponents fromPbj(@NonNull FeeComponents feeComponents) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FileID toPbj(com.hederahashgraph.api.proto.java.FileID fileID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static com.hederahashgraph.api.proto.java.AccountID fromPbj(@NonNull AccountID accountID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static Key toPbj(@NonNull com.hederahashgraph.api.proto.java.Key keyValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Timestamp toPbj(@NonNull com.hederahashgraph.api.proto.java.Timestamp t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static com.hederahashgraph.api.proto.java.ExchangeRate fromPbj(@NonNull ExchangeRate exchangeRate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static TransactionBody toPbj(@NonNull com.hederahashgraph.api.proto.java.TransactionBody txBody) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static byte[] asBytes(@NonNull BufferedData b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static com.hederahashgraph.api.proto.java.SchedulableTransactionBody fromPbj(@NonNull SchedulableTransactionBody tx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Bytes fromByteString(ByteString contents) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ServiceEndpoint toPbj(@NonNull com.hederahashgraph.api.proto.java.ServiceEndpoint t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
