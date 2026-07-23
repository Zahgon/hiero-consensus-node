// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.gossip.impl.gossip.sync;

import com.swirlds.config.api.Configuration;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.BufferedOutputStream;
import java.io.OutputStream;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import org.hiero.base.io.streams.SerializableDataOutputStream;
import org.hiero.consensus.gossip.config.SocketConfig;
import org.hiero.consensus.io.counting.ByteCounter;
import org.hiero.consensus.io.counting.CounterType;
import org.hiero.consensus.io.counting.CountingOutputStream;

/**
 * A {@link SerializableDataOutputStream} that counts the number of bytes written to it and optionally compresses
 * the data using gzip compression.
 */
public class SyncOutputStream extends SerializableDataOutputStream {

    private final ByteCounter connectionByteCounter;

    protected SyncOutputStream(@NonNull final OutputStream out, @NonNull final ByteCounter connectionByteCounter) {
        super(out);
        this.connectionByteCounter = connectionByteCounter;
    }

    public static SyncOutputStream createSyncOutputStream(@NonNull final Configuration configuration, @NonNull final OutputStream out, final int bufferSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ByteCounter connectionByteCounter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
