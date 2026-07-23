// SPDX-License-Identifier: Apache-2.0
package com.swirlds.virtualmap;

import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.swirlds.base.utility.Pair;
import com.swirlds.virtualmap.datasource.VirtualLeafBytes;
import com.swirlds.virtualmap.internal.Path;
import com.swirlds.virtualmap.internal.RecordAccessor;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicReference;
import org.hiero.base.concurrent.interrupt.InterruptableConsumer;
import org.hiero.consensus.concurrent.framework.config.ThreadConfiguration;
import org.hiero.consensus.concurrent.manager.ThreadManager;

/**
 * A utility for migrating data within a virtual map from one format to another.
 */
public final class VirtualMapMigration {

    private VirtualMapMigration() {
    }

    private static final int QUEUE_CAPACITY = 10_000;

    private static final String COMPONENT_NAME = "virtual-map-migration";

    public static void extractVirtualMapData(final ThreadManager threadManager, final VirtualMap source, final InterruptableConsumer<Pair<Bytes, Bytes>> handler, final int threadCount) throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void extractVirtualMapDataC(final ThreadManager threadManager, final VirtualMap source, final InterruptableConsumer<Pair<Bytes, Bytes>> handler, final int threadCount) throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
