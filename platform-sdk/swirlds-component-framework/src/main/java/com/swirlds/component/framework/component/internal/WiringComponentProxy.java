// SPDX-License-Identifier: Apache-2.0
package com.swirlds.component.framework.component.internal;

import com.swirlds.component.framework.component.ComponentWiring;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Objects;

/**
 * This dynamic proxy is used by the {@link ComponentWiring} to capture the most
 * recently invoked method.
 */
public class WiringComponentProxy<T> implements InvocationHandler {

    private final T proxyComponent;

    private Method mostRecentlyInvokedMethod = null;

    /**
     * Create a new WiringComponentProxy for the given component class.
     * @param clazz the class of the component being wired
     */
    @SuppressWarnings("unchecked")
    public WiringComponentProxy(@NonNull final Class<T> clazz) {
        proxyComponent = (T) Proxy.newProxyInstance(clazz.getClassLoader(), new Class[] { clazz }, this);
    }

    public T getProxyComponent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object invoke(@NonNull final Object proxy, @NonNull final Method method, @NonNull final Object[] args) throws Throwable {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Method getMostRecentlyInvokedMethod() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
