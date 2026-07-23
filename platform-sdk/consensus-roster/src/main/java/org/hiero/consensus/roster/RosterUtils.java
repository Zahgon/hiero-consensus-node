// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.roster;

import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.ServiceEndpoint;
import com.hedera.hapi.node.state.roster.Roster;
import com.hedera.hapi.node.state.roster.RosterEntry;
import com.hedera.hapi.util.HapiUtils;
import com.hedera.node.internal.network.Network;
import com.hedera.node.internal.network.NodeMetadata;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.security.cert.X509Certificate;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import org.hiero.base.crypto.CryptoUtils;
import org.hiero.base.crypto.CryptographyException;
import org.hiero.base.crypto.Hash;
import org.hiero.consensus.model.node.NodeId;
import org.hiero.consensus.roster.internal.PbjRecordHasher;

/**
 * A utility class to help use Rooster and RosterEntry instances.
 */
public final class RosterUtils {

    private static final PbjRecordHasher PBJ_RECORD_HASHER = new PbjRecordHasher();

    private RosterUtils() {
    }

    public static X509Certificate fetchGossipCaCertificate(@NonNull final RosterEntry entry) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isWeightRotation(@NonNull final Roster from, @NonNull final Roster to) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String fetchHostname(@NonNull final RosterEntry entry, final int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int fetchPort(@NonNull final RosterEntry entry, final int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static Hash hash(@NonNull final Roster roster) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public static Map<Long, RosterEntry> toMap(@Nullable final Roster roster) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Map<Long, Integer> toIndicesMap(@NonNull final Roster roster) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int getIndex(@NonNull final Roster roster, final long nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long computeTotalWeight(@NonNull final Roster roster) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RosterEntry getRosterEntry(@NonNull final Roster roster, final long nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static NodeId getNodeId(@NonNull final Roster roster, final int nodeIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NodeId getNodeId(@NonNull final RosterEntry rosterEntry) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RosterEntry getRosterEntryOrNull(@NonNull final Roster roster, final long nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int getNumberWithWeight(@NonNull final Roster roster) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public static String toString(@Nullable final Roster roster) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static Roster rosterFrom(@NonNull final Network network) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
