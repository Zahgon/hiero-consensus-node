// SPDX-License-Identifier: Apache-2.0
package com.hedera.statevalidation;

import com.hedera.statevalidation.introspector.KvIntrospector;
import com.hedera.statevalidation.introspector.SingletonIntrospector;
import com.hedera.statevalidation.util.StateUtils;
import com.swirlds.state.State;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;
import picocli.CommandLine.ParentCommand;

@Command(name = "introspect", description = "Introspects the state.")
public class IntrospectCommand implements Runnable {

    @ParentCommand
    private StateOperatorCommand parent;

    @Option(names = { "-s", "--service-name" }, required = true, description = "Service name.")
    private String serviceName;

    @Option(names = { "-k", "--state-key" }, required = true, description = "State key.")
    private String stateKey;

    @Option(names = { "-i", "--key-info" }, description = "Key info - KeyType:<Payload as JSON>")
    private String keyInfo;

    @Override
    public void run() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
