// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.state;

import static com.hedera.hapi.node.base.HederaFunctionality.CRYPTO_CREATE;
import static com.hedera.hapi.node.base.ResponseCodeEnum.CONSENSUS_GAS_EXHAUSTED;
import static com.hedera.node.app.service.token.HookDispatchUtils.HTS_HOOKS_CONTRACT_NUM;
import static com.hedera.node.app.spi.workflows.HandleContext.DispatchMetadata.Type.EXPLICIT_WRITE_TRACING;
import static com.hedera.node.app.spi.workflows.ResourceExhaustedException.validateResource;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.ContractID;
import com.hedera.hapi.node.contract.ContractNonceInfo;
import com.hedera.node.app.service.contract.impl.annotations.TransactionScope;
import com.hedera.node.app.service.contract.impl.exec.scope.HandleHederaOperations;
import com.hedera.node.app.service.contract.impl.infra.IterableStorageManager;
import com.hedera.node.app.service.contract.impl.infra.RentCalculator;
import com.hedera.node.app.service.contract.impl.infra.StorageSizeValidator;
import com.hedera.node.app.spi.workflows.HandleContext;
import com.hedera.node.app.spi.workflows.ResourceExhaustedException;
import com.hedera.node.config.data.ContractsConfig;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.inject.Inject;

/**
 * A {@link ProxyWorldUpdater} that enforces several Hedera-specific checks and actions before
 * making the final commit in the "base" {@link HandleHederaOperations}. These include validating storage size
 * limits, calculating and charging rent, and preserving per-contract linked lists. See the
 * {@link #commit()} implementation for more details.
 */
@TransactionScope
public class RootProxyWorldUpdater extends ProxyWorldUpdater {

    private final RentCalculator rentCalculator;

    private final ContractsConfig contractsConfig;

    private final IterableStorageManager storageManager;

    private final StorageSizeValidator storageSizeValidator;

    private final HandleContext context;

    private boolean committed = false;

    @Nullable
    private TxStorageUsage txStorageUsage;

    private List<ContractID> createdContractIds;

    private List<ContractNonceInfo> updatedContractNonces = Collections.emptyList();

    @Inject
    public RootProxyWorldUpdater(@NonNull final Enhancement enhancement, @NonNull final ContractsConfig contractsConfig, @NonNull final EvmFrameStateFactory evmFrameStateFactory, @NonNull final RentCalculator rentCalculator, @NonNull final IterableStorageManager storageManager, @NonNull final StorageSizeValidator storageSizeValidator, @NonNull final HandleContext context) {
        super(enhancement, evmFrameStateFactory, null);
        this.contractsConfig = requireNonNull(contractsConfig);
        this.storageManager = requireNonNull(storageManager);
        this.rentCalculator = requireNonNull(rentCalculator);
        this.storageSizeValidator = requireNonNull(storageSizeValidator);
        this.context = context;
    }

    @Override
    public void commit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public TxStorageUsage getTxStorageUsage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public EvmFrameState getEvmFrameState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public List<ContractID> getCreatedContractIds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ContractNonceInfo> getUpdatedContractNonces() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private record SizeEffects(long finalSlotsUsed, List<StorageSizeChange> sizeChanges) {
    }

    private SizeEffects summarizeSizeEffects(@NonNull final List<StorageAccesses> allChanges) {
        // The initial K/V state will still include the slots being "zeroed out"; i.e., removed
        var finalSlotsUsed = evmFrameState.getKvStateSize();
        final List<StorageSizeChange> sizeChanges = new ArrayList<>();
        for (final var changes : allChanges) {
            final var sizeChange = changes.summarizeSizeEffects();
            sizeChanges.add(sizeChange);
            finalSlotsUsed -= sizeChange.numRemovals();
        }
        return new SizeEffects(finalSlotsUsed, sizeChanges);
    }

    private void chargeRentFor(@NonNull final SizeEffects sizeEffects) {
        for (final var sizeChange : sizeEffects.sizeChanges()) {
            if (sizeChange.numAdded() > 0) {
                final var contractId = sizeChange.contractID();
                final var rentFactors = contractId.contractNumOrThrow() == HTS_HOOKS_CONTRACT_NUM ? evmFrameState.getRentFactorsFor(evmFrameStateFactory.hookRentPayerId()) : evmFrameState.getRentFactorsFor(sizeChange.contractID());
                // Calculate rent and try to charge the allocating contract
                final var rentInTinycents = rentCalculator.computeFor(sizeEffects.finalSlotsUsed(), sizeChange.numAdded(), rentFactors.numSlotsUsed(), rentFactors.expiry());
                final var rentInTinybars = enhancement.operations().valueInTinybars(rentInTinycents);
                enhancement.operations().chargeStorageRent(sizeChange.contractID(), rentInTinybars, true);
            }
        }
    }
}
