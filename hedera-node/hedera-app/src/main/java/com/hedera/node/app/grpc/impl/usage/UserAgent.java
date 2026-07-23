// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.grpc.impl.usage;

import static java.util.Objects.requireNonNull;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.regex.Pattern;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Record that represents a user-agent.
 *
 * @param agentType the type of user-agent
 * @param version the version of the user-agent used
 */
public record UserAgent(@NonNull UserAgentType agentType, @NonNull String version) {

    // Simple SemVer regex, taken from https://ihateregex.io/expr/semver/
    private static final Pattern VERSION_REGEX = Pattern.compile("^(0|[1-9]\\d*)\\.(0|[1-9]\\d*)\\.(0|[1-9]\\d*)(?:-((?:0|[1-9]\\d*|\\d*[a-zA-Z-][0-9a-zA-Z-]*)(?:\\.(?:0|[1-9]\\d*|\\d*[a-zA-Z-][0-9a-zA-Z-]*))*))?(?:\\+([0-9a-zA-Z-]+(?:\\.[0-9a-zA-Z-]+)*))?$");

    private static final String UNKNOWN_STR = "Unknown";

    static final UserAgent UNKNOWN = new UserAgent(UserAgentType.UNKNOWN, UNKNOWN_STR);

    static final UserAgent UNSPECIFIED = new UserAgent(UserAgentType.UNSPECIFIED, UNKNOWN_STR);

    private static final Logger logger = LogManager.getLogger(UserAgent.class);

    public UserAgent {
        requireNonNull(agentType, "agentType is required");
        requireNonNull(version, "version is required");
    }

    @NonNull
    public static UserAgent from(@Nullable final String userAgentStr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
