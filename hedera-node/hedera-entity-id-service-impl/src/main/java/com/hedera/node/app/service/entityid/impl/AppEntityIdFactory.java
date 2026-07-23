// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.entityid.impl;

import static java.lang.System.arraycopy;
import static java.util.Objects.requireNonNull;
import static org.hiero.base.utility.CommonUtils.hex;
import com.google.common.primitives.Ints;
import com.google.common.primitives.Longs;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.ContractID;
import com.hedera.hapi.node.base.FileID;
import com.hedera.hapi.node.base.ScheduleID;
import com.hedera.hapi.node.base.TokenID;
import com.hedera.hapi.node.base.TopicID;
import com.hedera.node.app.service.entityid.EntityIdFactory;
import com.hedera.node.config.data.HederaConfig;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.swirlds.config.api.Configuration;
import edu.umd.cs.findbugs.annotations.NonNull;

public class AppEntityIdFactory implements EntityIdFactory {

    private final long shard;

    private final long realm;

    public AppEntityIdFactory(@NonNull final Configuration bootstrapConfig) {
        requireNonNull(bootstrapConfig);
        final var hederaConfig = bootstrapConfig.getConfigData(HederaConfig.class);
        this.shard = hederaConfig.shard();
        this.realm = hederaConfig.realm();
    }

    @Override
    public TokenID newTokenId(final long number) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TopicID newTopicId(final long number) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ScheduleID newScheduleId(final long number) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public AccountID newAccountId(long number) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public AccountID newAccountIdWithAlias(@NonNull Bytes alias) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public AccountID newDefaultAccountId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FileID newFileId(long number) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ContractID newContractId(final long number) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ContractID newContractIdWithEvmAddress(@NonNull final Bytes evmAddress) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String hexLongZero(final long number) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
