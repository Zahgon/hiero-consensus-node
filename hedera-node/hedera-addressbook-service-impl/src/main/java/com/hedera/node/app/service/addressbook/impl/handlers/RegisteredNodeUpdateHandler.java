// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.addressbook.impl.handlers;

import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_ADMIN_KEY;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_REGISTERED_NODE_ID;
import static com.hedera.node.app.service.addressbook.AddressBookHelper.checkRegisteredNodesEnabled;
import static com.hedera.node.app.spi.workflows.HandleException.validateFalse;
import static com.hedera.node.app.spi.workflows.PreCheckException.validateFalsePreCheck;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.addressbook.RegisteredNodeUpdateTransactionBody;
import com.hedera.hapi.node.base.HederaFunctionality;
import com.hedera.hapi.node.base.SubType;
import com.hedera.hapi.node.state.addressbook.RegisteredNode;
import com.hedera.node.app.service.addressbook.ReadableRegisteredNodeStore;
import com.hedera.node.app.service.addressbook.impl.WritableRegisteredNodeStore;
import com.hedera.node.app.service.addressbook.impl.validators.AddressBookValidator;
import com.hedera.node.app.spi.fees.FeeContext;
import com.hedera.node.app.spi.fees.Fees;
import com.hedera.node.app.spi.workflows.HandleContext;
import com.hedera.node.app.spi.workflows.PreCheckException;
import com.hedera.node.app.spi.workflows.PreHandleContext;
import com.hedera.node.app.spi.workflows.PureChecksContext;
import com.hedera.node.app.spi.workflows.TransactionHandler;
import com.hedera.node.config.data.NodesConfig;
import edu.umd.cs.findbugs.annotations.NonNull;
import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * Workflow-related functionality regarding {@link HederaFunctionality#REGISTERED_NODE_UPDATE}.
 */
@Singleton
public class RegisteredNodeUpdateHandler implements TransactionHandler {

    private final AddressBookValidator addressBookValidator;

    @Inject
    public RegisteredNodeUpdateHandler(@NonNull final AddressBookValidator addressBookValidator) {
        this.addressBookValidator = requireNonNull(addressBookValidator, "addressBookValidator must not be null");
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
    public void handle(@NonNull final HandleContext handleContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private RegisteredNode.Builder updateRegisteredNode(@NonNull final RegisteredNodeUpdateTransactionBody op, @NonNull final RegisteredNode existing) {
        requireNonNull(op);
        requireNonNull(existing);
        final var builder = existing.copyBuilder();
        if (op.hasAdminKey()) {
            builder.adminKey(op.adminKey());
        }
        if (op.hasDescription()) {
            builder.description(op.description());
        }
        if (!op.serviceEndpoint().isEmpty()) {
            builder.serviceEndpoint(op.serviceEndpoint());
        }
        return builder;
    }

    @NonNull
    @Override
    public Fees calculateFees(@NonNull final FeeContext feeContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
