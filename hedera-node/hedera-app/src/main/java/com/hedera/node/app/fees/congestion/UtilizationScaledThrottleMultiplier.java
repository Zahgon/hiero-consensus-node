// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.fees.congestion;

import static com.hedera.node.app.hapi.utils.EntityType.ACCOUNT;
import static com.hedera.node.app.hapi.utils.EntityType.AIRDROP;
import static com.hedera.node.app.hapi.utils.EntityType.CONTRACT_BYTECODE;
import static com.hedera.node.app.hapi.utils.EntityType.FILE;
import static com.hedera.node.app.hapi.utils.EntityType.NFT;
import static com.hedera.node.app.hapi.utils.EntityType.TOKEN;
import static com.hedera.node.app.hapi.utils.EntityType.TOKEN_ASSOCIATION;
import static com.hedera.node.app.hapi.utils.EntityType.TOPIC;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.HederaFunctionality;
import com.hedera.hapi.node.transaction.TransactionBody;
import com.hedera.node.app.service.consensus.ReadableTopicStore;
import com.hedera.node.app.service.contract.impl.state.ContractStateStore;
import com.hedera.node.app.service.file.ReadableFileStore;
import com.hedera.node.app.service.token.*;
import com.hedera.node.app.spi.store.ReadableStoreFactory;
import com.hedera.node.app.throttle.annotations.CryptoTransferThrottleMultiplier;
import com.hedera.node.app.workflows.TransactionInfo;
import com.hedera.node.config.ConfigProvider;
import com.hedera.node.config.data.AccountsConfig;
import com.hedera.node.config.data.ContractsConfig;
import com.hedera.node.config.data.FeesConfig;
import com.hedera.node.config.data.FilesConfig;
import com.hedera.node.config.data.TokensConfig;
import com.hedera.node.config.data.TopicsConfig;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.time.Instant;
import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * A modification of a {@link ThrottleMultiplier} that applies an additional
 * scaling factor to entity creations based on the current percent utilization
 * in state.
 */
@Singleton
public class UtilizationScaledThrottleMultiplier {

    private final ThrottleMultiplier delegate;

    private final ConfigProvider configProvider;

    @Inject
    public UtilizationScaledThrottleMultiplier(@NonNull @CryptoTransferThrottleMultiplier final ThrottleMultiplier delegate, @NonNull final ConfigProvider configProvider) {
        this.delegate = requireNonNull(delegate, "delegate must not be null");
        this.configProvider = requireNonNull(configProvider, "configProvider must not be null");
    }

    public long currentMultiplier(@NonNull final TransactionInfo txnInfo, @NonNull final ReadableStoreFactory storeFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long currentMultiplier(@NonNull final TransactionBody body, @NonNull final HederaFunctionality functionality, @NonNull final ReadableStoreFactory storeFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private int roundedAccountPercentUtil(@NonNull final ReadableStoreFactory storeFactory) {
        final var configuration = configProvider.getConfiguration();
        final var maxNumOfAccounts = configuration.getConfigData(AccountsConfig.class).maxNumber();
        final var accountsStore = storeFactory.readableStore(ReadableAccountStore.class);
        final var numAccountsAndContracts = accountsStore.sizeOfAccountState();
        final var contractsStore = storeFactory.readableStore(ContractStateStore.class);
        final var numContracts = contractsStore.getNumBytecodes();
        final var numAccounts = numAccountsAndContracts - numContracts;
        return maxNumOfAccounts == 0 ? 100 : (int) ((100 * numAccounts) / maxNumOfAccounts);
    }

    private int roundedContractPercentUtil(@NonNull final ReadableStoreFactory storeFactory) {
        final var configuration = configProvider.getConfiguration();
        final var maxNumOfContracts = configuration.getConfigData(ContractsConfig.class).maxNumber();
        final var contractsStore = storeFactory.readableStore(ContractStateStore.class);
        final var numContracts = contractsStore.getNumBytecodes();
        return maxNumOfContracts == 0 ? 100 : (int) ((100 * numContracts) / maxNumOfContracts);
    }

    private int roundedFilePercentUtil(@NonNull final ReadableStoreFactory storeFactory) {
        final var configuration = configProvider.getConfiguration();
        final var maxNumOfFiles = configuration.getConfigData(FilesConfig.class).maxNumber();
        final var fileStore = storeFactory.readableStore(ReadableFileStore.class);
        final var numOfFiles = fileStore.sizeOfState();
        return maxNumOfFiles == 0 ? 100 : (int) ((100 * numOfFiles) / maxNumOfFiles);
    }

    private int roundedNftPercentUtil(@NonNull final ReadableStoreFactory storeFactory) {
        final var configuration = configProvider.getConfiguration();
        final var maxNumOfNfts = configuration.getConfigData(TokensConfig.class).nftsMaxAllowedMints();
        final var nftStore = storeFactory.readableStore(ReadableNftStore.class);
        final var numOfNfts = nftStore.sizeOfState();
        return maxNumOfNfts == 0 ? 100 : (int) ((100 * numOfNfts) / maxNumOfNfts);
    }

    private int roundedTokenPercentUtil(@NonNull final ReadableStoreFactory storeFactory) {
        final var configuration = configProvider.getConfiguration();
        final var maxNumOfTokens = configuration.getConfigData(TokensConfig.class).maxNumber();
        final var tokenStore = storeFactory.readableStore(ReadableTokenStore.class);
        final var numOfTokens = tokenStore.sizeOfState();
        return maxNumOfTokens == 0 ? 100 : (int) ((100 * numOfTokens) / maxNumOfTokens);
    }

    private int roundedTokenRelPercentUtil(@NonNull final ReadableStoreFactory storeFactory) {
        final var configuration = configProvider.getConfiguration();
        final var maxNumOfTokenRels = configuration.getConfigData(TokensConfig.class).maxAggregateRels();
        final var tokenRelStore = storeFactory.readableStore(ReadableTokenRelationStore.class);
        final var numOfTokensRels = tokenRelStore.sizeOfState();
        return maxNumOfTokenRels == 0 ? 100 : (int) ((100 * numOfTokensRels) / maxNumOfTokenRels);
    }

    private int roundedTopicPercentUtil(@NonNull final ReadableStoreFactory storeFactory) {
        final var configuration = configProvider.getConfiguration();
        final var maxNumberOfTopics = configuration.getConfigData(TopicsConfig.class).maxNumber();
        final var topicStore = storeFactory.readableStore(ReadableTopicStore.class);
        final var numOfTopics = topicStore.sizeOfState();
        return maxNumberOfTopics == 0 ? 100 : (int) ((100 * numOfTopics) / maxNumberOfTopics);
    }

    private int roundedAirdropPercentUtil(@NonNull final ReadableStoreFactory storeFactory) {
        final var configuration = configProvider.getConfiguration();
        final var maxNumAirdrops = configuration.getConfigData(TokensConfig.class).maxAllowedPendingAirdrops();
        final var airdropStore = storeFactory.readableStore(ReadableAirdropStore.class);
        final var numPendingAirdrops = airdropStore.sizeOfState();
        return maxNumAirdrops == 0 ? 100 : (int) ((100 * numPendingAirdrops) / maxNumAirdrops);
    }

    public void updateMultiplier(@NonNull final Instant consensusTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void resetExpectations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void resetCongestionLevelStarts(@NonNull final Instant[] startTimes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Instant[] congestionLevelStarts() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
