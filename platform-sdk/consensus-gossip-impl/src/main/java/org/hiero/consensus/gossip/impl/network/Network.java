// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.gossip.impl.network;

import static com.swirlds.logging.legacy.LogMarker.EXCEPTION;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * A set of static utility methods for finding all the local IP addresses associated with the local machine,
 * or checking whether a particular address is one of them. If the machine is behind a NATing router, then
 * it only deals with the local private addresses, not the external public addresses.
 */
public class Network {

    /**
     * use this for all logging, as controlled by the optional data/log4j2.xml file
     */
    private static final Logger logger = LogManager.getLogger(Network.class);

    private static final String LOCALHOST = "127.0.0.1";

    private static Collection<InetAddress> ownAddresses;

    private static String ownAddress = null;

    private static ExternalIpAddress externalAddress = null;

    /**
     * All the utility methods are static, so the constructor is private, to prevent users from
     * instantiating the class.
     */
    private Network() {
    }

    public static boolean isOwn(InetAddress addr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static ExternalIpAddress getExternalIpAddress() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public static String getInternalIPAddress() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Collection<InetAddress> getOwnAddresses() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Recompute the set of IP addresses for this computer, and their string representations.
     *
     * @return the set of addresses
     */
    private static Collection<InetAddress> computeOwnAddresses() {
        final Set<InetAddress> result = new HashSet<>();
        try {
            for (final Enumeration<NetworkInterface> interfaces = NetworkInterface.getNetworkInterfaces(); interfaces.hasMoreElements(); ) {
                for (final Enumeration<InetAddress> addresses = interfaces.nextElement().getInetAddresses(); addresses.hasMoreElements(); ) {
                    InetAddress addr = addresses.nextElement();
                    result.add(addr);
                }
            }
            return result;
        } catch (SocketException e) {
            logger.error(EXCEPTION.getMarker(), "Error getting own addresses", e);
            return Collections.emptySet();
        }
    }

    public static boolean isPrivateIP(@NonNull InetAddress addr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
