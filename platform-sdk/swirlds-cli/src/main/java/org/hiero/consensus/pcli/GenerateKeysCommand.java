// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.pcli;

import static org.hiero.consensus.crypto.KeysAndCertsGenerator.generateKeysAndCerts;
import com.swirlds.platform.crypto.EnhancedKeyStoreLoader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.KeyStoreException;
import java.security.cert.CertificateEncodingException;
import java.util.List;
import java.util.concurrent.ExecutionException;
import org.hiero.base.utility.CommonUtils;
import org.hiero.consensus.model.node.NodeId;
import org.hiero.consensus.node.NodeUtilities;
import picocli.CommandLine;
import picocli.CommandLine.Parameters;

@CommandLine.Command(name = "generate-keys", mixinStandardHelpOptions = true, description = "Generates Node's X.509 certificate and private keys.")
@SubcommandOf(Pcli.class)
public class GenerateKeysCommand extends AbstractCommand {

    private Path sigCertPath;

    @Parameters
    private List<Integer> ids;

    /**
     * The path to state to edit
     */
    @CommandLine.Option(names = { "-p", "--path" }, description = "Path to place the keys")
    private void setSigCertPath(final Path sigCertPath) {
        this.sigCertPath = pathMustExist(sigCertPath.toAbsolutePath());
    }

    @Override
    public Integer call() throws KeyStoreException, ExecutionException, InterruptedException, IOException, CertificateEncodingException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
