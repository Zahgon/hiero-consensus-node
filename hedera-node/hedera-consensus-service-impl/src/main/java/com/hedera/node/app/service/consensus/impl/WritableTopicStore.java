// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.consensus.impl;

import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.TopicID;
import com.hedera.hapi.node.state.consensus.Topic;
import com.hedera.node.app.hapi.utils.EntityType;
import com.hedera.node.app.service.entityid.WritableEntityCounters;
import com.swirlds.state.spi.WritableKVState;
import com.swirlds.state.spi.WritableStates;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Set;

/**
 * Provides write methods for modifying underlying data storage mechanisms for
 * working with Topics.
 *
 * <p>This class is not exported from the module. It is an internal implementation detail.
 * This class is not complete, it will be extended with other methods like remove, update etc.,
 */
public class WritableTopicStore extends ReadableTopicStoreImpl {

    private final WritableEntityCounters entityCounters;

    /**
     * Create a new {@link WritableTopicStore} instance.
     *
     * @param states The state to use.
     */
    public WritableTopicStore(@NonNull final WritableStates states, @NonNull final WritableEntityCounters entityCounters) {
        super(states, entityCounters);
        this.entityCounters = entityCounters;
    }

    @Override
    protected WritableKVState<TopicID, Topic> topicState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void put(@NonNull final Topic topic) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void putAndIncrementCount(@NonNull final Topic topic) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Topic get(@NonNull final TopicID topicID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<TopicID> modifiedTopics() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
