// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.gossip.impl.network;

import static com.swirlds.logging.legacy.LogMarker.EXCEPTION;
import static com.swirlds.logging.legacy.LogMarker.SOCKET_EXCEPTIONS;
import com.swirlds.config.api.Configuration;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.Closeable;
import java.io.IOException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableKeyException;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.Marker;
import org.hiero.consensus.concurrent.throttle.RateLimiter;
import org.hiero.consensus.exceptions.PlatformConstructionException;
import org.hiero.consensus.exceptions.ThrowableUtilities;
import org.hiero.consensus.gossip.impl.gossip.shadowgraph.SyncTimeoutException;
import org.hiero.consensus.gossip.impl.network.connectivity.SocketFactory;
import org.hiero.consensus.gossip.impl.network.connectivity.TlsFactory;
import org.hiero.consensus.model.node.KeysAndCerts;
import org.hiero.consensus.model.node.NodeId;

public final class NetworkUtils {

    private static final Logger logger = LogManager.getLogger(NetworkUtils.class);

    private NetworkUtils() {
    }

    public static void close(final Closeable... closeables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void handleNetworkException(final Exception e, final Connection connection, final RateLimiter socketExceptionRateLimiter) throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Marker determineExceptionMarker(final Exception e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String formatException(final Throwable e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static SocketFactory createSocketFactory(@NonNull final NodeId selfId, @NonNull final List<PeerInfo> peers, @NonNull final KeysAndCerts ownKeysAndCerts, @NonNull final Configuration configuration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
