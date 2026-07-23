// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.nativelibverification;

import com.hedera.node.config.data.ContractsConfig;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import javax.inject.Singleton;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hyperledger.besu.crypto.Blake2bfMessageDigest;
import org.hyperledger.besu.crypto.SECP256K1;
import org.hyperledger.besu.crypto.SECP256R1;
import org.hyperledger.besu.evm.precompile.AbstractAltBnPrecompiledContract;
import org.hyperledger.besu.evm.precompile.AbstractBLS12PrecompiledContract;
import org.hyperledger.besu.evm.precompile.BigIntegerModularExponentiationPrecompiledContract;

/**
 * This class defines the native libraries and provides a method to verify their presence.
 */
@Singleton
public final class NativeLibVerifier {

    private static final Logger LOGGER = LogManager.getLogger(NativeLibVerifier.class);

    /**
     * Record to hold the name and the native verification method of a library.
     */
    public record Library(String name, Supplier<Boolean> isNative) {
    }

    private final Supplier<ContractsConfig> contractsConfigSupplier;

    public NativeLibVerifier(final Supplier<ContractsConfig> contractsConfigSupplier) {
        this.contractsConfigSupplier = contractsConfigSupplier;
    }

    public static List<Library> getDefaultNativeLibs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void verifyNativeLibs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
