// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.file.impl.handlers;

import static com.hedera.hapi.node.base.ResponseCodeEnum.AUTORENEW_DURATION_NOT_IN_RANGE;
import static com.hedera.hapi.node.base.ResponseCodeEnum.FILE_DELETED;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_FILE_ID;
import static com.hedera.hapi.node.base.ResponseCodeEnum.MAX_FILE_SIZE_EXCEEDED;
import static com.hedera.hapi.node.base.ResponseCodeEnum.UNAUTHORIZED;
import static com.hedera.node.app.service.file.impl.FileServiceImpl.DEFAULT_MEMO;
import static com.hedera.node.app.service.file.impl.utils.FileServiceUtils.preValidate;
import static com.hedera.node.app.service.file.impl.utils.FileServiceUtils.validateAndAddRequiredKeys;
import static com.hedera.node.app.spi.workflows.HandleContext.TransactionCategory.CHILD;
import static com.hedera.node.app.spi.workflows.HandleContext.TransactionCategory.PRECEDING;
import static com.hedera.node.app.spi.workflows.HandleException.validateFalse;
import static com.hedera.node.app.spi.workflows.HandleException.validateTrue;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.FileID;
import com.hedera.hapi.node.base.HederaFunctionality;
import com.hedera.hapi.node.base.SubType;
import com.hedera.hapi.node.base.Timestamp;
import com.hedera.hapi.node.file.FileUpdateTransactionBody;
import com.hedera.hapi.node.state.file.File;
import com.hedera.node.app.hapi.fees.usage.SigUsage;
import com.hedera.node.app.hapi.fees.usage.file.ExtantFileContext;
import com.hedera.node.app.hapi.fees.usage.file.FileOpsUsage;
import com.hedera.node.app.hapi.utils.CommonPbjConverters;
import com.hedera.node.app.hapi.utils.fee.SigValueObj;
import com.hedera.node.app.service.file.FileSignatureWaivers;
import com.hedera.node.app.service.file.ReadableFileStore;
import com.hedera.node.app.service.file.impl.WritableFileStore;
import com.hedera.node.app.service.file.impl.WritableUpgradeFileStore;
import com.hedera.node.app.spi.authorization.SystemPrivilege;
import com.hedera.node.app.spi.fees.FeeContext;
import com.hedera.node.app.spi.fees.Fees;
import com.hedera.node.app.spi.validation.AttributeValidator;
import com.hedera.node.app.spi.workflows.HandleContext;
import com.hedera.node.app.spi.workflows.HandleException;
import com.hedera.node.app.spi.workflows.PreCheckException;
import com.hedera.node.app.spi.workflows.PreHandleContext;
import com.hedera.node.app.spi.workflows.PureChecksContext;
import com.hedera.node.app.spi.workflows.TransactionHandler;
import com.hedera.node.app.spi.workflows.record.StreamBuilder;
import com.hedera.node.config.data.AccountsConfig;
import com.hedera.node.config.data.FilesConfig;
import com.hedera.node.config.data.LedgerConfig;
import com.hedera.node.config.types.LongPair;
import com.hederahashgraph.api.proto.java.FeeData;
import com.hederahashgraph.api.proto.java.KeyList;
import edu.umd.cs.findbugs.annotations.NonNull;
import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * This class contains all workflow-related functionality regarding {@link HederaFunctionality#FILE_UPDATE}.
 */
@Singleton
public class FileUpdateHandler implements TransactionHandler {

    private static final Timestamp EXPIRE_NEVER = Timestamp.newBuilder().seconds(Long.MAX_VALUE - 1).build();

    private final FileOpsUsage fileOpsUsage;

    private final FileSignatureWaivers fileSignatureWaivers;

    /**
     * Constructs a {@link FileUpdateHandler} with the given {@link FileOpsUsage} and {@link FileSignatureWaivers}.
     * @param fileOpsUsage the file operation usage calculator
     * @param fileSignatureWaivers the file signature waivers
     */
    @Inject
    public FileUpdateHandler(final FileOpsUsage fileOpsUsage, final FileSignatureWaivers fileSignatureWaivers) {
        this.fileOpsUsage = fileOpsUsage;
        this.fileSignatureWaivers = fileSignatureWaivers;
    }

    @Override
    public void pureChecks(@NonNull final PureChecksContext context) throws PreCheckException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void preHandle(@NonNull final PreHandleContext context) throws PreCheckException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void handle(@NonNull final HandleContext handleContext) throws HandleException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public Fees calculateFees(@NonNull FeeContext feeContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void handleUpdateUpgradeFile(FileUpdateTransactionBody fileUpdate, HandleContext handleContext) {
        final var fileStore = handleContext.storeFactory().writableStore(WritableUpgradeFileStore.class);
        // empty old upgrade file
        FileID fileId = fileUpdate.fileIDOrThrow();
        if (fileUpdate.contents() != null && fileUpdate.contents().length() > 0) {
            fileStore.resetFileContents(fileId);
            fileStore.addUpgradeContent(fileId, fileUpdate.contents());
        }
        // Note that upgrade file memos are generated programmatically
        // as the SHA-384 hash of their contents
        final var file = new File.Builder().fileId(fileId).deleted(false).expirationSecond(fileUpdate.expirationTimeOrElse(EXPIRE_NEVER).seconds()).build();
        fileStore.add(file);
    }

    private void resolveMutableBuilderAttributes(@NonNull final FileUpdateTransactionBody op, @NonNull final File.Builder builder, @NonNull final FilesConfig filesConfig, @NonNull final File file, @NonNull final FileID fileId, @NonNull final AccountsConfig accountsConfig, @NonNull final AccountID payerId) {
        if (op.hasKeys()) {
            builder.keys(op.keys());
        } else {
            builder.keys(file.keys());
        }
        final var contentLength = op.contents().length();
        final var zeroLengthShouldClearTarget = accountsConfig.isSuperuser(payerId) && filesConfig.isOverrideFile(fileId);
        if (contentLength > 0 || zeroLengthShouldClearTarget) {
            if (contentLength > filesConfig.maxSizeKb() * 1024L) {
                throw new HandleException(MAX_FILE_SIZE_EXCEEDED);
            }
            builder.contents(op.contents());
        } else {
            builder.contents(file.contents());
        }
        if (op.hasMemo()) {
            builder.memo(op.memo());
        } else {
            builder.memo(file.memo());
        }
        if (op.hasExpirationTime() && op.expirationTime().seconds() > file.expirationSecond()) {
            builder.expirationSecond(op.expirationTime().seconds());
        } else {
            builder.expirationSecond(file.expirationSecond());
        }
    }

    private void validateAutoRenew(FileUpdateTransactionBody op, HandleContext handleContext) {
        if (op.hasExpirationTime()) {
            final var category = handleContext.savepointStack().getBaseBuilder(StreamBuilder.class).category();
            final var isInternalDispatch = category == CHILD || category == PRECEDING;
            final long startSeconds = isInternalDispatch ? handleContext.consensusNow().getEpochSecond() : handleContext.body().transactionID().transactionValidStart().seconds();
            final long effectiveDuration = op.expirationTime().seconds() - startSeconds;
            final var ledgerConfig = handleContext.configuration().getConfigData(LedgerConfig.class);
            final long maxEntityLifetime = ledgerConfig.autoRenewPeriodMaxDuration();
            final long minEntityLifetime = ledgerConfig.autoRenewPeriodMinDuration();
            validateTrue(effectiveDuration >= minEntityLifetime && effectiveDuration <= maxEntityLifetime, AUTORENEW_DURATION_NOT_IN_RANGE);
        }
    }

    public static boolean wantsToMutateNonExpiryField(@NonNull final FileUpdateTransactionBody op) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void validateMaybeNewMemo(@NonNull final AttributeValidator attributeValidator, @NonNull final FileUpdateTransactionBody op) {
        if (op.hasMemo()) {
            attributeValidator.validateMemo(op.memo());
        }
    }

    private FeeData usageGiven(final com.hederahashgraph.api.proto.java.TransactionBody txn, final SigValueObj svo, final com.hederahashgraph.api.proto.java.File file) {
        final var sigUsage = new SigUsage(svo.getTotalSigCount(), svo.getSignatureSize(), svo.getPayerAcctSigCount());
        if (file != null) {
            final var contents = file.getContents();
            final var ctx = ExtantFileContext.newBuilder().setCurrentSize(contents == null ? 0 : contents.size()).setCurrentWacl(file.getKeys()).setCurrentMemo(file.getMemo()).setCurrentExpiry(file.getExpirationSecond()).build();
            return fileOpsUsage.fileUpdateUsage(txn, sigUsage, ctx);
        } else {
            final long now = txn.getTransactionID().getTransactionValidStart().getSeconds();
            return fileOpsUsage.fileUpdateUsage(txn, sigUsage, missingCtx(now));
        }
    }

    static ExtantFileContext missingCtx(final long now) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
