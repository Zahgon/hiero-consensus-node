// SPDX-License-Identifier: Apache-2.0
package com.hedera.services.yahcli.commands.nodes;

import static com.hedera.services.bdd.spec.utilops.inventory.AccessoryUtils.promptForPassphrase;
import com.hedera.node.app.service.addressbook.AddressBookHelper;
import com.hedera.services.bdd.spec.utilops.inventory.AccessoryUtils;
import com.hedera.services.yahcli.Yahcli;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.Optional;
import java.util.Spliterators;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BiPredicate;
import java.util.stream.StreamSupport;
import picocli.CommandLine;
import picocli.CommandLine.ParentCommand;

@CommandLine.Command(name = "nodes", subcommands = { UpdateCommand.class, CreateCommand.class, DeleteCommand.class }, description = "Performs DAB nodes operations")
public class NodesCommand implements Callable<Integer> {

    @ParentCommand
    Yahcli yahcli;

    @Override
    public Integer call() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Yahcli getYahcli() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void validateKeyAt(@NonNull final String loc, @NonNull final Yahcli yahcli) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static byte[] validatedX509Cert(@Nullable final String certLoc, @Nullable final String pfxLoc, @Nullable final String pfxAlias, @NonNull final Yahcli yahcli) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static BiPredicate<File, String> unlockTest(@NonNull final String alias, @NonNull final Yahcli yahcli) {
        return (keyFile, password) -> unlocksPfx(keyFile, password, alias, yahcli);
    }

    private static boolean unlocksPfx(@NonNull final File file, @NonNull final String passphrase, @NonNull final String alias, @NonNull final Yahcli yahcli) {
        try {
            x509CertFromPfx(file.getAbsolutePath(), passphrase, alias, yahcli);
            return true;
        } catch (Exception ignore) {
            return false;
        }
    }

    private static byte[] x509CertFromPfx(@NonNull final String loc, @NonNull final String password, @NonNull final String certAlias, @NonNull final Yahcli yahcli) {
        final AtomicReference<byte[]> certBytes = new AtomicReference<>();
        try (final var fin = new FileInputStream(loc)) {
            final var keyStore = KeyStore.getInstance("PKCS12");
            keyStore.load(fin, password.toCharArray());
            StreamSupport.stream(Spliterators.spliteratorUnknownSize(keyStore.aliases().asIterator(), 0), false).forEach(alias -> {
                try {
                    if (keyStore.isKeyEntry(alias) && alias.equals(certAlias)) {
                        final var cert = keyStore.getCertificate(alias);
                        if (cert instanceof X509Certificate x509Cert) {
                            certBytes.set(x509Cert.getEncoded());
                        }
                    }
                } catch (KeyStoreException | CertificateEncodingException e) {
                    throw new IllegalStateException(e);
                }
            });
        } catch (Exception e) {
            throw new CommandLine.ParameterException(yahcli.getSpec().commandLine(), "Could not load a certificate from '" + loc + "'", e);
        }
        return Optional.ofNullable(certBytes.get()).orElseThrow();
    }

    private static Optional<File> passFileFor(@NonNull final File pfxFile) {
        final var absPath = pfxFile.getAbsolutePath();
        final var passFile = new File(absPath.replace(".pfx", ".pass"));
        return passFile.exists() ? Optional.of(passFile) : Optional.empty();
    }
}
