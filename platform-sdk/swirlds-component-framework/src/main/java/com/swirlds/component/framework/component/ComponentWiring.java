// SPDX-License-Identifier: Apache-2.0
package com.swirlds.component.framework.component;

import static com.swirlds.component.framework.model.diagram.HyperlinkBuilder.platformCoreHyperlink;
import com.swirlds.component.framework.component.internal.FilterToBind;
import com.swirlds.component.framework.component.internal.InputWireToBind;
import com.swirlds.component.framework.component.internal.TransformerToBind;
import com.swirlds.component.framework.component.internal.WiringComponentProxy;
import com.swirlds.component.framework.model.WiringModel;
import com.swirlds.component.framework.schedulers.TaskScheduler;
import com.swirlds.component.framework.schedulers.builders.TaskSchedulerConfiguration;
import com.swirlds.component.framework.schedulers.builders.TaskSchedulerType;
import com.swirlds.component.framework.transformers.WireFilter;
import com.swirlds.component.framework.transformers.WireTransformer;
import com.swirlds.component.framework.wires.input.BindableInputWire;
import com.swirlds.component.framework.wires.input.InputWire;
import com.swirlds.component.framework.wires.output.OutputWire;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.ToLongFunction;

/**
 * Builds and manages input/output wires for a component.
 *
 * @param <COMPONENT_TYPE> the type of the component
 * @param <OUTPUT_TYPE>    the output type of the component
 */
@SuppressWarnings("unchecked")
public class ComponentWiring<COMPONENT_TYPE, OUTPUT_TYPE> {

    private final WiringModel model;

    private final TaskScheduler<OUTPUT_TYPE> scheduler;

    private final Class<COMPONENT_TYPE> clazz;

    /**
     * The component that implements the business logic. Will be null until {@link #bind(Object)} is called.
     */
    private COMPONENT_TYPE component;

    /**
     * Input wires that have been created for this component.
     */
    private final Map<Method, BindableInputWire<Object, Object>> inputWires = new HashMap<>();

    /**
     * Input wires that need to be bound.
     */
    private final List<InputWireToBind<COMPONENT_TYPE, Object, OUTPUT_TYPE>> inputsToBind = new ArrayList<>();

    /**
     * Previously created transformers/splitters/filters.
     */
    private final Map<Method, OutputWire<?>> alternateOutputs = new HashMap<>();

    /**
     * Transformers that need to be bound.
     */
    private final List<TransformerToBind<COMPONENT_TYPE, Object, Object>> transformersToBind = new ArrayList<>();

    /**
     * Filters that need to be bound.
     */
    private final List<FilterToBind<COMPONENT_TYPE, Object>> filtersToBind = new ArrayList<>();

    /**
     * A splitter (if one has been constructed).
     */
    private OutputWire<Object> splitterOutput;

    /**
     * Create a new component wiring.
     *
     * @param model     the wiring model that will contain the component
     * @param clazz     the interface class of the component
     * @param scheduler the task scheduler that will run the component
     * @deprecated use {@link #ComponentWiring(WiringModel, Class, TaskSchedulerConfiguration)} instead. Once all uses
     * have been updated, this constructor will be removed.
     */
    @Deprecated
    public ComponentWiring(@NonNull final WiringModel model, @NonNull final Class<COMPONENT_TYPE> clazz, @NonNull final TaskScheduler<OUTPUT_TYPE> scheduler) {
        this.model = Objects.requireNonNull(model);
        this.scheduler = Objects.requireNonNull(scheduler);
        this.clazz = Objects.requireNonNull(clazz);
        if (!clazz.isInterface()) {
            throw new IllegalArgumentException("Component class " + clazz.getName() + " is not an interface.");
        }
    }

    /**
     * Create a new component wiring.
     *
     * @param model                  the wiring model that will contain the component
     * @param clazz                  the interface class of the component
     * @param schedulerConfiguration for the task scheduler that will run the component
     */
    public ComponentWiring(@NonNull final WiringModel model, @NonNull final Class<COMPONENT_TYPE> clazz, @NonNull final TaskSchedulerConfiguration schedulerConfiguration) {
        this(model, clazz, schedulerConfiguration, data -> 1);
    }

    /**
     * Create a new component wiring.
     *
     * @param model                  the wiring model that will contain the component
     * @param clazz                  the interface class of the component
     * @param schedulerConfiguration for the task scheduler that will run the component
     * @param dataCounter            the function to weight input data objects for health monitoring
     */
    public ComponentWiring(@NonNull final WiringModel model, @NonNull final Class<COMPONENT_TYPE> clazz, @NonNull final TaskSchedulerConfiguration schedulerConfiguration, @NonNull final ToLongFunction<Object> dataCounter) {
        this.model = Objects.requireNonNull(model);
        Objects.requireNonNull(schedulerConfiguration);
        this.clazz = Objects.requireNonNull(clazz);
        final String schedulerName;
        final SchedulerLabel schedulerLabelAnnotation = clazz.getAnnotation(SchedulerLabel.class);
        if (schedulerLabelAnnotation == null) {
            schedulerName = clazz.getSimpleName();
        } else {
            schedulerName = schedulerLabelAnnotation.value();
        }
        this.scheduler = model.<OUTPUT_TYPE>schedulerBuilder(schedulerName).configure(schedulerConfiguration).// FUTURE WORK: all components not currently in platform core should move there
        withHyperlink(platformCoreHyperlink(clazz)).withDataCounter(dataCounter).build();
        if (!clazz.isInterface()) {
            throw new IllegalArgumentException("Component class " + clazz.getName() + " is not an interface.");
        }
    }

    @NonNull
    public OutputWire<OUTPUT_TYPE> getOutputWire() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <INPUT_TYPE> InputWire<INPUT_TYPE> getInputWire(@NonNull final BiFunction<COMPONENT_TYPE, INPUT_TYPE, OUTPUT_TYPE> handler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <INPUT_TYPE> InputWire<INPUT_TYPE> getInputWire(@NonNull final BiFunction<COMPONENT_TYPE, INPUT_TYPE, OUTPUT_TYPE> handler, @Nullable final String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <INPUT_TYPE> InputWire<INPUT_TYPE> getInputWire(@NonNull final BiConsumer<COMPONENT_TYPE, INPUT_TYPE> handler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <INPUT_TYPE> InputWire<INPUT_TYPE> getInputWire(@NonNull final BiConsumer<COMPONENT_TYPE, INPUT_TYPE> handler, @Nullable final String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public <INPUT_TYPE> InputWire<INPUT_TYPE> getInputWire(@NonNull final Function<COMPONENT_TYPE, OUTPUT_TYPE> handler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public <INPUT_TYPE> InputWire<INPUT_TYPE> getInputWire(@NonNull final Function<COMPONENT_TYPE, OUTPUT_TYPE> handler, @Nullable final String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public <INPUT_TYPE> InputWire<INPUT_TYPE> getInputWire(@NonNull final Consumer<COMPONENT_TYPE> handler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public <TRANSFORMED_TYPE> OutputWire<TRANSFORMED_TYPE> getTransformedOutput(@NonNull final BiFunction<COMPONENT_TYPE, OUTPUT_TYPE, TRANSFORMED_TYPE> transformation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <ELEMENT, TRANSFORMED_TYPE> OutputWire<TRANSFORMED_TYPE> getSplitAndTransformedOutput(@NonNull final BiFunction<COMPONENT_TYPE, ELEMENT, TRANSFORMED_TYPE> transformation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public OutputWire<OUTPUT_TYPE> getFilteredOutput(@NonNull final BiFunction<COMPONENT_TYPE, OUTPUT_TYPE, Boolean> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public <ELEMENT> OutputWire<ELEMENT> getSplitAndFilteredOutput(@NonNull final BiFunction<COMPONENT_TYPE, ELEMENT, Boolean> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public <ELEMENT> OutputWire<ELEMENT> getSplitOutput() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create a transformed output wire or return the existing one if it has already been created.
     *
     * @param transformation     the function that will transform the output, must be a static method on the component
     * @param transformerSource  the source of the data to transform (i.e. the base output wire or the output wire of
     *                           the splitter)
     * @param <ELEMENT>          the type of the elements passed to the transformer
     * @param <TRANSFORMED_TYPE> the type of the transformed output
     * @return the transformed output wire
     */
    @NonNull
    private <ELEMENT, TRANSFORMED_TYPE> OutputWire<TRANSFORMED_TYPE> getOrBuildTransformer(@NonNull final BiFunction<COMPONENT_TYPE, ELEMENT, TRANSFORMED_TYPE> transformation, @NonNull final OutputWire<ELEMENT> transformerSource) {
        Objects.requireNonNull(transformation);
        // Since multiple threads can call getInputWire at the same time, we create a new proxy instance every time
        final WiringComponentProxy<COMPONENT_TYPE> proxy = new WiringComponentProxy<>(clazz);
        try {
            transformation.apply(proxy.getProxyComponent(), null);
        } catch (final NullPointerException e) {
            throw new IllegalStateException("Component wiring does not support primitive input types or return types. " + "Use a boxed primitive instead.", e);
        }
        final Method method = proxy.getMostRecentlyInvokedMethod();
        if (!method.isDefault()) {
            throw new IllegalArgumentException("Method " + method.getName() + " does not have a default.");
        }
        if (alternateOutputs.containsKey(method)) {
            // We've already created this transformer.
            return (OutputWire<TRANSFORMED_TYPE>) alternateOutputs.get(method);
        }
        final String wireLabel;
        final InputWireLabel inputWireLabel = method.getAnnotation(InputWireLabel.class);
        if (inputWireLabel == null) {
            wireLabel = "data to transform";
        } else {
            wireLabel = inputWireLabel.value();
        }
        final String schedulerLabel;
        final SchedulerLabel schedulerLabelAnnotation = method.getAnnotation(SchedulerLabel.class);
        if (schedulerLabelAnnotation == null) {
            schedulerLabel = method.getName();
        } else {
            schedulerLabel = schedulerLabelAnnotation.value();
        }
        final WireTransformer<ELEMENT, TRANSFORMED_TYPE> transformer = new WireTransformer<>(model, schedulerLabel, wireLabel);
        transformerSource.solderTo(transformer.getInputWire());
        alternateOutputs.put(method, transformer.getOutputWire());
        if (component == null) {
            // we will bind this later
            transformersToBind.add((TransformerToBind<COMPONENT_TYPE, Object, Object>) new TransformerToBind<>(transformer, transformation));
        } else {
            // bind this now
            transformer.bind(x -> transformation.apply(component, x));
        }
        return transformer.getOutputWire();
    }

    /**
     * Create a filtered output wire or return the existing one if it has already been created.
     *
     * @param predicate    the filter predicate
     * @param filterSource the source of the data to filter (i.e. the base output wire or the output wire of the
     *                     splitter)
     * @param <ELEMENT>    the type of the elements passed to the filter
     * @return the output wire of the filter
     */
    private <ELEMENT> OutputWire<ELEMENT> getOrBuildFilter(@NonNull final BiFunction<COMPONENT_TYPE, ELEMENT, Boolean> predicate, @NonNull final OutputWire<ELEMENT> filterSource) {
        Objects.requireNonNull(predicate);
        // Since multiple threads can call getInputWire at the same time, we create a new proxy instance every time
        final WiringComponentProxy<COMPONENT_TYPE> proxy = new WiringComponentProxy<>(clazz);
        try {
            predicate.apply(proxy.getProxyComponent(), null);
        } catch (final NullPointerException e) {
            throw new IllegalStateException("Component wiring does not support primitive input types or return types. " + "Use a boxed primitive instead.", e);
        }
        final Method method = proxy.getMostRecentlyInvokedMethod();
        if (!method.isDefault()) {
            throw new IllegalArgumentException("Method " + method.getName() + " does not have a default.");
        }
        if (alternateOutputs.containsKey(method)) {
            // We've already created this filter.
            return (OutputWire<ELEMENT>) alternateOutputs.get(method);
        }
        final String wireLabel;
        final InputWireLabel inputWireLabel = method.getAnnotation(InputWireLabel.class);
        if (inputWireLabel == null) {
            wireLabel = "data to filter";
        } else {
            wireLabel = inputWireLabel.value();
        }
        final String schedulerLabel;
        final SchedulerLabel schedulerLabelAnnotation = method.getAnnotation(SchedulerLabel.class);
        if (schedulerLabelAnnotation == null) {
            schedulerLabel = method.getName();
        } else {
            schedulerLabel = schedulerLabelAnnotation.value();
        }
        final WireFilter<ELEMENT> filter = new WireFilter<>(model, schedulerLabel, wireLabel);
        filterSource.solderTo(filter.getInputWire());
        alternateOutputs.put(method, filter.getOutputWire());
        if (component == null) {
            // we will bind this later
            filtersToBind.add((FilterToBind<COMPONENT_TYPE, Object>) new FilterToBind<>(filter, predicate));
        } else {
            // bind this now
            filter.bind(x -> predicate.apply(component, x));
        }
        return filter.getOutputWire();
    }

    /**
     * Get the input wire for a specified method.
     *
     * @param method                                  the method that will handle data on the input wire
     * @param handlerWithReturn                       the handler for the method if it has a return type
     * @param handlerWithoutReturn                    the handler for the method if it does not have a return type
     * @param handlerWithoutParameter                 the handler for the method if it does not have a parameter
     * @param handlerWithoutReturnAndWithoutParameter the handler for the method if it does not have a return type and
     *                                                does not have a parameter
     * @param <INPUT_TYPE>                            the input type
     * @return the input wire
     */
    private <INPUT_TYPE> InputWire<INPUT_TYPE> getOrBuildInputWire(@NonNull final Method method, @Nullable final BiFunction<COMPONENT_TYPE, INPUT_TYPE, OUTPUT_TYPE> handlerWithReturn, @Nullable final BiConsumer<COMPONENT_TYPE, INPUT_TYPE> handlerWithoutReturn, @Nullable final Function<COMPONENT_TYPE, OUTPUT_TYPE> handlerWithoutParameter, @Nullable final Consumer<COMPONENT_TYPE> handlerWithoutReturnAndWithoutParameter) {
        return getOrBuildInputWire(method, handlerWithReturn, handlerWithoutReturn, handlerWithoutParameter, handlerWithoutReturnAndWithoutParameter, null);
    }

    /**
     * Get the input wire for a specified method.
     *
     * @param method                                  the method that will handle data on the input wire
     * @param handlerWithReturn                       the handler for the method if it has a return type
     * @param handlerWithoutReturn                    the handler for the method if it does not have a return type
     * @param handlerWithoutParameter                 the handler for the method if it does not have a parameter
     * @param handlerWithoutReturnAndWithoutParameter the handler for the method if it does not have a return type and
     *                                                does not have a parameter
     * @param name                                    the optional name of the input wire. It is only used if the
     *                                                {@code InputWire} has not been created yet.
     * @param <INPUT_TYPE>                            the input type
     * @return the input wire
     */
    private <INPUT_TYPE> InputWire<INPUT_TYPE> getOrBuildInputWire(@NonNull final Method method, @Nullable final BiFunction<COMPONENT_TYPE, INPUT_TYPE, OUTPUT_TYPE> handlerWithReturn, @Nullable final BiConsumer<COMPONENT_TYPE, INPUT_TYPE> handlerWithoutReturn, @Nullable final Function<COMPONENT_TYPE, OUTPUT_TYPE> handlerWithoutParameter, @Nullable final Consumer<COMPONENT_TYPE> handlerWithoutReturnAndWithoutParameter, @Nullable final String name) {
        if (inputWires.containsKey(method)) {
            // We've already created this wire
            return (InputWire<INPUT_TYPE>) inputWires.get(method);
        }
        if (model.isRunning()) {
            throw new IllegalStateException("Cannot create new input wires after the model has been started.");
        }
        final String label;
        if (name != null) {
            label = name;
        } else {
            final InputWireLabel inputWireLabel = method.getAnnotation(InputWireLabel.class);
            if (inputWireLabel == null) {
                label = method.getName();
            } else {
                label = inputWireLabel.value();
            }
        }
        final BindableInputWire<INPUT_TYPE, OUTPUT_TYPE> inputWire = scheduler.buildInputWire(label);
        inputWires.put(method, (BindableInputWire<Object, Object>) inputWire);
        if (component == null) {
            // we will bind this later
            inputsToBind.add((InputWireToBind<COMPONENT_TYPE, Object, OUTPUT_TYPE>) new InputWireToBind<>(inputWire, handlerWithReturn, handlerWithoutReturn, handlerWithoutParameter, handlerWithoutReturnAndWithoutParameter));
        } else {
            // bind this now
            if (handlerWithReturn != null) {
                inputWire.bind(x -> handlerWithReturn.apply(component, x));
            } else if (handlerWithoutReturn != null) {
                inputWire.bindConsumer(x -> {
                    handlerWithoutReturn.accept(component, x);
                });
            } else if (handlerWithoutParameter != null) {
                inputWire.bind(x -> handlerWithoutParameter.apply(component));
            } else {
                assert handlerWithoutReturnAndWithoutParameter != null;
                inputWire.bindConsumer(x -> {
                    handlerWithoutReturnAndWithoutParameter.accept(component);
                });
            }
        }
        return inputWire;
    }

    public void flush() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void startSquelching() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void stopSquelching() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void bind(@NonNull final COMPONENT_TYPE component) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void bind(@NonNull final Supplier<COMPONENT_TYPE> componentBuilder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public String getSchedulerName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
