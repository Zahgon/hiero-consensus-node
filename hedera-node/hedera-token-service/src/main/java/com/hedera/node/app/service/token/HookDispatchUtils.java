// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.token;

import static com.hedera.hapi.node.base.ResponseCodeEnum.HOOK_ID_REPEATED_IN_CREATION_DETAILS;
import static com.hedera.hapi.node.base.ResponseCodeEnum.REJECTED_BY_ACCOUNT_ALLOWANCE_HOOK;
import static com.hedera.hapi.node.base.ResponseCodeEnum.SUCCESS;
import static com.hedera.node.app.spi.workflows.DispatchOptions.hookDispatch;
import static com.hedera.node.app.spi.workflows.DispatchOptions.hookDispatchForExecution;
import static com.hedera.node.app.spi.workflows.HandleContext.DispatchMetadata.EMPTY_METADATA;
import static com.hedera.node.app.spi.workflows.HandleContext.DispatchMetadata.Type.EXPLICIT_WRITE_TRACING;
import static com.hedera.node.app.spi.workflows.HandleException.validateTrue;
import static com.hedera.node.app.spi.workflows.PreCheckException.validateTruePreCheck;
import static com.hedera.node.app.spi.workflows.record.StreamBuilder.signedTxWith;
import static java.util.Objects.requireNonNull;
import com.esaulpaugh.headlong.abi.Function;
import com.hedera.hapi.node.base.HookEntityId;
import com.hedera.hapi.node.base.HookId;
import com.hedera.hapi.node.contract.ContractCallTransactionBody;
import com.hedera.hapi.node.hooks.HookCreation;
import com.hedera.hapi.node.hooks.HookCreationDetails;
import com.hedera.hapi.node.hooks.HookDispatchTransactionBody;
import com.hedera.hapi.node.hooks.HookExecution;
import com.hedera.hapi.node.transaction.TransactionBody;
import com.hedera.node.app.service.entityid.EntityIdFactory;
import com.hedera.node.app.service.token.records.HookDispatchStreamBuilder;
import com.hedera.node.app.spi.workflows.HandleContext;
import com.hedera.node.app.spi.workflows.HandleContext.DispatchMetadata;
import com.hedera.node.app.spi.workflows.HandleException;
import com.hedera.node.app.spi.workflows.PreCheckException;
import com.hedera.node.app.spi.workflows.record.StreamBuilder;
import com.hedera.pbj.runtime.ParseException;
import com.hedera.pbj.runtime.UncheckedParseException;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

public class HookDispatchUtils {

    private static final DispatchMetadata GROUP_METADATA = new DispatchMetadata(Map.of(EXPLICIT_WRITE_TRACING, true));

    public static final long HTS_HOOKS_CONTRACT_NUM = 365L;

    public static final String HTS_HOOKS_EVM_ADDRESS = "0x" + Long.toHexString(HTS_HOOKS_CONTRACT_NUM);

    @Nullable
    public static Long dispatchHookDeletions(@NonNull final HandleContext context, @NonNull final List<Long> hooksToDelete, @Nullable final Long headBefore, @NonNull final HookEntityId hookEntityId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int dispatchHookCreations(@NonNull final HandleContext context, @NonNull final List<HookCreationDetails> creations, @Nullable final Long currentHead, @NonNull final HookEntityId hookEntityId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static int dispatchCreation(@NonNull final HandleContext context, @NonNull final HookCreation creation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void validateHookDuplicates(@NonNull final List<HookCreationDetails> details) throws PreCheckException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void validateHookDuplicates(@NonNull final List<HookCreationDetails> details, @NonNull final List<Long> hookIdsToDelete) throws PreCheckException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void dispatchExecution(@NonNull final HandleContext context, @NonNull final HookExecution execution, @NonNull final Function function, @NonNull final EntityIdFactory entityIdFactory, final boolean isolated) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
