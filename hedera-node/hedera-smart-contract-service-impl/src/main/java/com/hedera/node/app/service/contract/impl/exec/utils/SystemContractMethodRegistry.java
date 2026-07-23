// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.utils;

import static java.util.Comparator.comparing;
import static java.util.Objects.requireNonNull;
import com.google.common.annotations.VisibleForTesting;
import com.hedera.node.app.service.contract.impl.exec.utils.SystemContractMethod.CallVia;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Collection;
import java.util.SequencedCollection;
import java.util.concurrent.ConcurrentHashMap;
import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * A registry for all the system contract methods - their names, selectors, and signatures.
 * <p>
 * Methods are added to this registry when they're defined in the various `FooTranslator` classes,
 * which, since they're all (or should be) Dagger singletons, is done as the smart contract service
 * is coming up.  Thus, the completed registry is available once processing starts, and so is ready
 * for use to enumerate all system contract methods.
 * <p>
 * The principal use case for this registry is to be able to generate various per-system-contract-method
 * metrics.
 */
@Singleton
public class SystemContractMethodRegistry {

    private static final int EXPECTED_SYSTEM_CONTRACT_METHODS_UPPER_BOUND = 250;

    private final ConcurrentHashMap<String, SystemContractMethod> byName = new ConcurrentHashMap<>(EXPECTED_SYSTEM_CONTRACT_METHODS_UPPER_BOUND);

    // The static constant `SystemContractMethod`s in each of the translator classes do _not_ have
    // the `SystemContract` field set.  That's set later after all the static fields are created.
    // So there needs to be a way to get from the version _without_ the system contract to the version
    // _with_ the system contract.  That's this map.
    //
    // Thus, in the running system there are two instances of `SystemContractMethod` for each system
    // contract method:  One without the `SystemContract`, one with.  This is an acceptable fixed
    // overhead.  Alternative would have been to bite the bullet and explicitly set the system contract
    // field in the constructor of each of the static constants in each of the translator classes.
    // Perhaps that's a refactor that would be worth it sometime.
    private final ConcurrentHashMap<SystemContractMethod, SystemContractMethod> withoutToWithSystemContract = new ConcurrentHashMap<>(EXPECTED_SYSTEM_CONTRACT_METHODS_UPPER_BOUND);

    @Inject
    public SystemContractMethodRegistry() {
        // DEBUGGING
        requireNonNull(SystemContractMethod.SystemContract.HTS);
    }

    public void register(@NonNull final SystemContractMethod systemContractMethodWithoutContract, @NonNull final SystemContractMethod systemContractMethodWithContract) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Queries:
    public long size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public SystemContractMethod fromMissingContractGetWithContract(@NonNull final SystemContractMethod systemContractMethodWithoutContract) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public SequencedCollection<String> allQualifiedMethods() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public SequencedCollection<String> allSignatures() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public SequencedCollection<String> allSignaturesWithReturns() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public SequencedCollection<String> allMethodsGivenMapper(@NonNull final java.util.function.Function<SystemContractMethod, String> methodMapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Collection<SystemContractMethod> allMethods() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    @NonNull
    public String allMethodsAsTable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
