// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.token.impl.handlers.staking;

import static com.hedera.hapi.node.state.token.Account.StakedIdOneOfType.STAKED_ACCOUNT_ID;
import static com.hedera.hapi.node.state.token.Account.StakedIdOneOfType.STAKED_NODE_ID;
import static com.hedera.hapi.node.state.token.Account.StakedIdOneOfType.UNSET;
import com.hedera.hapi.node.state.token.Account;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;

/**
 * Represents an account's previous and current types of staking election.
 * NODE_TO_NODE can mean same or different node. It doesn't denote if stakedNodeId has changed or not.
 * Similarly, ACCOUNT_TO_ACCOUNT can mean same or different account. It doesn't denote if stakedAccountId has
 * changed or not.
 * ABSENT_TO_ABSENT also means that the account was never staked before and not staked now.
 */
public enum StakeIdChangeType {

    /**
     * If the account was not staked to a node and now is staked to a node.
     */
    /* ---  Cases ending with staking to a node */
    FROM_ABSENT_TO_NODE {

        @Override
        boolean awardsToNode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    /**
     * If the account was staked to an account and now is staked to a node.
     */
    FROM_ACCOUNT_TO_NODE {

        @Override
        boolean withdrawsFromAccount() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        boolean awardsToNode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    /**
     * If the account was staked to a node and now is staked to a different node or same node.
     */
    FROM_NODE_TO_NODE {

        @Override
        boolean withdrawsFromNode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        boolean awardsToNode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    /* --- Cases ending with staking to an account */
    /**
     * If the account was not staked and now is staked to an account.
     */
    FROM_ABSENT_TO_ACCOUNT {

        @Override
        boolean awardsToAccount() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    /**
     * If the account was staked to a node and now is staked to an account.
     */
    FROM_NODE_TO_ACCOUNT {

        @Override
        boolean withdrawsFromNode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        boolean awardsToAccount() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    /**
     * If the account was staked to an account and now is staked to another account.
     */
    FROM_ACCOUNT_TO_ACCOUNT {

        @Override
        boolean withdrawsFromAccount() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        boolean awardsToAccount() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    /* --- Cases ending with absent staking */
    /**
     * If the account was not staked and now is not staked.
     */
    FROM_ABSENT_TO_ABSENT,
    /**
     * If the account was staked to an account and now is not staked.
     */
    FROM_ACCOUNT_TO_ABSENT {

        @Override
        boolean withdrawsFromAccount() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    /**
     * If the account was staked to a node and now is not staked.
     */
    FROM_NODE_TO_ABSENT {

        @Override
        boolean withdrawsFromNode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ;

    public static StakeIdChangeType forCase(@Nullable final Account currentAccount, @NonNull final Account modifiedAccount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the current stakedId case for the given account.
     * A temporary measure until PBJ supports setting UNSET values for OneOfTypes.
     * When we use sentinel value to reset the stakedAccountId or stakedNodeId,
     * we currently don't get UnSET for stakedId().kind() and this causes issues when determining the case.
     * This method will be removed once PBJ supports setting UNSET values for OneOfTypes(https://github.com/hashgraph/pbj/issues/160).
     * @param account the account to check
     * @return the current stakedId case for the given account
     */
    private static Account.StakedIdOneOfType getCurrentStakedIdCase(final Account account) {
        final var kind = account.stakedId().kind();
        if (kind.equals(STAKED_NODE_ID)) {
            return account.stakedNodeIdOrElse(-1L) == -1L ? UNSET : STAKED_NODE_ID;
        } else if (kind.equals(STAKED_ACCOUNT_ID)) {
            return account.stakedAccountId() == null ? UNSET : STAKED_ACCOUNT_ID;
        } else {
            return UNSET;
        }
    }

    boolean withdrawsFromNode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean withdrawsFromAccount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean awardsToNode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean awardsToAccount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
