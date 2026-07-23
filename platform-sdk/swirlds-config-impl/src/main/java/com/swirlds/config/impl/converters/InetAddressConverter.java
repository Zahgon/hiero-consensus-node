// SPDX-License-Identifier: Apache-2.0
package com.swirlds.config.impl.converters;

import com.swirlds.config.api.converter.ConfigConverter;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Objects;

/**
 * A {@link ConfigConverter} that converts a string to an {@link InetAddress}.
 */
public class InetAddressConverter implements ConfigConverter<InetAddress> {

    @Nullable
    @Override
    public InetAddress convert(@NonNull final String value) throws IllegalArgumentException, NullPointerException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
