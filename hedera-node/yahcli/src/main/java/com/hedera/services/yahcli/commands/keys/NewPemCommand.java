// SPDX-License-Identifier: Apache-2.0
package com.hedera.services.yahcli.commands.keys;

import static com.hedera.services.bdd.spec.keys.deterministic.Bip0039.randomMnemonic;
import static com.hedera.services.bdd.spec.utilops.inventory.AccessoryUtils.setLogLevels;
import static com.hedera.services.yahcli.config.ConfigUtils.YAHCLI_LOGGING_CLASSES;
import com.hedera.node.app.hapi.utils.keys.Ed25519Utils;
import com.hedera.node.app.hapi.utils.keys.KeyUtils;
import com.hedera.services.bdd.spec.keys.deterministic.Bip0032;
import com.hedera.services.bdd.spec.transactions.TxnUtils;
import com.hedera.services.yahcli.config.ConfigManager;
import com.hedera.services.yahcli.config.ConfigUtils;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.concurrent.Callable;
import net.i2p.crypto.eddsa.EdDSAPrivateKey;
import org.hiero.base.utility.CommonUtils;
import picocli.CommandLine;

@CommandLine.Command(name = "gen-new", subcommands = { picocli.CommandLine.HelpCommand.class }, description = "Generates a new ED25519 key")
public class NewPemCommand implements Callable<Integer> {

    @CommandLine.ParentCommand
    private KeysCommand keysCommand;

    @CommandLine.Option(names = { "-p", "--path" }, paramLabel = "path for new PEM", defaultValue = "keys/ed25519.pem")
    private String loc;

    @CommandLine.Option(names = { "-x", "--passphrase" }, paramLabel = "passphrase for new PEM (will be randomly generated otherwise)")
    private String passphrase;

    @Override
    public Integer call() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
