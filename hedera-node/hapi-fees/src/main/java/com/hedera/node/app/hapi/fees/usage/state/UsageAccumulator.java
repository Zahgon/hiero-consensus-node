// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.fees.usage.state;

import static com.hedera.node.app.hapi.fees.usage.SingletonEstimatorUtils.ESTIMATOR_UTILS;
import static com.hedera.node.app.hapi.utils.fee.FeeBuilder.BASIC_ACCOUNT_AMT_SIZE;
import static com.hedera.node.app.hapi.utils.fee.FeeBuilder.BASIC_RECEIPT_SIZE;
import static com.hedera.node.app.hapi.utils.fee.FeeBuilder.BASIC_TX_BODY_SIZE;
import static com.hedera.node.app.hapi.utils.fee.FeeBuilder.BASIC_TX_RECORD_SIZE;
import static com.hedera.node.app.hapi.utils.fee.FeeBuilder.HRS_DIVISOR;
import static com.hedera.node.app.hapi.utils.fee.FeeBuilder.INT_SIZE;
import static com.hedera.node.app.hapi.utils.fee.FeeBuilder.RECEIPT_STORAGE_TIME_SEC;
import com.google.common.base.MoreObjects;
import com.hedera.node.app.hapi.fees.pricing.ResourceProvider;
import com.hedera.node.app.hapi.fees.pricing.UsableResource;
import com.hedera.node.app.hapi.fees.usage.BaseTransactionMeta;
import com.hedera.node.app.hapi.fees.usage.SigUsage;
import com.hederahashgraph.api.proto.java.FeeData;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;

/**
 * Accumulates an estimate of the resources used by a HAPI operation.
 *
 * <p>Resources are consumed by three service providers,
 *
 * <ol>
 *   <li>The network when providing gossip, consensus, and short-term storage of receipts.
 *   <li>The node when communicating with the client, performing prechecks, and submitting to the
 *       network.
 *   <li>The network when performing the logical service itself.
 * </ol>
 *
 * The key fact is that the estimated resource usage for all three service providers is a pure
 * function of the <b>same</b> base usage estimates, for eight types of resources:
 *
 * <ol>
 *   <li>Network capacity needed to submit an operation to the network. Units are {@code bpt}
 *       (“bytes per transaction”).
 *   <li>Network capacity needed to return information from memory in response to an operation.
 *       Units are {@code bpr} (“bytes per response).
 *   <li>Network capacity needed to return information from disk in response to an operation. Units
 *       are {@code sbpr} (“storage bytes per response”).
 *   <li>RAM needed to persist an operation’s effects on consensus state, for as long as such
 *       effects are visible. Units are {@code rbh} (“RAM byte-hours”).
 *   <li>Disk space needed to persist the operation’s effect on consensus state, for as long as such
 *       effects are visible. Units are {@code sbh} (“storage byte-hours”).
 *   <li>Computation needed to verify a Ed25519 cryptographic signature. Units are {@code vpt}
 *       (“verifications per transaction”).
 *   <li>Transferred value, in tinybars. Units are {@code tv} (“tinybar value”).
 *   <li>Computation needed for incremental execution of a Solidity smart contract. Units are {@code
 *       gas}.
 * </ol>
 */
public class UsageAccumulator {

    private static final long LONG_BASIC_TX_BODY_SIZE = BASIC_TX_BODY_SIZE;

    /* Captures how much signature verification work was done exclusively by the submitting node. */
    private long numPayerKeys;

    private long bpt;

    private long bpr;

    private long sbpr;

    private long vpt;

    private long gas;

    /* For storage resources, we use a finer-grained estimate in
     * units of seconds rather than hours, since expiration times
     * are given in seconds since the (consensus) epoch. */
    private long rbs;

    private long sbs;

    private long networkRbs;

    private long tv;

    public static UsageAccumulator fromGrpc(final FeeData usage) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void resetForTransaction(final BaseTransactionMeta baseMeta, final SigUsage sigUsage) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void reset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /* Resource accumulator methods */
    public void addBpt(final long amount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addBpr(final long amount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addSbpr(final long amount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addVpt(final long amount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addGas(final long amount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addRbs(final long amount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addSbs(final long amount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addNetworkRbs(final long amount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /* Provider-scoped usage estimates (pure functions of the total resource usage) */
    /* -- NETWORK & NODE -- */
    public long getUniversalBpt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /* -- NETWORK -- */
    public long getNetworkVpt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getNetworkRbh() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /* -- NODE -- */
    public long getNodeBpr() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getNodeSbpr() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getNodeVpt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /* -- SERVICE -- */
    public long getServiceRbh() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getServiceSbh() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getServiceGas() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getServiceTv() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long get(final ResourceProvider provider, final UsableResource resource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /* Helpers for test coverage */
    long getBpt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    long getBpr() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    long getSbpr() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    long getVpt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    long getRbs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    long getSbs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    long getNetworkRbs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    long getNumPayerKeys() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNumPayerKeys(final long numPayerKeys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(final Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void setUniversalBpt(final long bpt) {
        this.bpt = bpt;
    }

    private void setBpr(final long bpr) {
        this.bpr = bpr;
    }

    private void setSbpr(final long sbpr) {
        this.sbpr = sbpr;
    }

    private void setVpt(final long vpt) {
        this.vpt = vpt;
    }

    private void setRbs(final long rbs) {
        this.rbs = rbs;
    }

    private void setSbs(final long sbs) {
        this.sbs = sbs;
    }

    private void setTv(final long tv) {
        this.tv = tv;
    }

    private void setNetworkRbs(final long networkRbs) {
        this.networkRbs = networkRbs;
    }
}
