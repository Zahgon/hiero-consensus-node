// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.crypto;

import static com.swirlds.logging.legacy.LogMarker.CERTIFICATES;
import static com.swirlds.logging.legacy.LogMarker.EXCEPTION;
import static com.swirlds.logging.legacy.LogMarker.STARTUP;
import com.hedera.hapi.node.state.roster.RosterEntry;
import com.swirlds.config.api.Configuration;
import com.swirlds.platform.system.SystemExitCode;
import com.swirlds.platform.system.SystemExitUtils;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Security;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Stream;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.hiero.base.crypto.CryptoUtils;
import org.hiero.base.crypto.CryptographyException;
import org.hiero.base.crypto.KeyGeneratingException;
import org.hiero.base.utility.CommonUtils;
import org.hiero.consensus.config.PathsConfig;
import org.hiero.consensus.exceptions.ThrowableUtilities;
import org.hiero.consensus.model.node.KeysAndCerts;
import org.hiero.consensus.model.node.NodeId;

/**
 * A collection of various static crypto methods
 */
public final class CryptoStatic {

    private static final Logger logger = LogManager.getLogger(CryptoStatic.class);

    private static final String LOCAL_NODES_MUST_NOT_BE_NULL = "the local nodes must not be null";

    static {
        // used to generate certificates
        Security.addProvider(new BouncyCastleProvider());
    }

    private CryptoStatic() {
    }

    @NonNull
    public static KeyStore loadKeys(@NonNull final Path file, @NonNull final char[] password) throws KeyStoreException, KeyLoadingException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static KeysAndCerts initNodeSecurity(@NonNull final Configuration configuration, @NonNull final NodeId localNode, @NonNull final List<RosterEntry> rosterEntries) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
