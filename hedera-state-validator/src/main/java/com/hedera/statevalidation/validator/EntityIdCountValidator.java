// SPDX-License-Identifier: Apache-2.0
package com.hedera.statevalidation.validator;

import static com.hedera.node.app.service.entityid.impl.schemas.V0590EntityIdSchema.ENTITY_COUNTS_STATE_ID;
import static com.hedera.statevalidation.util.ConfigUtils.NET_NAME;
import static com.hedera.statevalidation.validator.EntityIdUniquenessValidator.ENTITY_ID_GROUP;
import com.hedera.hapi.node.state.entity.EntityCounts;
import com.hedera.hapi.platform.state.StateKey;
import com.hedera.node.app.service.entityid.EntityIdService;
import com.hedera.pbj.runtime.ParseException;
import com.hedera.statevalidation.validator.util.ValidationException;
import com.swirlds.state.merkle.VirtualMapState;
import com.swirlds.state.spi.ReadableSingletonState;
import com.swirlds.virtualmap.datasource.VirtualLeafBytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;

/**
 * @see LeafBytesValidator
 */
public class EntityIdCountValidator implements LeafBytesValidator {

    public static final String ENTITY_ID_COUNT_NAME = "entityIdCount";

    private EntityCounts entityCounts;

    private final AtomicLong accountCount = new AtomicLong(0);

    private final AtomicLong aliasesCount = new AtomicLong(0);

    private final AtomicLong tokenCount = new AtomicLong(0);

    private final AtomicLong tokenRelCount = new AtomicLong(0);

    private final AtomicLong nftsCount = new AtomicLong(0);

    private final AtomicLong airdropsCount = new AtomicLong(0);

    private final AtomicLong stakingInfoCount = new AtomicLong(0);

    private final AtomicLong topicCount = new AtomicLong(0);

    private final AtomicLong fileCount = new AtomicLong(0);

    private final AtomicLong nodesCount = new AtomicLong(0);

    private final AtomicLong scheduleCount = new AtomicLong(0);

    private final AtomicLong contractStorageCount = new AtomicLong(0);

    private final AtomicLong contractBytecodeCount = new AtomicLong(0);

    private final AtomicLong hookCount = new AtomicLong(0);

    private final AtomicLong evmHookStorageCount = new AtomicLong(0);

    @Override
    @NonNull
    public String getGroup() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void initialize(@NonNull final VirtualMapState state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void processLeafBytes(long dataLocation, @NonNull final VirtualLeafBytes<?> leafBytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void validate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
