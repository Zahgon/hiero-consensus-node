// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.base.example.store;

import com.swirlds.platform.base.example.store.domain.Item;
import com.swirlds.platform.base.example.store.service.ItemService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class InitialData {

    private static final Logger logger = LogManager.getLogger(InitialData.class);

    private InitialData() {
    }

    public static void populate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
