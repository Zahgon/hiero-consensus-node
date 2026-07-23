// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.fees.pricing;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.hederahashgraph.api.proto.java.HederaFunctionality;
import com.hederahashgraph.api.proto.java.SubType;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.EnumMap;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * Loads assets used to generate a fee schedule from JSON resources on the classpath.
 *
 * <p>Please see the individual methods for details.
 */
@Singleton
public class AssetsLoader {

    private static final String CAPACITIES_RESOURCE = "capacities.json";

    private static final String CONSTANT_WEIGHTS_RESOURCE = "constant-weights.json";

    private static final String CANONICAL_PRICES_RESOURCE = "canonical-prices.json";

    private Map<UsableResource, BigDecimal> cachedCapacities = null;

    private Map<HederaFunctionality, BigDecimal> cachedConstWeights = null;

    private Map<HederaFunctionality, Map<SubType, BigDecimal>> cachedCanonicalPrices = null;

    @Inject
    public AssetsLoader() {
        // empty constructor for @Inject annotation.
    }

    Map<HederaFunctionality, BigDecimal> loadConstWeights() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Map<UsableResource, BigDecimal> loadCapacities() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<HederaFunctionality, Map<SubType, BigDecimal>> loadCanonicalPrices() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
