// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.infra;

import com.hedera.hapi.node.base.ContractID;
import com.hedera.hapi.node.state.contract.SlotKey;
import com.hedera.hapi.util.HapiUtils;
import com.hedera.node.app.service.contract.impl.state.StorageAccess;
import com.hedera.node.app.service.contract.impl.state.StorageAccesses;
import com.hedera.services.stream.proto.SidecarType;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.function.Function;
import org.apache.tuweni.units.bigints.UInt256;

/**
 * Tracks storage accesses for a particular transaction.
 */
public class StorageAccessTracker {

    private static final Function<ContractID, Map<UInt256, StorageAccess>> MAP_FACTORY = ignored -> new TreeMap<>();

    private final Map<ContractID, Map<UInt256, StorageAccess>> accessesByContract = new TreeMap<>(HapiUtils.CONTRACT_ID_COMPARATOR);

    public void trackIfFirstRead(final ContractID contractID, @NonNull final UInt256 key, @NonNull final UInt256 value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<StorageAccesses> getJustReads() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<StorageAccesses> getReadsMergedWith(@NonNull final List<StorageAccesses> writes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
