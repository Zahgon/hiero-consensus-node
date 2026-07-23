// SPDX-License-Identifier: Apache-2.0
package com.hedera.statevalidation.validator;

import static com.hedera.statevalidation.validator.Validator.ALL_GROUP;
import com.hedera.statevalidation.ValidateCommand;
import com.hedera.statevalidation.validator.listener.ValidationListener;
import com.hedera.statevalidation.validator.model.DiskDataItem.Type;
import com.hedera.statevalidation.validator.util.ValidationException;
import com.swirlds.state.merkle.VirtualMapState;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Central registry for all state validators.
 *
 * <p>This class serves as the single source of truth for validator registration and instantiation.
 *
 * <h2>Adding a New Validator</h2>
 * <p>To register a new validator:
 * <ol>
 *     <li>Create your validator class implementing one of the validator interfaces
 *         ({@link HashChunkValidator}, {@link HdhmBucketValidator}, {@link LeafBytesValidator},
 *         or base {@link Validator} for individual validators)</li>
 *     <li>Add a new instance to {@link #ALL_VALIDATORS} list below</li>
 *     <li>Optionally, add a new validator group to {@link ValidateCommand}</li>
 * </ol>
 *
 * <p>That's it. The registry automatically categorizes validators based on their interface:
 * <ul>
 *     <li>{@link HashChunkValidator} → {@link Type#ID2C} (Chunk ID to Chunk)</li>
 *     <li>{@link HdhmBucketValidator} → {@link Type#K2P} (Key to Path)</li>
 *     <li>{@link LeafBytesValidator} → {@link Type#P2KV} (Path to Key/Value)</li>
 *     <li>Base {@link Validator} only → Individual validator (runs outside the pipeline)</li>
 * </ul>
 *
 * @see Validator
 * @see ValidationListener
 */
public final class ValidatorRegistry {

    /**
     * Master set of all available validators.
     */
    private static final Set<Validator> ALL_VALIDATORS = Set.of(new HashChunkIntegrityValidator(), new HdhmBucketIntegrityValidator(), new LeafBytesIntegrityValidator(), new AccountAndSupplyValidator(), new TokenRelationsIntegrityValidator(), new EntityIdCountValidator(), new EntityIdUniquenessValidator(), new RehashValidator(), new RootHashValidator());

    public static Map<Type, Set<Validator>> getPipelineValidators() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Set<Validator> getIndividualValidators() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Map<Type, Set<Validator>> createAndInitValidators(@NonNull final VirtualMapState state, @NonNull final String[] validationGroups, @NonNull final Set<ValidationListener> validationListeners) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<Validator> createAndInitIndividualValidators(@NonNull final VirtualMapState state, @NonNull final String[] validationGroups, @NonNull final Set<ValidationListener> validationListeners) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean tryInitialize(@NonNull final Validator validator, @NonNull final VirtualMapState state, @NonNull final Set<ValidationListener> listeners) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
