// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.utils.blocks;

import com.hedera.hapi.block.stream.output.MapChangeKey;
import com.hedera.hapi.block.stream.output.MapChangeValue;
import com.hedera.hapi.block.stream.output.QueuePushChange;
import com.hedera.hapi.block.stream.output.SingletonUpdateChange;
import com.hedera.hapi.block.stream.output.StateIdentifier;
import com.hedera.hapi.node.base.AccountTokenAssociation;
import com.hedera.hapi.node.state.common.EntityIDPair;
import com.hedera.hapi.node.state.common.EntityNumber;
import com.hedera.hapi.node.state.primitives.ProtoBytes;
import com.hedera.hapi.node.state.primitives.ProtoLong;
import com.hedera.hapi.node.state.primitives.ProtoString;
import edu.umd.cs.findbugs.annotations.NonNull;

public final class BlockStreamUtils {

    private static final String UPGRADE_DATA_FILE_NUM_FORMAT = "FileService.UPGRADE_DATA_%d";

    private BlockStreamUtils() {
    }

    public static String stateNameOf(final int stateId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object singletonPutFor(@NonNull final SingletonUpdateChange singletonUpdateChange) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object queuePushFor(@NonNull final QueuePushChange queuePushChange) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object mapKeyFor(@NonNull final MapChangeKey mapChangeKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object mapValueFor(@NonNull final MapChangeValue mapChangeValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static EntityIDPair pairFrom(@NonNull final AccountTokenAssociation tokenAssociation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
