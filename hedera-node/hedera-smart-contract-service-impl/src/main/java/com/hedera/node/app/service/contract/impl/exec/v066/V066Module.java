// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.v066;

import static com.hedera.node.app.service.contract.impl.exec.processors.ProcessorModule.INITIAL_CONTRACT_NONCE;
import static com.hedera.node.app.service.contract.impl.exec.processors.ProcessorModule.REQUIRE_CODE_DEPOSIT_TO_SUCCEED;
import static org.hyperledger.besu.evm.MainnetEVMs.registerCancunOperations;
import static org.hyperledger.besu.evm.operation.SStoreOperation.FRONTIER_MINIMUM;
import com.hedera.node.app.service.contract.impl.annotations.CustomOps;
import com.hedera.node.app.service.contract.impl.annotations.ServicesV066;
import com.hedera.node.app.service.contract.impl.exec.AddressChecks;
import com.hedera.node.app.service.contract.impl.exec.FeatureFlags;
import com.hedera.node.app.service.contract.impl.exec.FrameRunner;
import com.hedera.node.app.service.contract.impl.exec.TransactionProcessor;
import com.hedera.node.app.service.contract.impl.exec.gas.CustomGasCharging;
import com.hedera.node.app.service.contract.impl.exec.metrics.ContractMetrics;
import com.hedera.node.app.service.contract.impl.exec.operations.CustomBalanceOperation;
import com.hedera.node.app.service.contract.impl.exec.operations.CustomCallCodeOperation;
import com.hedera.node.app.service.contract.impl.exec.operations.CustomCallOperation;
import com.hedera.node.app.service.contract.impl.exec.operations.CustomChainIdOperation;
import com.hedera.node.app.service.contract.impl.exec.operations.CustomCreate2Operation;
import com.hedera.node.app.service.contract.impl.exec.operations.CustomCreateOperation;
import com.hedera.node.app.service.contract.impl.exec.operations.CustomDelegateCallOperation;
import com.hedera.node.app.service.contract.impl.exec.operations.CustomExtCodeCopyOperation;
import com.hedera.node.app.service.contract.impl.exec.operations.CustomExtCodeHashOperation;
import com.hedera.node.app.service.contract.impl.exec.operations.CustomExtCodeSizeOperation;
import com.hedera.node.app.service.contract.impl.exec.operations.CustomLogOperation;
import com.hedera.node.app.service.contract.impl.exec.operations.CustomPrevRandaoOperation;
import com.hedera.node.app.service.contract.impl.exec.operations.CustomSLoadOperation;
import com.hedera.node.app.service.contract.impl.exec.operations.CustomSStoreOperation;
import com.hedera.node.app.service.contract.impl.exec.operations.CustomSelfDestructOperation;
import com.hedera.node.app.service.contract.impl.exec.operations.CustomSelfDestructOperation.UseEIP6780Semantics;
import com.hedera.node.app.service.contract.impl.exec.operations.CustomStaticCallOperation;
import com.hedera.node.app.service.contract.impl.exec.processors.CustomContractCreationProcessor;
import com.hedera.node.app.service.contract.impl.exec.processors.CustomMessageCallProcessor;
import com.hedera.node.app.service.contract.impl.exec.systemcontracts.HederaSystemContract;
import com.hedera.node.app.service.contract.impl.exec.utils.FrameBuilder;
import com.hedera.node.app.service.contract.impl.exec.v038.Version038AddressChecks;
import com.hedera.node.app.service.contract.impl.hevm.HEVM;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoSet;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.math.BigInteger;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Singleton;
import org.hyperledger.besu.datatypes.Address;
import org.hyperledger.besu.evm.EvmSpecVersion;
import org.hyperledger.besu.evm.code.CodeFactory;
import org.hyperledger.besu.evm.contractvalidation.ContractValidationRule;
import org.hyperledger.besu.evm.gascalculator.GasCalculator;
import org.hyperledger.besu.evm.internal.EvmConfiguration;
import org.hyperledger.besu.evm.operation.Operation;
import org.hyperledger.besu.evm.operation.OperationRegistry;
import org.hyperledger.besu.evm.operation.SLoadOperation;
import org.hyperledger.besu.evm.operation.SStoreOperation;
import org.hyperledger.besu.evm.precompile.KZGPointEvalPrecompiledContract;
import org.hyperledger.besu.evm.precompile.MainnetPrecompiledContracts;
import org.hyperledger.besu.evm.precompile.PrecompileContractRegistry;
import org.hyperledger.besu.evm.processor.ContractCreationProcessor;

/**
 * Provides the Services 0.66 EVM implementation, which consists of update to the 25.3 version of the Besu EVM
 * and a new native library verification strategy. It also temporarily removes the support for HederaEVM (for ops duration
 * gas tracking) - to be re-added in the following version.
 */
@Module
public interface V066Module {

    /**
     * Initialization that must be performed when module is created - typically stuff from Besu's
     * `BesuCommand.run()`
     */
    private static void oneTimeEVMModuleInitialization() {
        // KZG precompile needs to have a native library loaded, "trusted state" loaded
        KZGPointEvalPrecompiledContract.init();
    }

    @Provides
    @Singleton
    @ServicesV066
    static TransactionProcessor provideTransactionProcessor(@NonNull final FrameBuilder frameBuilder, @NonNull final FrameRunner frameRunner, @ServicesV066 @NonNull final CustomMessageCallProcessor messageCallProcessor, @ServicesV066 @NonNull final ContractCreationProcessor contractCreationProcessor, @NonNull final CustomGasCharging gasCharging, @ServicesV066 @NonNull final FeatureFlags featureFlags, @NonNull final CodeFactory codeFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @Singleton
    @ServicesV066
    static ContractCreationProcessor provideContractCreationProcessor(@ServicesV066 @NonNull final HEVM evm, @NonNull final Set<ContractValidationRule> validationRules) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @Singleton
    @ServicesV066
    static CustomMessageCallProcessor provideMessageCallProcessor(@ServicesV066 @NonNull final HEVM evm, @ServicesV066 @NonNull final FeatureFlags featureFlags, @ServicesV066 @NonNull final AddressChecks addressChecks, @ServicesV066 @NonNull final PrecompileContractRegistry registry, @NonNull final Map<Address, HederaSystemContract> systemContracts, @NonNull final ContractMetrics contractMetrics) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @Singleton
    @ServicesV066
    static HEVM provideEVM(@ServicesV066 @NonNull final Set<Operation> customOperations, @NonNull final EvmConfiguration evmConfiguration, @NonNull final GasCalculator gasCalculator, @CustomOps @NonNull final Set<Operation> customOps) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @Singleton
    @ServicesV066
    static PrecompileContractRegistry providePrecompileContractRegistry(@NonNull final GasCalculator gasCalculator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Binds
    @ServicesV066
    FeatureFlags bindFeatureFlags(Version066FeatureFlags featureFlags);

    @Binds
    @ServicesV066
    AddressChecks bindAddressChecks(Version038AddressChecks addressChecks);

    @Provides
    @IntoSet
    @ServicesV066
    static Operation provideBalanceOperation(@NonNull final GasCalculator gasCalculator, @ServicesV066 @NonNull final AddressChecks addressChecks, @ServicesV066 @NonNull final FeatureFlags featureFlags) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @IntoSet
    @ServicesV066
    static Operation provideDelegateCallOperation(@NonNull final GasCalculator gasCalculator, @ServicesV066 @NonNull final AddressChecks addressChecks, @ServicesV066 @NonNull final FeatureFlags featureFlags) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @IntoSet
    @ServicesV066
    static Operation provideCallCodeOperation(@NonNull final GasCalculator gasCalculator, @ServicesV066 @NonNull final AddressChecks addressChecks, @ServicesV066 @NonNull final FeatureFlags featureFlags) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @IntoSet
    @ServicesV066
    static Operation provideStaticCallOperation(@NonNull final GasCalculator gasCalculator, @ServicesV066 @NonNull final AddressChecks addressChecks, @ServicesV066 @NonNull final FeatureFlags featureFlags) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @IntoSet
    @ServicesV066
    static Operation provideCallOperation(@NonNull final GasCalculator gasCalculator, @ServicesV066 @NonNull final FeatureFlags featureFlags, @ServicesV066 @NonNull final AddressChecks addressChecks) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @IntoSet
    @ServicesV066
    static Operation provideChainIdOperation(@NonNull final GasCalculator gasCalculator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @IntoSet
    @ServicesV066
    static Operation provideCreateOperation(@NonNull final GasCalculator gasCalculator, @NonNull final CodeFactory codeFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @IntoSet
    @ServicesV066
    static Operation provideCreate2Operation(@NonNull final GasCalculator gasCalculator, @ServicesV066 @NonNull final FeatureFlags featureFlags, @NonNull final CodeFactory codeFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @Singleton
    @IntoSet
    @ServicesV066
    static Operation provideLog0Operation(@NonNull final GasCalculator gasCalculator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @Singleton
    @IntoSet
    @ServicesV066
    static Operation provideLog1Operation(final GasCalculator gasCalculator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @Singleton
    @IntoSet
    @ServicesV066
    static Operation provideLog2Operation(final GasCalculator gasCalculator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @Singleton
    @IntoSet
    @ServicesV066
    static Operation provideLog3Operation(final GasCalculator gasCalculator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @Singleton
    @IntoSet
    @ServicesV066
    static Operation provideLog4Operation(final GasCalculator gasCalculator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @Singleton
    @IntoSet
    @ServicesV066
    static Operation provideExtCodeHashOperation(@NonNull final GasCalculator gasCalculator, @ServicesV066 @NonNull final AddressChecks addressChecks, @ServicesV066 @NonNull final FeatureFlags featureFlags) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @Singleton
    @IntoSet
    @ServicesV066
    static Operation provideExtCodeSizeOperation(@NonNull final GasCalculator gasCalculator, @ServicesV066 @NonNull final AddressChecks addressChecks, @ServicesV066 @NonNull final FeatureFlags featureFlags) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @Singleton
    @IntoSet
    @ServicesV066
    static Operation provideExtCodeCopyOperation(@NonNull final GasCalculator gasCalculator, @ServicesV066 @NonNull final AddressChecks addressChecks, @ServicesV066 @NonNull final FeatureFlags featureFlags) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @Singleton
    @IntoSet
    @ServicesV066
    static Operation providePrevRandaoOperation(@NonNull final GasCalculator gasCalculator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @Singleton
    @IntoSet
    @ServicesV066
    static Operation provideSelfDestructOperation(@NonNull final GasCalculator gasCalculator, @ServicesV066 @NonNull final AddressChecks addressChecks) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @IntoSet
    @ServicesV066
    static Operation provideSLoadOperation(@NonNull final GasCalculator gasCalculator, @ServicesV066 @NonNull final FeatureFlags featureFlags) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @IntoSet
    @ServicesV066
    static Operation provideSStoreOperation(@NonNull final GasCalculator gasCalculator, @ServicesV066 @NonNull final FeatureFlags featureFlags) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
