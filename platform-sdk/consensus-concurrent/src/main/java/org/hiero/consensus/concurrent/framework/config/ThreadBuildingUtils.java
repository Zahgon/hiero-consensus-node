// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.concurrent.framework.config;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import org.hiero.consensus.concurrent.framework.queue.MeasuredBlockingQueue;

/**
 * Static utility methods for the threading framework
 */
final class ThreadBuildingUtils {

    private ThreadBuildingUtils() {
    }

    static <T> BlockingQueue<T> getOrBuildQueue(@NonNull final AbstractQueueThreadConfiguration<?, T> config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
