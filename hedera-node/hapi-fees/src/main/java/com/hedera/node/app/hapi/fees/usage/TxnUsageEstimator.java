// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.fees.usage;

import static com.hedera.node.app.hapi.utils.fee.FeeBuilder.HRS_DIVISOR;
import com.hederahashgraph.api.proto.java.FeeData;
import com.hederahashgraph.api.proto.java.SubType;
import com.hederahashgraph.api.proto.java.TransactionBody;

public class TxnUsageEstimator {

    private final SigUsage sigUsage;

    private final TransactionBody txn;

    private final EstimatorUtils utils;

    private long bpt;

    private long vpt;

    private long rbs;

    private long sbs;

    private long gas;

    private long tv;

    private long networkRbs;

    public TxnUsageEstimator(SigUsage sigUsage, TransactionBody txn, EstimatorUtils utils) {
        this.txn = txn;
        this.utils = utils;
        this.sigUsage = sigUsage;
    }

    public FeeData get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FeeData get(SubType subType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void customize(UsageEstimate usage) {
        var baseUsage = usage.base();
        baseUsage.setBpt(baseUsage.getBpt() + bpt).setVpt(baseUsage.getVpt() + vpt).setGas(baseUsage.getGas() + gas).setTv(baseUsage.getTv() + tv);
        usage.addRbs(rbs);
        usage.addSbs(sbs);
        this.networkRbs += utils.baseNetworkRbs();
    }

    public TxnUsageEstimator addBpt(long bpt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TxnUsageEstimator addVpt(long vpt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TxnUsageEstimator addRbs(long rbs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TxnUsageEstimator addSbs(long sbs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TxnUsageEstimator addGas(long gas) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TxnUsageEstimator addTv(long tv) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TxnUsageEstimator addNetworkRbs(long networkRbs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SigUsage getSigUsage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
