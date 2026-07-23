// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.wiring;

import com.swirlds.component.framework.transformers.AdvancedTransformation;
import com.swirlds.platform.eventhandling.StateWithHashComplexity;
import edu.umd.cs.findbugs.annotations.NonNull;
import org.hiero.consensus.state.signed.ReservedSignedState;

/**
 * Manages reservations of a signed state contained in a {@link StateWithHashComplexity} object, when the StateAndRound
 * needs to be reduced to just the state.
 * <p>
 * The contract for managing reservations across vertexes in the wiring is as follows:
 * <ul>
 *     <li>Each vertex, on input, will receive a state reserved for that vertex</li>
 *     <li>The vertex which should either release that state, or return it</li>
 * </ul>
 * The reserver enforces this contract by reserving the state for each input wire, and then releasing the reservation
 * made for the reserver.
 * <p>
 * For each input wire, {@link #transform(StateWithHashComplexity)} will be called once, reserving the state for that input
 * wire. After a reservation is made for each input wire, {@link #inputCleanup(StateWithHashComplexity)} will be called once to
 * release the original reservation.
 *
 * @param name the name of the reserver
 */
public record StateWithHashComplexityToStateReserver(@NonNull String name) implements AdvancedTransformation<StateWithHashComplexity, ReservedSignedState> {

    @NonNull
    @Override
    public ReservedSignedState transform(@NonNull final StateWithHashComplexity stateWithHashComplexity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void inputCleanup(@NonNull final StateWithHashComplexity stateWithHashComplexity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void outputCleanup(@NonNull final ReservedSignedState reservedSignedState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public String getTransformerName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public String getTransformerInputName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
