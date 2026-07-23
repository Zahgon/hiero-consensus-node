// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl;

import static java.util.Objects.requireNonNull;
import com.hedera.node.app.service.contract.ContractService;
import com.hedera.node.app.service.contract.impl.calculator.ContractCallFeeCalculator;
import com.hedera.node.app.service.contract.impl.calculator.ContractCallLocalFeeCalculator;
import com.hedera.node.app.service.contract.impl.calculator.ContractCreateFeeCalculator;
import com.hedera.node.app.service.contract.impl.calculator.ContractDeleteFeeCalculator;
import com.hedera.node.app.service.contract.impl.calculator.ContractGetByteCodeFeeCalculator;
import com.hedera.node.app.service.contract.impl.calculator.ContractGetInfoFeeCalculator;
import com.hedera.node.app.service.contract.impl.calculator.ContractUpdateFeeCalculator;
import com.hedera.node.app.service.contract.impl.calculator.EthereumFeeCalculator;
import com.hedera.node.app.service.contract.impl.exec.ActionSidecarContentTracer;
import com.hedera.node.app.service.contract.impl.exec.metrics.ContractMetrics;
import com.hedera.node.app.service.contract.impl.exec.scope.DefaultVerificationStrategies;
import com.hedera.node.app.service.contract.impl.exec.scope.VerificationStrategies;
import com.hedera.node.app.service.contract.impl.exec.systemcontracts.common.AbstractCallAttempt;
import com.hedera.node.app.service.contract.impl.exec.systemcontracts.common.CallTranslator;
import com.hedera.node.app.service.contract.impl.exec.utils.SystemContractMethodRegistry;
import com.hedera.node.app.service.contract.impl.handlers.ContractHandlers;
import com.hedera.node.app.service.contract.impl.handlers.HookDispatchHandler;
import com.hedera.node.app.service.contract.impl.handlers.HookStoreHandler;
import com.hedera.node.app.service.contract.impl.nativelibverification.NativeLibVerifier;
import com.hedera.node.app.service.contract.impl.schemas.V0490ContractSchema;
import com.hedera.node.app.service.contract.impl.schemas.V065ContractSchema;
import com.hedera.node.app.spi.AppContext;
import com.hedera.node.app.spi.fees.QueryFeeCalculator;
import com.hedera.node.app.spi.fees.ServiceFeeCalculator;
import com.hedera.node.config.data.ContractsConfig;
import com.swirlds.metrics.api.Metrics;
import com.swirlds.state.lifecycle.SchemaRegistry;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Supplier;
import org.hyperledger.besu.evm.operation.Operation;

/**
 * Implementation of the {@link ContractService}.
 */
public class ContractServiceImpl implements ContractService {

    /**
     * Minimum gas required for contract operations.
     */
    public static final long INTRINSIC_GAS_LOWER_BOUND = 21_000L;

    private final ContractServiceComponent component;

    /**
     * @param appContext the current application context
     */
    public ContractServiceImpl(@NonNull final AppContext appContext, @NonNull final Metrics metrics) {
        this(appContext, metrics, null, null, Set.of());
    }

    /**
     * @param appContext the current application context
     * @param verificationStrategies the current verification strategy used
     * @param addOnTracers all action sidecar content tracer callbacks
     * @param customOps any additional custom operations to use when constructing the EVM
     */
    public ContractServiceImpl(@NonNull final AppContext appContext, @NonNull final Metrics metrics, @Nullable final VerificationStrategies verificationStrategies, @Nullable final Supplier<List<ActionSidecarContentTracer>> addOnTracers, @NonNull final Set<Operation> customOps) {
        requireNonNull(appContext);
        requireNonNull(customOps);
        requireNonNull(metrics);
        final Supplier<ContractsConfig> contractsConfigSupplier = () -> appContext.configSupplier().get().getConfigData(ContractsConfig.class);
        final var systemContractMethodRegistry = new SystemContractMethodRegistry();
        final var contractMetrics = new ContractMetrics(metrics, contractsConfigSupplier, systemContractMethodRegistry);
        final var nativeLibVerifier = new NativeLibVerifier(contractsConfigSupplier);
        this.component = DaggerContractServiceComponent.factory().create(appContext.instantSource(), // (FUTURE) Inject the signature verifier instance into the IsAuthorizedSystemContract
        // C.f. https://github.com/hashgraph/hedera-services/issues/14248
        appContext.signatureVerifier(), Optional.ofNullable(verificationStrategies).orElseGet(DefaultVerificationStrategies::new), addOnTracers, contractMetrics, systemContractMethodRegistry, customOps, contractsConfigSupplier, appContext.idFactory(), nativeLibVerifier);
    }

    @Override
    public void registerSchemas(@NonNull final SchemaRegistry registry) {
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

    public void createMetrics() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ContractHandlers handlers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NativeLibVerifier nativeLibVerifier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    private List<CallTranslator<? extends AbstractCallAttempt<?>>> allCallTranslators() {
        final var allCallTranslators = new ArrayList<CallTranslator<? extends AbstractCallAttempt<?>>>();
        allCallTranslators.addAll(component.hasCallTranslators().get());
        allCallTranslators.addAll(component.hssCallTranslators().get());
        allCallTranslators.addAll(component.htsCallTranslators().get());
        return allCallTranslators;
    }
}
