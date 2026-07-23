// SPDX-License-Identifier: Apache-2.0
package com.swirlds.common.io.config;

import com.swirlds.common.config.StateCommonConfig;
import com.swirlds.config.api.ConfigData;
import com.swirlds.config.api.ConfigProperty;
import java.nio.file.Path;

/**
 * Settings for temporary files
 *
 * @param temporaryFilePath
 * 		The directory where temporary files are created.
 */
@ConfigData("temporaryFiles")
public record TemporaryFileConfig(@ConfigProperty(defaultValue = "swirlds-tmp") Path temporaryFilePath) {

    public String getTemporaryFilePath(final StateCommonConfig stateConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
