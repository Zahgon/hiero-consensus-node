// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.file.impl;

import com.hedera.node.app.service.addressbook.ReadableNodeStore;
import com.hedera.node.app.service.file.FileService;
import com.hedera.node.app.service.file.impl.calculator.FileAppendFeeCalculator;
import com.hedera.node.app.service.file.impl.calculator.FileCreateFeeCalculator;
import com.hedera.node.app.service.file.impl.calculator.FileDeleteFeeCalculator;
import com.hedera.node.app.service.file.impl.calculator.FileGetContentsFeeCalculator;
import com.hedera.node.app.service.file.impl.calculator.FileGetInfoFeeCalculator;
import com.hedera.node.app.service.file.impl.calculator.FileSystemDeleteFeeCalculator;
import com.hedera.node.app.service.file.impl.calculator.FileSystemUndeleteFeeCalculator;
import com.hedera.node.app.service.file.impl.calculator.FileUpdateFeeCalculator;
import com.hedera.node.app.service.file.impl.schemas.V0490FileSchema;
import com.hedera.node.app.spi.RpcService;
import com.hedera.node.app.spi.fees.QueryFeeCalculator;
import com.hedera.node.app.spi.fees.ServiceFeeCalculator;
import com.hedera.node.app.spi.workflows.SystemContext;
import com.hedera.node.config.data.FeesConfig;
import com.swirlds.state.lifecycle.SchemaRegistry;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Set;
import javax.inject.Inject;

/**
 * Standard implementation of the {@link FileService} {@link RpcService}.
 */
public final class FileServiceImpl implements FileService {

    public static final long THREE_MONTHS_IN_SECONDS = 7776000L;

    public static final String DEFAULT_MEMO = "";

    private final V0490FileSchema fileSchema = new V0490FileSchema();

    /**
     * Constructs a {@link FileServiceImpl}.
     */
    @Inject
    public FileServiceImpl() {
        // No-op
    }

    @Override
    public void registerSchemas(@NonNull final SchemaRegistry registry) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void createSystemEntities(@NonNull final SystemContext context, @NonNull final ReadableNodeStore nodeStore) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public V0490FileSchema fileSchema() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void updateAddressBookAndNodeDetailsAfterFreeze(@NonNull final SystemContext context, @NonNull final ReadableNodeStore nodeStore) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<ServiceFeeCalculator> serviceFeeCalculators() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<QueryFeeCalculator> queryFeeCalculators() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
