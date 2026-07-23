// SPDX-License-Identifier: Apache-2.0
package com.swirlds.component.framework.model.diagram;

import edu.umd.cs.findbugs.annotations.NonNull;

/**
 * Given a class, derive a hyperlink to the github for that class's source code (in main).
 */
public final class HyperlinkBuilder {

    public static final String PLATFORM_CORE_ROOT = "https://github.com/hashgraph/hedera-services/blob/main/" + "platform-sdk/swirlds-platform-core/src/main/java";

    public static final String PLATFORM_COMMON_ROOT = "https://github.com/hashgraph/hedera-services/blob/main/platform-sdk/swirlds-common/src/main/java";

    public static String platformCoreHyperlink(@NonNull final Class<?> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String platformCommonHyperlink(@NonNull final Class<?> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static String buildHyperlink(@NonNull final String root, @NonNull final Class<?> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
