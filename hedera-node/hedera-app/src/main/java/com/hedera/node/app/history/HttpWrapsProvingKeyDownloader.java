// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.history;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.Duration;

/**
 * Downloads the WRAPS proving key from an HTTP URL.
 */
public class HttpWrapsProvingKeyDownloader {

    public void download(@NonNull final String downloadUrl, @NonNull final Path targetPath) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
