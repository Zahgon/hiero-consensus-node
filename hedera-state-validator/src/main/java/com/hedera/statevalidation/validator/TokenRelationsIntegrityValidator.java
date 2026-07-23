// SPDX-License-Identifier: Apache-2.0
package com.hedera.statevalidation.validator;

import static com.hedera.statevalidation.util.ConfigUtils.getVirtualMapValueParseMaxSizeBytes;
import static com.swirlds.state.merkle.StateUtils.getStateKeyForKv;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.TokenID;
import com.hedera.hapi.node.state.common.EntityIDPair;
import com.hedera.hapi.node.state.token.TokenRelation;
import com.hedera.node.app.service.entityid.EntityIdService;
import com.hedera.node.app.service.entityid.ReadableEntityIdStore;
import com.hedera.node.app.service.entityid.impl.ReadableEntityIdStoreImpl;
import com.hedera.node.app.service.token.impl.schemas.V0490TokenSchema;
import com.hedera.pbj.runtime.Codec;
import com.hedera.pbj.runtime.ParseException;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.hedera.statevalidation.validator.util.ValidationException;
import com.swirlds.state.merkle.StateKeyUtils;
import com.swirlds.state.merkle.StateValue;
import com.swirlds.state.merkle.VirtualMapState;
import com.swirlds.virtualmap.VirtualMap;
import com.swirlds.virtualmap.datasource.VirtualLeafBytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * @see LeafBytesValidator
 */
public class TokenRelationsIntegrityValidator implements LeafBytesValidator {

    private static final Logger log = LogManager.getLogger(TokenRelationsIntegrityValidator.class);

    public static final String TOKEN_RELATIONS_GROUP = "tokenRelations";

    private VirtualMap virtualMap;

    private long numTokenRelations = 0L;

    private final AtomicLong objectsProcessed = new AtomicLong(0);

    private final AtomicLong accountFailCounter = new AtomicLong(0);

    private final AtomicLong tokenFailCounter = new AtomicLong(0);

    private final AtomicLong nullObjectsCounter = new AtomicLong(0);

    private final AtomicLong unequalObjectsCounter = new AtomicLong(0);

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
