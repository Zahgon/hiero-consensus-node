// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.base.example.server;

import com.sun.net.httpserver.HttpContext;
import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.spi.HttpServerProvider;
import com.swirlds.platform.base.example.ext.BaseContext;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.util.Arrays;
import java.util.Set;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Http Server manager utils
 */
public class Server {

    private static final Logger logger = LogManager.getLogger(Server.class);

    private Server() {
    }

    public static void start(@NonNull final BaseContext context, @NonNull final HttpHandlerRegistry... registries) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
