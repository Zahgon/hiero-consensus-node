// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.workflows.query;

import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.transaction.Query;
import com.hedera.node.app.spi.workflows.QueryHandler;
import edu.umd.cs.findbugs.annotations.NonNull;
import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * A {@code QueryDispatcher} provides functionality to forward validate, and reply-query requests to
 * the appropriate handler
 */
@Singleton
public class QueryDispatcher {

    private static final String QUERY_NOT_SET = "Query not set";

    private final QueryHandlers handlers;

    /**
     * Constructor of {@code QueryDispatcher}
     *
     * @param handlers a {@link QueryHandlers} record with all available handlers
     * @throws NullPointerException if one of the parameters is {@code null}
     */
    @Inject
    public QueryDispatcher(@NonNull final QueryHandlers handlers) {
        this.handlers = requireNonNull(handlers);
    }

    @NonNull
    public QueryHandler getHandler(@NonNull final Query query) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
