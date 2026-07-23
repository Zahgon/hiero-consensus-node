// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.constructable;

import org.hiero.base.constructable.ClassConstructorPair;
import org.hiero.base.constructable.ConstructableRegistry;
import org.hiero.base.constructable.ConstructableRegistryException;
import org.hiero.base.crypto.Hash;
import org.hiero.base.crypto.SerializablePublicKey;
import org.hiero.base.io.SerializableLong;
import org.hiero.consensus.model.event.CesEvent;
import org.hiero.consensus.model.node.NodeId;

/**
 * Bundles the most commonly needed {@link ConstructableRegistry} registrations used across the application.
 */
public final class ConstructableRegistration {

    private ConstructableRegistration() {
    }

    public static void registerCoreConstructables() throws ConstructableRegistryException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void registerSyncConstructables() throws ConstructableRegistryException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void registerAllConstructables() throws ConstructableRegistryException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
