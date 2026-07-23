// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.event.creator.impl.rules;

import static org.hiero.base.CompareTo.isLessThanOrEqualTo;
import static org.hiero.consensus.event.creator.impl.EventCreationStatus.OVERLOADED;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.time.Duration;
import java.util.Objects;
import java.util.function.Supplier;
import org.hiero.consensus.event.creator.impl.EventCreationStatus;

/**
 * A rule that permits event creation only when the platform is considered to be in a healthy state.
 */
public class PlatformHealthRule implements EventCreationRule {

    private final Duration maximumPermissibleUnhealthyDuration;

    private final Supplier<Duration> currentUnhealthyDurationSupplier;

    /**
     * Constructor.
     *
     * @param maximumPermissibleUnhealthyDuration the maximum permissible duration that the platform can be unhealthy
     *                                            before this rule will prevent event creation
     * @param currentUnhealthyDurationSupplier    a supplier of the current unhealthy duration
     */
    public PlatformHealthRule(@NonNull final Duration maximumPermissibleUnhealthyDuration, @NonNull final Supplier<Duration> currentUnhealthyDurationSupplier) {
        this.maximumPermissibleUnhealthyDuration = Objects.requireNonNull(maximumPermissibleUnhealthyDuration);
        this.currentUnhealthyDurationSupplier = Objects.requireNonNull(currentUnhealthyDurationSupplier);
    }

    @Override
    public boolean isEventCreationPermitted() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void eventWasCreated() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public EventCreationStatus getEventCreationStatus() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
