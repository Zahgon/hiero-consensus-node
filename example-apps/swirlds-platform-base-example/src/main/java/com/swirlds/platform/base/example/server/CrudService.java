// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.base.example.server;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.List;
import java.util.Map;

/**
 * A service that supports crud operations for {@code <T>}
 * Unless overridden, all operations throw {@link UnsupportedOperationException}
 * @param <T>
 */
public abstract class CrudService<T> {

    private final Class<T> resultType;

    public CrudService(@NonNull final Class<T> resultType) {
        this.resultType = resultType;
    }

    public void delete(@NonNull final String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public T update(@NonNull final String key, @NonNull final T body) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public T create(@NonNull final T body) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public T retrieve(@NonNull final String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public List<T> retrieveAll(@NonNull Map<String, String> params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Class<T> getResultType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
