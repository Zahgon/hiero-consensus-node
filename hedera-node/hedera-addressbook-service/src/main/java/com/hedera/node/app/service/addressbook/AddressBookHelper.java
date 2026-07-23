// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.addressbook;

import static com.hedera.hapi.node.base.ResponseCodeEnum.NOT_SUPPORTED;
import static com.hedera.node.app.spi.workflows.HandleException.validateTrue;
import static java.util.Objects.requireNonNull;
import com.hedera.node.app.spi.fees.FeeContext;
import com.hedera.node.config.data.NodesConfig;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.Objects;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.cert.jcajce.JcaX509CertificateConverter;
import org.bouncycastle.openssl.PEMParser;
import org.bouncycastle.util.io.pem.PemObject;
import org.bouncycastle.util.io.pem.PemWriter;

/**
 * Utility class that provides static methods and constants to facilitate the Address Book Services functions.
 */
public class AddressBookHelper {

    private AddressBookHelper() {
        throw new IllegalStateException("Utility class");
    }

    public static void writeCertificatePemFile(@NonNull final Path pemFile, @NonNull final byte[] x509Encoding) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeCertificatePemFile(@NonNull final byte[] x509Encoding, @NonNull final OutputStream out) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static X509Certificate readCertificatePemFile(@NonNull final Path pemFile) throws IOException, CertificateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static X509Certificate readCertificatePemFile(@NonNull final InputStream in) throws IOException, CertificateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Path loadResourceFile(String resourceFileName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void checkDABEnabled(@NonNull final FeeContext feeContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void checkRegisteredNodesEnabled(@NonNull final FeeContext feeContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
