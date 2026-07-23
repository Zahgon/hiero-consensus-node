// SPDX-License-Identifier: Apache-2.0
package com.swirlds.state.merkle;

import static com.swirlds.state.StateChangeListener.StateType.MAP;
import static com.swirlds.state.StateChangeListener.StateType.QUEUE;
import static com.swirlds.state.StateChangeListener.StateType.SINGLETON;
import static com.swirlds.state.lifecycle.StateMetadata.computeLabel;
import static com.swirlds.state.merkle.StateItem.CODEC;
import static com.swirlds.state.merkle.StateKeyUtils.kvKey;
import static com.swirlds.state.merkle.StateKeyUtils.queueKey;
import static com.swirlds.state.merkle.StateKeyUtils.queueStateKey;
import static com.swirlds.state.merkle.StateKeyUtils.singletonKey;
import static com.swirlds.state.merkle.StateUtils.STATE_VALUE_QUEUE_STATE;
import static com.swirlds.state.merkle.StateUtils.getStateKeyForSingleton;
import static com.swirlds.state.merkle.StateUtils.unwrap;
import static com.swirlds.state.merkle.StateUtils.wrapValue;
import static com.swirlds.state.merkle.StateValue.extractStateIdFromStateValueOneOf;
import static com.swirlds.state.merkle.vm.VirtualMapQueueHelper.QUEUE_STATE_VALUE_CODEC;
import static com.swirlds.virtualmap.internal.Path.INVALID_PATH;
import static com.swirlds.virtualmap.internal.Path.getParentPath;
import static com.swirlds.virtualmap.internal.Path.getSiblingPath;
import static com.swirlds.virtualmap.internal.Path.isLeft;
import static java.util.Objects.requireNonNull;
import static org.hiero.base.crypto.Cryptography.NULL_HASH;
import com.hedera.pbj.runtime.Codec;
import com.hedera.pbj.runtime.ParseException;
import com.hedera.pbj.runtime.UncheckedParseException;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.swirlds.config.api.Configuration;
import com.swirlds.merkledb.MerkleDbDataSourceBuilder;
import com.swirlds.merkledb.config.MerkleDbConfig;
import com.swirlds.metrics.api.Metrics;
import com.swirlds.state.State;
import com.swirlds.state.StateChangeListener;
import com.swirlds.state.binary.MerkleProof;
import com.swirlds.state.binary.QueueState;
import com.swirlds.state.binary.QueueState.QueueStateCodec;
import com.swirlds.state.binary.SiblingHash;
import com.swirlds.state.lifecycle.StateDefinition;
import com.swirlds.state.lifecycle.StateMetadata;
import com.swirlds.state.merkle.vm.VirtualMapReadableKVState;
import com.swirlds.state.merkle.vm.VirtualMapReadableQueueState;
import com.swirlds.state.merkle.vm.VirtualMapReadableSingletonState;
import com.swirlds.state.merkle.vm.VirtualMapWritableKVState;
import com.swirlds.state.merkle.vm.VirtualMapWritableQueueState;
import com.swirlds.state.merkle.vm.VirtualMapWritableSingletonState;
import com.swirlds.state.spi.CommittableWritableStates;
import com.swirlds.state.spi.EmptyReadableStates;
import com.swirlds.state.spi.KVChangeListener;
import com.swirlds.state.spi.QueueChangeListener;
import com.swirlds.state.spi.ReadableKVState;
import com.swirlds.state.spi.ReadableQueueState;
import com.swirlds.state.spi.ReadableSingletonState;
import com.swirlds.state.spi.ReadableStates;
import com.swirlds.state.spi.WritableKVState;
import com.swirlds.state.spi.WritableKVStateBase;
import com.swirlds.state.spi.WritableQueueState;
import com.swirlds.state.spi.WritableQueueStateBase;
import com.swirlds.state.spi.WritableSingletonState;
import com.swirlds.state.spi.WritableSingletonStateBase;
import com.swirlds.state.spi.WritableStates;
import com.swirlds.virtualmap.VirtualMap;
import com.swirlds.virtualmap.datasource.VirtualLeafBytes;
import com.swirlds.virtualmap.internal.RecordAccessor;
import com.swirlds.virtualmap.internal.merkle.VirtualMapMetadata;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.base.Reservable;
import org.hiero.base.crypto.Hash;
import org.hiero.base.crypto.Mnemonics;
import org.hiero.base.file.FileSystemManager;
import org.json.JSONObject;

/**
 * An implementation of {@link State} backed by a single Virtual Map.
 */
public class VirtualMapStateImpl implements VirtualMapState {

    private static final Logger logger = LogManager.getLogger(VirtualMapStateImpl.class);

    /**
     * Maintains information about all services known by this instance. Map keys are
     * service names, values are service states by service ID.
     */
    protected final Map<String, Map<Integer, StateMetadata<?, ?>>> services = new HashMap<>();

    /**
     * Cache of used {@link ReadableStates}.
     */
    private final Map<String, ReadableStates> readableStatesMap = new ConcurrentHashMap<>();

    /**
     * Cache of used {@link WritableStates}.
     */
    private final Map<String, MerkleWritableStates> writableStatesMap = new HashMap<>();

    /**
     * Listeners to be notified of state changes on {@link MerkleWritableStates#commit()} calls for any service.
     */
    private final List<StateChangeListener> listeners = new ArrayList<>();

    private final Metrics metrics;

    /**
     * The state storage
     */
    protected VirtualMap virtualMap;

    /**
     * Initializes a {@link VirtualMapStateImpl}.
     *
     * @param configuration the platform configuration instance to use when creating the new instance of state
     * @param metrics       the platform metric instance to use when creating the new instance of state
     */
    public VirtualMapStateImpl(@NonNull final Configuration configuration, @NonNull final FileSystemManager fileSystemManager, @NonNull final Metrics metrics) {
        requireNonNull(configuration);
        this.metrics = requireNonNull(metrics);
        final MerkleDbDataSourceBuilder dsBuilder;
        final MerkleDbConfig merkleDbConfig = configuration.getConfigData(MerkleDbConfig.class);
        dsBuilder = new MerkleDbDataSourceBuilder(configuration, fileSystemManager, merkleDbConfig.initialCapacity());
        this.virtualMap = new VirtualMap(dsBuilder, configuration);
        this.virtualMap.registerMetrics(metrics);
    }

    /**
     * Initializes a {@link VirtualMapStateImpl} with the specified {@link VirtualMap}.
     *
     * @param virtualMap the virtual map with pre-registered metrics
     * @param metrics    the platform metric instance to use when creating the new instance of state
     */
    public VirtualMapStateImpl(@NonNull final VirtualMap virtualMap, @NonNull final Metrics metrics) {
        this.virtualMap = requireNonNull(virtualMap);
        this.metrics = requireNonNull(metrics);
        this.virtualMap.registerMetrics(metrics);
    }

    /**
     * Protected constructor for fast-copy.
     *
     * @param from The other state to fast-copy from. Cannot be null.
     */
    protected VirtualMapStateImpl(@NonNull final VirtualMapStateImpl from) {
        this.virtualMap = from.virtualMap.copy();
        this.metrics = from.metrics;
        this.listeners.addAll(from.listeners);
        // Copy over the metadata
        for (final var entry : from.services.entrySet()) {
            this.services.put(entry.getKey(), new HashMap<>(entry.getValue()));
        }
    }

    @Override
    @NonNull
    public ReadableStates getReadableStates(@NonNull String serviceName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public WritableStates getWritableStates(@NonNull final String serviceName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void registerCommitListener(@NonNull final StateChangeListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void unregisterCommitListener(@NonNull final StateChangeListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    VirtualMapStateImpl copy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void computeHash() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void initializeState(@NonNull final StateMetadata<?, ?> md) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeServiceState(@NonNull final String serviceName, final int stateId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Getters and setters
    public Map<String, Map<Integer, StateMetadata<?, ?>>> getServices() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public VirtualMap getRoot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public Hash getHash() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setHash(Hash hash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isMutable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isImmutable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isDestroyed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean release() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Clean up
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Base class implementation for states based on MerkleTree
     */
    @SuppressWarnings({ "rawtypes", "unchecked" })
    private abstract static class MerkleStates implements ReadableStates {

        protected final Map<Integer, StateMetadata<?, ?>> stateMetadata;

        protected final Map<Integer, ReadableKVState<?, ?>> kvInstances;

        protected final Map<Integer, ReadableSingletonState<?>> singletonInstances;

        protected final Map<Integer, ReadableQueueState<?>> queueInstances;

        private final Set<Integer> stateIds;

        /**
         * Create a new instance
         *
         * @param stateMetadata cannot be null
         */
        MerkleStates(@NonNull final Map<Integer, StateMetadata<?, ?>> stateMetadata) {
            this.stateMetadata = requireNonNull(stateMetadata);
            this.stateIds = Collections.unmodifiableSet(stateMetadata.keySet());
            this.kvInstances = new HashMap<>();
            this.singletonInstances = new HashMap<>();
            this.queueInstances = new HashMap<>();
        }

        @NonNull
        @Override
        public <K, V> ReadableKVState<K, V> get(final int stateId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        @Override
        public <V> ReadableSingletonState<V> getSingleton(final int stateId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        @Override
        public <E> ReadableQueueState<E> getQueue(final int stateId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean contains(final int stateId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        @Override
        public Set<Integer> stateIds() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        protected abstract ReadableKVState createReadableKVState(@NonNull StateMetadata md);

        @NonNull
        protected abstract ReadableSingletonState createReadableSingletonState(@NonNull StateMetadata md);

        @NonNull
        protected abstract ReadableQueueState createReadableQueueState(@NonNull StateMetadata md);

        static int extractStateId(@NonNull final StateMetadata<?, ?> md) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        static String extractStateKey(@NonNull final StateMetadata<?, ?> md) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        static <K> Codec<K> extractKeyCodec(@NonNull final StateMetadata<K, ?> md) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        static <V> Codec<V> extractValueCodec(@NonNull final StateMetadata<?, V> md) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An implementation of {@link ReadableStates} based on the merkle tree.
     */
    @SuppressWarnings({ "rawtypes", "unchecked" })
    public final class MerkleReadableStates extends MerkleStates {

        /**
         * Create a new instance
         *
         * @param stateMetadata cannot be null
         */
        MerkleReadableStates(@NonNull final Map<Integer, StateMetadata<?, ?>> stateMetadata) {
            super(stateMetadata);
        }

        @Override
        @NonNull
        protected ReadableKVState<?, ?> createReadableKVState(@NonNull final StateMetadata md) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @NonNull
        protected ReadableSingletonState<?> createReadableSingletonState(@NonNull final StateMetadata md) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        @Override
        protected ReadableQueueState createReadableQueueState(@NonNull StateMetadata md) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An implementation of {@link WritableStates} based on the merkle tree.
     */
    @SuppressWarnings({ "rawtypes", "unchecked" })
    public final class MerkleWritableStates extends MerkleStates implements WritableStates, CommittableWritableStates {

        private final String serviceName;

        /**
         * Create a new instance
         *
         * @param serviceName   cannot be null
         * @param stateMetadata cannot be null
         */
        MerkleWritableStates(@NonNull final String serviceName, @NonNull final Map<Integer, StateMetadata<?, ?>> stateMetadata) {
            super(stateMetadata);
            this.serviceName = requireNonNull(serviceName);
        }

        public void copyAndReleaseVirtualMap(final int stateId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        @Override
        public <K, V> WritableKVState<K, V> get(final int stateId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        @Override
        public <V> WritableSingletonState<V> getSingleton(final int stateId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        @Override
        public <E> WritableQueueState<E> getQueue(final int stateId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @NonNull
        protected WritableKVState<?, ?> createReadableKVState(@NonNull final StateMetadata md) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @NonNull
        protected WritableSingletonState<?> createReadableSingletonState(@NonNull final StateMetadata md) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        @Override
        protected WritableQueueState<?> createReadableQueueState(@NonNull final StateMetadata md) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void commit() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void remove(final int stateId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private <V> void registerSingletonListener(@NonNull final WritableSingletonStateBase<V> singletonState, @NonNull final StateChangeListener listener) {
            final var stateId = singletonState.getStateId();
            singletonState.registerListener(value -> listener.singletonUpdateChange(stateId, value));
        }

        private <V> void registerQueueListener(@NonNull final WritableQueueStateBase<V> queueState, @NonNull final StateChangeListener listener) {
            final var stateId = queueState.getStateId();
            queueState.registerListener(new QueueChangeListener<>() {

                @Override
                public void queuePushChange(@NonNull final V value) {
                    throw new UnsupportedOperationException("STUB: not implemented");
                }

                @Override
                public void queuePopChange() {
                    throw new UnsupportedOperationException("STUB: not implemented");
                }
            });
        }

        private <K, V> void registerKVListener(WritableKVStateBase<K, V> state, StateChangeListener listener) {
            final var stateId = state.getStateId();
            state.registerListener(new KVChangeListener<>() {

                @Override
                public void mapUpdateChange(@NonNull final K key, @NonNull final V value) {
                    throw new UnsupportedOperationException("STUB: not implemented");
                }

                @Override
                public void mapDeleteChange(@NonNull final K key) {
                    throw new UnsupportedOperationException("STUB: not implemented");
                }
            });
        }
    }

    public void commitSingletons() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getSingletonPath(final int stateId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getQueueElementPath(final int stateId, @NonNull final Bytes expectedValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getKvPath(final int stateId, @NonNull final Bytes key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Hash getHashForPath(long path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MerkleProof getMerkleProof(final long path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isHashed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getInfoJson() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    @Override
    public Bytes getKv(final int stateId, @NonNull final Bytes key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Bytes getSingleton(final int singletonId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    @Override
    public QueueState getQueueState(final int stateID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    @Override
    public Bytes peekQueueHead(final int stateId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    @Override
    public Bytes peekQueueTail(final int stateId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    @Override
    public Bytes peekQueue(final int stateID, final int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Bytes> getQueueAsList(final int stateID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void updateSingleton(final int stateId, @NonNull final Bytes value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void removeSingleton(int stateId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void updateKv(final int stateId, @NonNull final Bytes key, @Nullable final Bytes value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void removeKv(final int stateId, @NonNull final Bytes key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void pushQueue(final int stateId, @NonNull final Bytes value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Bytes popQueue(final int stateId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void removeQueue(int stateId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
