// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.systemcontracts.hts;

import com.esaulpaugh.headlong.abi.Tuple;
import com.esaulpaugh.headlong.abi.TupleType;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import org.apache.tuweni.bytes.Bytes;
import org.hyperledger.besu.datatypes.Address;
import org.hyperledger.besu.evm.log.Log;
import org.hyperledger.besu.evm.log.LogTopic;

public class LogBuilder {

    private Address logger;

    private final List<Object> data = new ArrayList<>();

    private final List<LogTopic> topics = new ArrayList<>();

    final StringBuilder tupleTypes = new StringBuilder("(");

    public static LogBuilder logBuilder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LogBuilder forLogger(final Address logger) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LogBuilder forEventSignature(final Bytes eventSignature) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LogBuilder forDataItem(final Object dataItem) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LogBuilder forIndexedArgument(final Object param) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Log build() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Object convertDataItem(final Object param) {
        if (param instanceof Address address) {
            return convertBesuAddressToHeadlongAddress(address);
        } else if (param instanceof Long numeric) {
            return BigInteger.valueOf(numeric);
        } else {
            return param;
        }
    }

    private static LogTopic generateLogTopic(final Object param) {
        byte[] array = new byte[] {};
        if (param instanceof Address address) {
            array = address.toArray();
        } else if (param instanceof BigInteger numeric) {
            array = numeric.toByteArray();
        } else if (param instanceof Long numeric) {
            array = BigInteger.valueOf(numeric).toByteArray();
        } else if (param instanceof Boolean bool) {
            array = new byte[] { (byte) (Boolean.TRUE.equals(bool) ? 1 : 0) };
        } else if (param instanceof Bytes bytes) {
            array = bytes.toArray();
        }
        return LogTopic.wrap(Bytes.wrap(expandByteArrayTo32Length(array)));
    }

    private static void addTupleType(final Object param, final StringBuilder stringBuilder) {
        if (param instanceof Address) {
            stringBuilder.append("address,");
        } else if (param instanceof BigInteger || param instanceof Long) {
            stringBuilder.append("uint256,");
        } else if (param instanceof Boolean) {
            stringBuilder.append("bool,");
        }
    }

    public static byte[] expandByteArrayTo32Length(final byte[] bytesToExpand) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static com.esaulpaugh.headlong.abi.Address convertBesuAddressToHeadlongAddress(@NonNull final Address address) {
        return com.esaulpaugh.headlong.abi.Address.wrap(com.esaulpaugh.headlong.abi.Address.toChecksumAddress(address.toUnsignedBigInteger()));
    }
}
