// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.utils;

import static com.hedera.hapi.streams.CallOperationType.OP_UNKNOWN;
import static com.hedera.hapi.streams.ContractActionType.NO_ACTION;
import static com.hedera.node.app.service.contract.impl.exec.utils.FrameUtils.entityIdFactory;
import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.hederaIdNumOfContractIn;
import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.tuweniToPbjBytes;
import static com.hedera.node.app.service.contract.impl.utils.OpcodeUtils.asCallOperationType;
import static java.nio.charset.StandardCharsets.UTF_8;
import com.hedera.hapi.node.base.ContractID;
import com.hedera.hapi.streams.ContractAction;
import com.hedera.hapi.streams.ContractActionType;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.function.BiConsumer;
import java.util.function.Function;
import org.hyperledger.besu.datatypes.Address;
import org.hyperledger.besu.evm.frame.MessageFrame;

/**
 * Helper class for pretty-printing, validating, and creating synthetic {@link ContractAction}s.
 */
public class ActionsHelper {

    private static final Bytes MISSING_ADDRESS_ERROR = Bytes.wrap("INVALID_SOLIDITY_ADDRESS".getBytes(UTF_8));

    public ContractAction createSynthActionForMissingAddressIn(@NonNull final MessageFrame frame, @NonNull final Address targetAddress) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isValid(@NonNull final ContractAction action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String prettyPrint(@NonNull final ContractAction action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private ContractID contractIdWith(@NonNull final MessageFrame frame, final long num) {
        return entityIdFactory(frame).newContractId(num);
    }

    private static int countNonNulls(@NonNull final Object... objs) {
        var count = 0;
        for (var obj : objs) {
            if (null != obj) {
                count++;
            }
        }
        return count;
    }
}
