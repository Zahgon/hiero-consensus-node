// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.infra;

import com.github.benmanes.caffeine.cache.Caffeine;
import com.github.benmanes.caffeine.cache.LoadingCache;
import com.hedera.node.app.hapi.utils.ethereum.EthTxData;
import com.hedera.node.app.hapi.utils.ethereum.EthTxSigs;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * A class that is used for easy access of Ethereum signatures.
 */
@Singleton
public class EthTxSigsCache {

    private static final int ETH_SIGS_CACHE_TTL_SECS = 15;

    private final LoadingCache<EthTxData, EthTxSigs> cache = Caffeine.newBuilder().expireAfterAccess(ETH_SIGS_CACHE_TTL_SECS, TimeUnit.SECONDS).softValues().build(EthTxSigs::extractSignatures);

    /**
     * Default constructor for injection
     */
    @Inject
    public EthTxSigsCache() {
        // Dagger2
    }

    public EthTxSigs computeIfAbsent(@NonNull final EthTxData data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
