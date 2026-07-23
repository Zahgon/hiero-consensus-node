// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.grpc.impl;

import static java.util.Objects.requireNonNull;
import com.hedera.pbj.runtime.io.buffer.BufferedData;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.swirlds.metrics.api.Counter;
import com.swirlds.metrics.api.Metrics;
import edu.umd.cs.findbugs.annotations.NonNull;
import io.grpc.StatusRuntimeException;
import io.grpc.stub.ServerCalls;
import io.grpc.stub.StreamObserver;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.consensus.metrics.SpeedometerMetric;

/**
 * An instance of either {@link TransactionMethod} or {@link QueryMethod} is created per transaction
 * type and query type.
 */
public abstract class MethodBase implements ServerCalls.UnaryMethod<BufferedData, BufferedData> {

    private static final Logger logger = LogManager.getLogger(MethodBase.class);

    // To be set by configuration. See Issue #4294. Originally this was intended to be the same max size as
    // a transaction, but some files and other responses are much larger. So we had to set this larger.
    private static final int MAX_RESPONSE_SIZE = 1024 * 1024 * 2;

    // Constants for metric names and descriptions
    private static final String COUNTER_HANDLED_NAME_TPL = "%sHdl";

    private static final String COUNTER_HANDLED_DESC_TPL = "number of %s handled";

    private static final String COUNTER_RECEIVED_NAME_TPL = "%sRcv";

    private static final String COUNTER_RECEIVED_DESC_TPL = "number of %s received";

    private static final String COUNTER_FAILED_NAME_TPL = "%sFail";

    private static final String COUNTER_FAILED_DESC_TPL = "number of %s failed";

    private static final String SPEEDOMETER_HANDLED_NAME_TPL = "%sHdl_per_sec";

    private static final String SPEEDOMETER_HANDLED_DESC_TPL = "number of %s handled per second";

    private static final String SPEEDOMETER_RECEIVED_NAME_TPL = "%sRcv_per_sec";

    private static final String SPEEDOMETER_RECEIVED_DESC_TPL = "number of %s received per second";

    /**
     * Per-thread shared {@link BufferedData} for responses. We store these in a thread local, because we do
     * not have control over the thread pool used by the underlying gRPC server.
     */
    @SuppressWarnings(// looks like a false positive ("ThreadLocal" variables should be cleaned up when no longer
    "java:S5164")
    private static final ThreadLocal<BufferedData> // the application
    BUFFER_THREAD_LOCAL = ThreadLocal.withInitial(() -> BufferedData.allocate(MAX_RESPONSE_SIZE));

    /**
     * The name of the service associated with this method.
     */
    protected final String serviceName;

    /**
     * The name of the method.
     */
    protected final String methodName;

    /**
     * A metric for the number of times this method has been invoked
     */
    private final Counter callsReceivedCounter;

    /**
     * A metric for the number of times this method successfully handled an invocation
     */
    private final Counter callsHandledCounter;

    /**
     * A metric for the number of times this method failed to handle an invocation
     */
    private final Counter callsFailedCounter;

    /**
     * A metric for the calls per second successfully this method was invoked
     */
    private final SpeedometerMetric callsReceivedSpeedometer;

    /**
     * A metric for the calls per second successfully handled by this method
     */
    private final SpeedometerMetric callsHandledSpeedometer;

    private final int maxMessageSize;

    /**
     * Create a new instance.
     *
     * @param serviceName a non-null reference to the service name
     * @param methodName a non-null reference to the method name
     */
    MethodBase(@NonNull final String serviceName, @NonNull final String methodName, @NonNull final Metrics metrics, final int maxMessageSize) {
        this.serviceName = requireNonNull(serviceName);
        this.methodName = requireNonNull(methodName);
        this.callsHandledCounter = counter(metrics, COUNTER_HANDLED_NAME_TPL, COUNTER_HANDLED_DESC_TPL);
        this.callsReceivedCounter = counter(metrics, COUNTER_RECEIVED_NAME_TPL, COUNTER_RECEIVED_DESC_TPL);
        this.callsFailedCounter = counter(metrics, COUNTER_FAILED_NAME_TPL, COUNTER_FAILED_DESC_TPL);
        this.callsHandledSpeedometer = speedometer(metrics, SPEEDOMETER_HANDLED_NAME_TPL, SPEEDOMETER_HANDLED_DESC_TPL);
        this.callsReceivedSpeedometer = speedometer(metrics, SPEEDOMETER_RECEIVED_NAME_TPL, SPEEDOMETER_RECEIVED_DESC_TPL);
        this.maxMessageSize = maxMessageSize;
    }

    @Override
    public void invoke(@NonNull final BufferedData requestBuffer, @NonNull final StreamObserver<BufferedData> responseObserver) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Called to handle the method invocation. Implementations should <b>only</b> throw a {@link RuntimeException}
     * if a gRPC <b>ERROR</b> is to be returned.
     *
     * @param requestBuffer The {@link Bytes} containing the protobuf bytes for the request
     * @param responseBuffer A {@link BufferedData} into which the response protobuf bytes may be written
     */
    protected abstract void handle(@NonNull final Bytes requestBuffer, @NonNull final BufferedData responseBuffer);

    @NonNull
    protected final Counter counter(@NonNull final Metrics metrics, @NonNull final String nameTemplate, @NonNull final String descriptionTemplate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    protected final SpeedometerMetric speedometer(@NonNull final Metrics metrics, @NonNull final String nameTemplate, @NonNull final String descriptionTemplate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String calculateBaseName() {
        return serviceName.substring("proto.".length()).replace('.', ':') + ":" + methodName;
    }
}
