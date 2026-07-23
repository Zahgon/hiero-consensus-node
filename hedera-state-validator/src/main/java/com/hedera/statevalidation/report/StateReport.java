// SPDX-License-Identifier: Apache-2.0
package com.hedera.statevalidation.report;

import static com.hedera.statevalidation.util.ConfigUtils.NODE_NAME;

/**
 * Represents a comprehensive report for a node, containing details about different storage types and their respective analyses.
 */
public class StateReport {

    private String nodeName = NODE_NAME;

    private StorageReport pathToKeyValueReport;

    private StorageReport keyToPathReport;

    private StorageReport pathToHashReport;

    public String getNodeName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNodeName(final String nodeName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StorageReport pathToKeyValueReport() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPathToKeyValueReport(final StorageReport pathToKeyValueReport) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StorageReport keyToPathReport() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setKeyToPathReport(final StorageReport keyToPathReport) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StorageReport pathToHashReport() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPathToHashReport(final StorageReport pathToHashReport) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
