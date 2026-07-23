// SPDX-License-Identifier: Apache-2.0
package com.swirlds.component.framework.model.internal.analysis;

import static com.swirlds.logging.legacy.LogMarker.EXCEPTION;
import static com.swirlds.logging.legacy.LogMarker.STARTUP;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Set;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Utilities for sanity checking input wires.
 */
public final class InputWireChecks {

    private static final Logger logger = LogManager.getLogger(InputWireChecks.class);

    private InputWireChecks() {
    }

    public static boolean checkForUnboundInputWires(@NonNull final Set<InputWireDescriptor> inputWires, @NonNull final Set<InputWireDescriptor> boundInputWires) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
