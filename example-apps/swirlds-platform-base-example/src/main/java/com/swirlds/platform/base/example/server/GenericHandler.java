// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.base.example.server;

import com.google.common.base.Preconditions;
import com.sun.net.httpserver.HttpExchange;
import com.swirlds.platform.base.example.ext.BaseContext;
import com.swirlds.platform.base.example.store.persistence.exception.EntityNotFoundException;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.consensus.metrics.extensions.CountPerSecond;

/**
 * A generic {@link HttpHandlerDefinition} that deals with most generic http operations. Users can set individuals
 * {@link GetHandler} {@link PostHandler} {@link PutHandler} and {@link DeleteHandler} to customize the behaviour for
 * each individual http request.
 *
 * @param <T>
 */
public class GenericHandler<T> implements HttpHandlerDefinition {

    private static final Logger logger = LogManager.getLogger(GenericHandler.class.getName());

    private final String path;

    private final BaseContext context;

    private final Class<T> resultType;

    private final CountPerSecond tps;

    private GetHandler getHandler;

    private PostHandler<T> postHandler;

    private PutHandler<T> putHandler;

    private DeleteHandler deleteHandler;

    protected GenericHandler(@NonNull final String path, @NonNull final BaseContext context, @NonNull final Class<T> resultType) {
        this.path = Objects.requireNonNull(path);
        this.context = Objects.requireNonNull(context);
        this.resultType = Objects.requireNonNull(resultType);
        this.tps = new CountPerSecond(context.metrics(), ServerMetrics.REQUESTS_PER_SECOND);
    }

    @Override
    public void handle(@NonNull final HttpExchange exchange) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    protected List<String> contentType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void handleDelete(@NonNull final HttpExchange exchange) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    private T handlePut(@NonNull final HttpExchange exchange) {
        requireHandler(putHandler, "put");
        final String key = getIdFromExchange(exchange);
        final T body = DataTransferUtils.deserializeJsonFromExchange(exchange, getResultType());
        Preconditions.checkArgument(Objects.nonNull(key), "key is required");
        Preconditions.checkArgument(Objects.nonNull(body), "Body is required");
        return this.putHandler.apply(key, body);
    }

    @NonNull
    private T handlePost(@NonNull final HttpExchange exchange) {
        requireHandler(postHandler, "post");
        final T body = DataTransferUtils.deserializeJsonFromExchange(exchange, getResultType());
        Preconditions.checkArgument(Objects.nonNull(body), "Body is required");
        return this.postHandler.apply(body);
    }

    @NonNull
    private Object handleGet(@NonNull final HttpExchange exchange) {
        requireHandler(getHandler, "get");
        final String key = getIdFromExchange(exchange);
        return this.getHandler.apply(key, DataTransferUtils.getUrlParams(exchange));
    }

    protected void handleOptionsRequest(@NonNull final HttpExchange exchange) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public String path() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    private String getIdFromExchange(@NonNull final HttpExchange exchange) {
        final List<String> urlParts = DataTransferUtils.urlToList(exchange.getRequestURI().toString());
        final String id = urlParts.getLast();
        return !id.equalsIgnoreCase(getControllerName()) ? id : null;
    }

    @NonNull
    private Class<T> getResultType() {
        return this.resultType;
    }

    @NonNull
    private String getControllerName() {
        return DataTransferUtils.urlToList(this.path).getLast();
    }

    /**
     * Checks if the handler for the operation is set or throws {@link UnsupportedOperationException}
     *
     * @param handler   the handler to check
     * @param operation the name of the requested operation
     */
    private static void requireHandler(@Nullable final Object handler, @NonNull final String operation) {
        if (handler == null) {
            throw new UnsupportedOperationException(operation + " not supported");
        }
    }

    protected void setGetHandler(final GetHandler getHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void setPostHandler(final PostHandler<T> postHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void setPutHandler(final PutHandler<T> putHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void setDeleteHandler(final DeleteHandler deleteHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public interface PostHandler<T> extends Function<T, T> {
    }

    public interface PutHandler<T> extends BiFunction<String, T, T> {
    }

    public interface GetHandler extends BiFunction<String, Map<String, String>, Object> {
    }

    public interface DeleteHandler extends Consumer<String> {
    }
}
