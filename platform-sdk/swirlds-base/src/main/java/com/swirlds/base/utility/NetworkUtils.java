// SPDX-License-Identifier: Apache-2.0
package com.swirlds.base.utility;

import static com.swirlds.base.utility.Retry.DEFAULT_RETRY_DELAY;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.time.Duration;
import java.util.Objects;
import java.util.concurrent.ExecutionException;

/**
 * Provides network-related utility methods.
 */
public final class NetworkUtils {

    /**
     * The maximum amount of time to wait for the DNS hostname to become resolvable.
     */
    public static final Duration DNS_RESOLUTION_WAIT_TIME = Duration.ofSeconds(60);

    /**
     * Private constructor to prevent utility class instantiation.
     */
    private NetworkUtils() {
    }

    public static boolean isNameResolvable(@NonNull final String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isNameResolvable(@NonNull final String name, @NonNull final Duration waitTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isNameResolvable(@NonNull final String name, @NonNull final Duration waitTime, @NonNull final Duration retryDelay) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static InetAddress resolveName(@NonNull final String name) throws UnknownHostException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static InetAddress resolveName(@NonNull final String name, @NonNull final Duration waitTime) throws UnknownHostException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static InetAddress resolveName(@NonNull final String name, @NonNull final Duration waitTime, @NonNull final Duration retryDelay) throws UnknownHostException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Internal implementation used by the {@link #isNameResolvable(String, Duration, Duration)} method.
     *
     * @param name the domain name fragment, fully qualified domain name (FQDN), or IP address to be resolved.
     * @return true if the name resolves to one or more valid IP addresses; otherwise false.
     */
    private static boolean isNameResolvableInternal(@NonNull final String name) {
        Objects.requireNonNull(name, "name must not be null");
        try {
            final InetAddress[] addresses = InetAddress.getAllByName(name);
            // If addresses is not null and has a length greater than zero (0), then we should consider this
            // address resolvable.
            if (addresses != null && addresses.length > 0) {
                return true;
            }
        } catch (final UnknownHostException ignored) {
            // Intentionally suppressed
        }
        return false;
    }
}
