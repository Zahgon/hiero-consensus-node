// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.workflows.ingest;

import static com.hedera.hapi.node.base.ResponseCodeEnum.OK;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.ResponseCodeEnum;
import com.hedera.hapi.node.transaction.TransactionResponse;
import com.hedera.node.app.quiescence.TxPipelineTracker;
import com.hedera.node.app.spi.workflows.HandleException;
import com.hedera.node.app.spi.workflows.InsufficientBalanceException;
import com.hedera.node.app.spi.workflows.PreCheckException;
import com.hedera.node.app.throttle.ThrottleUsage;
import com.hedera.node.config.ConfigProvider;
import com.hedera.node.config.data.QuiescenceConfig;
import com.hedera.pbj.runtime.io.buffer.BufferedData;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.swirlds.common.utility.AutoCloseableWrapper;
import com.swirlds.state.State;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.function.Supplier;
import javax.inject.Inject;
import javax.inject.Singleton;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Implementation of {@link IngestWorkflow}
 */
@Singleton
public final class IngestWorkflowImpl implements IngestWorkflow {

    private static final Logger logger = LogManager.getLogger(IngestWorkflowImpl.class);

    private final Supplier<AutoCloseableWrapper<State>> stateAccessor;

    private final IngestChecker ingestChecker;

    private final SubmissionManager submissionManager;

    private final TxPipelineTracker txPipelineTracker;

    private final ConfigProvider configProvider;

    private final boolean quiescenceEnabled;

    /**
     * Constructor of {@code IngestWorkflowImpl}
     * @param stateAccessor a {@link Supplier} that provides the latest immutable state
     * @param ingestChecker the {@link IngestChecker} with specific checks of an ingest-workflow
     * @param submissionManager the {@link SubmissionManager} to submit transactions to the platform
     * @param configProvider the {@link ConfigProvider} to provide the configuration
     * @throws NullPointerException if one of the arguments is {@code null}
     */
    @Inject
    public IngestWorkflowImpl(@NonNull final Supplier<AutoCloseableWrapper<State>> stateAccessor, @NonNull final IngestChecker ingestChecker, @NonNull final SubmissionManager submissionManager, @NonNull final TxPipelineTracker txPipelineTracker, @NonNull final ConfigProvider configProvider) {
        this.stateAccessor = requireNonNull(stateAccessor);
        this.ingestChecker = requireNonNull(ingestChecker);
        this.submissionManager = requireNonNull(submissionManager);
        this.txPipelineTracker = requireNonNull(txPipelineTracker);
        this.configProvider = requireNonNull(configProvider);
        this.quiescenceEnabled = configProvider.getConfiguration().getConfigData(QuiescenceConfig.class).enabled();
    }

    @Override
    public void submitTransaction(@NonNull final Bytes requestBuffer, @NonNull final BufferedData responseBuffer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
