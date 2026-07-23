// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.HashSet;
import java.util.Set;
import org.hiero.consensus.model.node.NodeId;

/**
 * Command line arguments that can be passed to the browser when starting up
 *
 * @param localNodesToStart the set of nodes to start on this machine
 */
public record CommandLineArgs(@NonNull Set<NodeId> localNodesToStart) {

    /**
     * The command line option to start a set of nodes on this machine
     */
    public static final String OPTION_LOCAL = "-local";

    public static CommandLineArgs parse(@NonNull final String[] args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
