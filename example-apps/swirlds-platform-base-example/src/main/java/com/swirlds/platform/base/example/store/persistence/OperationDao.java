// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.base.example.store.persistence;

import static java.util.Objects.isNull;
import com.google.common.base.Predicates;
import com.swirlds.platform.base.example.server.DataTransferUtils;
import com.swirlds.platform.base.example.store.domain.Operation;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Predicate;
import org.apache.logging.log4j.util.Strings;

/**
 * in-memory simple data layer for Operations
 */
public class OperationDao {

    private static class InstanceHolder {

        private static final OperationDao INSTANCE = new OperationDao();
    }

    @NonNull
    public static OperationDao getInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    private static final Map<String, Operation> OPERATIONS = new ConcurrentHashMap<>();

    @NonNull
    public Operation save(@NonNull final Operation operation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public List<Operation> findByCriteria(@NonNull final Criteria criteria) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Searching criteria
     */
    public record Criteria(String uuid, String itemId, Date from, Date to, BigDecimal unitaryPriceFrom, BigDecimal unitaryPriceTo) {

        @NonNull
        public static Criteria fromMap(@NonNull final Map<String, String> parameters) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * @return a predicate to perform the search
         */
        private Predicate<Operation> toSearchPredicate() {
            if (Strings.isNotBlank(uuid)) {
                return (t) -> uuid.equals(t.uuid());
            }
            Predicate<Operation> result = Predicates.alwaysTrue();
            if (Strings.isNotBlank(itemId)) {
                result = result.and(t -> t.details().stream().anyMatch(d -> itemId.equals(d.itemId())));
            }
            if (Objects.nonNull(from)) {
                result = result.and(t -> new Date(t.timestamp()).after(from));
            }
            if (Objects.nonNull(to)) {
                result = result.and(t -> new Date(t.timestamp()).before(to));
            }
            if (Objects.nonNull(unitaryPriceFrom)) {
                result = result.and(t -> t.details().stream().allMatch(d -> unitaryPriceFrom.compareTo(d.unitaryPrice()) <= 0));
            }
            if (Objects.nonNull(unitaryPriceTo)) {
                result = result.and(t -> t.details().stream().allMatch(d -> unitaryPriceFrom.compareTo(d.unitaryPrice()) >= 0));
            }
            return result;
        }
    }
}
