// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.gossip.impl.gossip.sync;

import com.swirlds.config.api.Configuration;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.BufferedInputStream;
import java.io.InputStream;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;
import org.hiero.base.io.streams.SerializableDataInputStream;
import org.hiero.consensus.gossip.config.SocketConfig;
import org.hiero.consensus.io.counting.ByteCounter;
import org.hiero.consensus.io.counting.CounterType;
import org.hiero.consensus.io.counting.CountingInputStream;

/**
 * A {@link SerializableDataInputStream} that counts the number of bytes read from it and optionally decompresses
 * the data using gzip compression.
 */
public class SyncInputStream extends SerializableDataInputStream {

    private final ByteCounter byteCounter;

    private SyncInputStream(@NonNull final InputStream in, @NonNull final ByteCounter byteCounter) {
        super(in);
        this.byteCounter = byteCounter;
    }

    public static SyncInputStream createSyncInputStream(@NonNull final Configuration configuration, @NonNull final InputStream in, final int bufferSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ByteCounter byteCounter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
