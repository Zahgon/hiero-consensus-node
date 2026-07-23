// SPDX-License-Identifier: Apache-2.0
package org.hiero.base.constructable;

import static java.util.Objects.requireNonNull;
import com.swirlds.base.time.Time;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;

/**
 * Keeps track of the {@link RuntimeConstructable} objects currently in memory.
 * One registry per process.
 */
public final class RuntimeObjectRegistry {

    /**
     * Contains records of runtime objects, per class, that are currently in memory or that were recently in memory.
     */
    private static final Map<Class<?>, List<RuntimeObjectRecord>> RECORDS = new ConcurrentHashMap<>();

    /**
     * The time provider. This is used to get the current time for the records.
     *
     * <p>We also use this field to check if the registry has already been initialized by checking if it is {@code null}.
     * An {@link AtomicReference} is used to make the check thread-safe.
     */
    private static final AtomicReference<Time> time = new AtomicReference<>(null);

    private RuntimeObjectRegistry() {
    }

    public static void initialize(@NonNull final Time newValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> RuntimeObjectRecord createRecord(final Class<T> cls) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> RuntimeObjectRecord createRecord(final Class<T> cls, final Object metadata) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> int getActiveObjectsCount(final Class<T> cls) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Duration getOldestActiveObjectAge(final Class<T> cls, final Instant now) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RuntimeObjectRecord getOldestActiveObjectRecord(final Class<?> cls) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RuntimeObjectRecord getNewestActiveObjectRecord(final Class<?> cls) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get a record associated with the runtime object of the specified class tracked in this registry.
     *
     * @param cls    the object class
     * @param oldest if true, get the oldest record; if false, get the newest record
     * @return the record requested, or null if there are no records available for this class
     */
    private static RuntimeObjectRecord getActiveObjectRecord(final Class<?> cls, final boolean oldest) {
        final List<RuntimeObjectRecord> classRecords = RECORDS.get(cls);
        if (classRecords == null || classRecords.isEmpty()) {
            return null;
        }
        try {
            // The list may become empty at any moment, as the method isn't synchronized, so we catch the exception
            return oldest ? classRecords.getFirst() : classRecords.getLast();
        } catch (final IndexOutOfBoundsException | NoSuchElementException e) {
            // NoSuchElementException can be thrown by getFirst() or getLast()
            // since getFirst() & getLast() are not synchronized, the get() within them may throw
            // IndexOutOfBoundsException
            return null;
        }
    }

    public static Set<Class<?>> getTrackedClasses() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void reset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
