// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.utils;

import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.Duration;
import java.util.Objects;

public class TokenExpiryWrapper {

    private final long second;

    private AccountID autoRenewAccount;

    private Duration autoRenewPeriod;

    public TokenExpiryWrapper(final long second, final AccountID autoRenewAccount, final Duration autoRenewPeriod) {
        this.second = second;
        this.autoRenewAccount = autoRenewAccount;
        this.autoRenewPeriod = autoRenewPeriod;
    }

    public long second() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AccountID autoRenewAccount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAutoRenewAccount(final AccountID autoRenewAccount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Duration autoRenewPeriod() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(final Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
