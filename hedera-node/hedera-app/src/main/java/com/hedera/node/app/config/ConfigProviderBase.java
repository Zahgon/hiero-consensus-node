// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.config;

import static java.util.Objects.requireNonNull;
import com.hedera.node.config.ConfigProvider;
import com.swirlds.base.utility.FileSystemUtils;
import com.swirlds.config.api.ConfigurationBuilder;
import com.swirlds.config.extensions.sources.PropertyFileConfigSource;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Optional;
import java.util.function.ObjIntConsumer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * A convenient base class for implementing configuration providers. Not intended to be used outside of this package.
 */
public abstract class ConfigProviderBase implements ConfigProvider {

    /**
     * Name of an environment variable that can be used to override the default path to the genesis.properties file (see
     * {@link #GENESIS_PROPERTIES_DEFAULT_PATH}).
     */
    public static final String GENESIS_PROPERTIES_PATH_ENV = "HEDERA_GENESIS_PROPERTIES_PATH";

    /**
     * Name of an environment variable that can be used to override the default path to the application.properties file
     * (see {@link #APPLICATION_PROPERTIES_DEFAULT_PATH}).
     */
    public static final String APPLICATION_PROPERTIES_PATH_ENV = "HEDERA_APP_PROPERTIES_PATH";

    /**
     * Default path to the genesis.properties file.
     */
    public static final String GENESIS_PROPERTIES_DEFAULT_PATH = "data/config/genesis.properties";

    /**
     * Default path to the application.properties file.
     */
    public static final String APPLICATION_PROPERTIES_DEFAULT_PATH = "data/config/application.properties";

    private static final Logger logger = LogManager.getLogger(ConfigProviderBase.class);

    /**
     * Default path to the semantic-version.properties file.
     */
    protected static final String SEMANTIC_VERSION_PROPERTIES_DEFAULT_PATH = "semantic-version.properties";

    protected void addFileSource(@NonNull final ConfigurationBuilder builder, @NonNull final String envName, @NonNull final String defaultPath, final int priority) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
