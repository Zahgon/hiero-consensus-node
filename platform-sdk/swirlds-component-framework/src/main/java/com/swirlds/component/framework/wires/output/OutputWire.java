// SPDX-License-Identifier: Apache-2.0
package com.swirlds.component.framework.wires.output;

import static com.swirlds.component.framework.schedulers.builders.TaskSchedulerType.NO_OP;
import com.swirlds.component.framework.model.TraceableWiringModel;
import com.swirlds.component.framework.schedulers.TaskScheduler;
import com.swirlds.component.framework.schedulers.builders.TaskSchedulerType;
import com.swirlds.component.framework.transformers.AdvancedTransformation;
import com.swirlds.component.framework.transformers.WireFilter;
import com.swirlds.component.framework.transformers.WireListSplitter;
import com.swirlds.component.framework.transformers.WireTransformer;
import com.swirlds.component.framework.wires.SolderType;
import com.swirlds.component.framework.wires.input.BindableInputWire;
import com.swirlds.component.framework.wires.input.InputWire;
import com.swirlds.component.framework.wires.output.internal.TransformingOutputWire;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.lang.Thread.UncaughtExceptionHandler;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

/**
 * Describes the output of a task scheduler. Can be soldered to wire inputs or lambdas.
 *
 * @param <OUT> the output type of the object
 */
public abstract class OutputWire<OUT> {

    private final TraceableWiringModel model;

    private final String name;

    private final UncaughtExceptionHandler uncaughtExceptionHandler;

    /**
     * Constructor.
     *
     * @param model                    the wiring model containing this output wire
     * @param name                     the name of the output wire
     * @param uncaughtExceptionHandler handler for uncaught exceptions that occur while processing data on this output
     *                                 wire
     */
    public OutputWire(@NonNull final TraceableWiringModel model, @NonNull final String name, @NonNull final UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.model = Objects.requireNonNull(model);
        this.name = Objects.requireNonNull(name);
        this.uncaughtExceptionHandler = Objects.requireNonNull(uncaughtExceptionHandler);
    }

    @NonNull
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    protected TraceableWiringModel getModel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    protected UncaughtExceptionHandler getUncaughtExceptionHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void solderTo(@NonNull final InputWire<OUT> inputWire) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void orderedSolderTo(@NonNull final List<InputWire<OUT>> inputWires) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void solderTo(@NonNull final InputWire<OUT> inputWire, @NonNull final SolderType solderType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void solderForMonitoring(@NonNull final Consumer<OUT> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void solderTo(@NonNull final String handlerName, @NonNull final String inputWireLabel, @NonNull final Consumer<OUT> handler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public OutputWire<OUT> buildFilter(@NonNull final String filterName, @NonNull final String filterInputName, @NonNull final Predicate<OUT> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @NonNull
    public <ELEMENT> OutputWire<ELEMENT> buildSplitter(@NonNull final String splitterName, @NonNull final String splitterInputName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public <NEW_OUT> OutputWire<NEW_OUT> buildTransformer(@NonNull final String transformerName, @NonNull final String transformerInputName, @NonNull final Function<OUT, NEW_OUT> transformer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public <NEW_OUT> OutputWire<NEW_OUT> buildAdvancedTransformer(@NonNull final AdvancedTransformation<OUT, NEW_OUT> transformer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a new forwarding destination.
     *
     * @param destination the destination to forward data to
     */
    protected abstract void addForwardingDestination(@NonNull final Consumer<OUT> destination);
}
