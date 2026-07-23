// SPDX-License-Identifier: Apache-2.0
package com.hedera.services.yahcli.output;

import com.hedera.services.bdd.spec.queries.QueryUtils;
import com.hedera.services.yahcli.config.ConfigManager;
import com.hedera.services.yahcli.suites.Utils;
import com.hederahashgraph.api.proto.java.FileID;
import com.hederahashgraph.api.proto.java.Response;
import com.hederahashgraph.api.proto.java.ResponseCodeEnum;

public enum StdoutYahcliOutput implements YahcliOutput {

    STDOUT_YAHCLI_OUTPUT;

    @Override
    public void warn(String notice) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void info(String notice) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void printGlobalInfo(ConfigManager config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void appendBeginning(FileID target) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void appendEnding(final ResponseCodeEnum resolvedStatus, final int appendsRemaining) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void uploadBeginning(FileID target) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void uploadEnding(ResponseCodeEnum resolvedStatus) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void downloadBeginning(FileID target) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void downloadEnding(Response response) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
