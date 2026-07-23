// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.gossip.impl.network;

import java.util.Objects;

/**
 * External Ip Address found by {@link Network#getExternalIpAddress()}
 */
public class ExternalIpAddress {

    public static final ExternalIpAddress NO_IP = new ExternalIpAddress(IpAddressStatus.NO_IP_FOUND, "");

    public static final ExternalIpAddress UPNP_DISABLED = new ExternalIpAddress(IpAddressStatus.ROUTER_UPNP_DISABLED, "");

    private final IpAddressStatus status;

    private final String ipAddress;

    ExternalIpAddress(final IpAddressStatus status, final String ipAddress) {
        this.status = status;
        this.ipAddress = ipAddress;
    }

    ExternalIpAddress(final String ipAddress) {
        this(IpAddressStatus.IP_FOUND, ipAddress);
    }

    public IpAddressStatus getStatus() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getIpAddress() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(final Object other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
