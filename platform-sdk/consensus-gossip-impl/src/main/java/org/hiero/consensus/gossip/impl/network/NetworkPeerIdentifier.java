// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.gossip.impl.network;

import static com.swirlds.logging.legacy.LogMarker.SOCKET_EXCEPTIONS;
import com.swirlds.base.time.Time;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;
import javax.security.auth.x500.X500Principal;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.consensus.concurrent.throttle.RateLimitedLogger;

/**
 * Identifies a connected peer from a list of trusted peers; it is used only to handle incoming connections
 */
public class NetworkPeerIdentifier {

    private static final Logger logger = LogManager.getLogger(NetworkPeerIdentifier.class);

    /**
     * limits the frequency of error log statements
     */
    private final RateLimitedLogger noPeerFoundLogger;

    // a mapping of X500Principal and their peers
    private final Map<X500Principal, PeerInfo> x501PrincipalsAndPeers;

    /**
     * constructor
     *
     * @param time the source of time
     * @param peers list of peers
     */
    public NetworkPeerIdentifier(@NonNull final Time time, @NonNull final List<PeerInfo> peers) {
        Objects.requireNonNull(peers);
        noPeerFoundLogger = new RateLimitedLogger(logger, time, Duration.ofMinutes(5));
        this.x501PrincipalsAndPeers = peers.stream().collect(Collectors.toMap(peer -> peer.signingCertificate().getSubjectX500Principal(), Function.identity()));
    }

    @Nullable
    public PeerInfo identifyTlsPeer(@NonNull final Certificate[] certs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
