// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.addressbook.impl.schemas;

import static com.hedera.hapi.util.HapiUtils.SEMANTIC_VERSION_COMPARATOR;
import static com.swirlds.state.lifecycle.StateMetadata.computeLabel;
import static java.util.Collections.emptyMap;
import static java.util.Objects.requireNonNull;
import static java.util.stream.Collectors.toMap;
import static org.hiero.base.utility.CommonUtils.unhex;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hedera.hapi.node.base.Key;
import com.hedera.hapi.node.base.SemanticVersion;
import com.hedera.hapi.node.base.ServiceEndpoint;
import com.hedera.hapi.node.state.addressbook.Node;
import com.hedera.hapi.node.state.common.EntityNumber;
import com.hedera.hapi.platform.state.StateKey;
import com.hedera.node.app.service.addressbook.AddressBookService;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.swirlds.state.lifecycle.Schema;
import com.swirlds.state.lifecycle.StateDefinition;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Genesis schema of the address book service.
 */
public class V053AddressBookSchema extends Schema<SemanticVersion> {

    private static final Logger log = LogManager.getLogger(V053AddressBookSchema.class);

    private static final Pattern IPV4_ADDRESS_PATTERN = Pattern.compile("^((25[0-5]|(2[0-4]|1\\d|[1-9]|)\\d)\\.?\\b){4}$");

    private static final long MAX_NODES = 100L;

    private static final SemanticVersion VERSION = SemanticVersion.newBuilder().major(0).minor(53).patch(0).build();

    public static final String NODES_KEY = "NODES";

    public static final int NODES_STATE_ID = StateKey.KeyOneOfType.ADDRESSBOOKSERVICE_I_NODES.protoOrdinal();

    public static final String NODES_STATE_LABEL = computeLabel(AddressBookService.NAME, NODES_KEY);

    public V053AddressBookSchema() {
        super(VERSION, SEMANTIC_VERSION_COMPARATOR);
    }

    @NonNull
    @Override
    public Set<StateDefinition> statesToCreate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ServiceEndpoint endpointFor(@NonNull final String host, final int port) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Map<Long, Key> parseEd25519NodeAdminKeysFrom(@NonNull final String loc) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Map<Long, Key> parseEd25519NodeAdminKeys(@NonNull final String json) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
