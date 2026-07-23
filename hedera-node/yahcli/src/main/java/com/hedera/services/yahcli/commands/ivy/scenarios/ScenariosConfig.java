// SPDX-License-Identifier: Apache-2.0
package com.hedera.services.yahcli.commands.ivy.scenarios;

public class ScenariosConfig {

    public static final String SCENARIO_PAYER_NAME = "scenarioPayer";

    private static final long DEFAULT_SLEEP_MS_BEFORE_NEXT_NODE = 1_000L;

    private static final long FEE_TO_OFFER_IN_HBAR = 100;

    private static final long DEFAULT_INITIAL_HBARS = 25;

    private static final long DEFAULT_NODE = 3;

    long bootstrap;

    long defaultNode = DEFAULT_NODE;

    long defaultFeeInHbars = FEE_TO_OFFER_IN_HBAR;

    long defaultNodePaymentInTinybars = 100;

    long ensureScenarioPayerHbars = DEFAULT_INITIAL_HBARS;

    Long scenarioPayer;

    Long sleepMsBeforeNextNode = DEFAULT_SLEEP_MS_BEFORE_NEXT_NODE;

    Scenarios scenarios;

    public long getDefaultNode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDefaultNode(long defaultNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getBootstrap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBootstrap(long bootstrap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Scenarios getScenarios() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setScenarios(Scenarios scenarios) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Long getScenarioPayer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setScenarioPayer(Long scenarioPayer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getEnsureScenarioPayerHbars() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEnsureScenarioPayerHbars(long ensureScenarioPayerHbars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getDefaultFeeInHbars() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDefaultFeeInHbars(long defaultFeeInHbars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getDefaultNodePaymentInTinybars() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDefaultNodePaymentInTinybars(long defaultNodePaymentInTinybars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Long getSleepMsBeforeNextNode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSleepMsBeforeNextNode(Long sleepMsBeforeNextNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
