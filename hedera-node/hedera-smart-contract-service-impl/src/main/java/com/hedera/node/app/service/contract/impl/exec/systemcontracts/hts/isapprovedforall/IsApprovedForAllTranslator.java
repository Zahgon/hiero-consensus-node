// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.systemcontracts.hts.isapprovedforall;

import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.fromHeadlongAddress;
import static java.util.Objects.requireNonNull;
import com.hedera.node.app.service.contract.impl.exec.metrics.ContractMetrics;
import com.hedera.node.app.service.contract.impl.exec.systemcontracts.common.AbstractCallTranslator;
import com.hedera.node.app.service.contract.impl.exec.systemcontracts.hts.HtsCallAttempt;
import com.hedera.node.app.service.contract.impl.exec.utils.SystemContractMethod;
import com.hedera.node.app.service.contract.impl.exec.utils.SystemContractMethod.CallVia;
import com.hedera.node.app.service.contract.impl.exec.utils.SystemContractMethod.Category;
import com.hedera.node.app.service.contract.impl.exec.utils.SystemContractMethodRegistry;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Optional;
import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * Translates {@code isApprovedForAll} calls to the HTS system contract.
 */
@Singleton
public class IsApprovedForAllTranslator extends AbstractCallTranslator<HtsCallAttempt> {

    /**
     * Selector for isApprovedForAll(address,address,address) method.
     */
    public static final SystemContractMethod CLASSIC_IS_APPROVED_FOR_ALL = SystemContractMethod.declare("isApprovedForAll(address,address,address)", "(int64,bool)").withCategories(Category.TOKEN_QUERY, Category.APPROVAL);

    /**
     * Selector for isApprovedForAll(address,address) method.
     */
    public static final SystemContractMethod ERC_IS_APPROVED_FOR_ALL = SystemContractMethod.declare("isApprovedForAll(address,address)", "(bool)").withVia(CallVia.PROXY).withCategories(Category.TOKEN_QUERY, Category.APPROVAL);

    /**
     * Default constructor for injection.
     */
    @Inject
    public IsApprovedForAllTranslator(@NonNull final SystemContractMethodRegistry systemContractMethodRegistry, @NonNull final ContractMetrics contractMetrics) {
        // Dagger2
        super(SystemContractMethod.SystemContract.HTS, systemContractMethodRegistry, contractMetrics);
        registerMethods(CLASSIC_IS_APPROVED_FOR_ALL, ERC_IS_APPROVED_FOR_ALL);
    }

    @Override
    @NonNull
    public Optional<SystemContractMethod> identifyMethod(@NonNull final HtsCallAttempt attempt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IsApprovedForAllCall callFrom(@NonNull final HtsCallAttempt attempt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
