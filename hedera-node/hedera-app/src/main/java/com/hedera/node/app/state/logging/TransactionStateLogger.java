// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.state.logging;

import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.FileID;
import com.hedera.hapi.node.base.ScheduleID;
import com.hedera.hapi.node.base.TokenID;
import com.hedera.hapi.node.base.TopicID;
import com.hedera.hapi.node.base.TransactionID;
import com.hedera.hapi.node.transaction.TransactionBody;
import com.hedera.hapi.node.transaction.TransactionRecord;
import com.hedera.node.app.spi.info.NodeInfo;
import com.hedera.node.app.workflows.prehandle.PreHandleResult;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.time.Instant;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.consensus.model.event.ConsensusEvent;
import org.hiero.consensus.model.hashgraph.Round;

/**
 * A logger for state changes. This records a separate log file for all input state read and output state changes from
 * each transaction. This makes it easy to trace what happened if an ISS happens.
 *
 * <p>All methods are called on the handle transaction thread or check they are on handle transaction thread before
 * doing any work. Therefore state does not need to be thread safe.</p>
 */
public final class TransactionStateLogger {

    /**
     * The logger we are using for Transaction State log
     */
    private static final Logger logger = LogManager.getLogger(TransactionStateLogger.class);

    public static void logStartRound(final Round round) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void logStartEvent(final ConsensusEvent event, @Nullable final NodeInfo creator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void logStartUserTransaction(@NonNull final Instant consensusTimestamp, @Nullable final TransactionBody txBody, @NonNull final AccountID payer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void logStartUserTransactionPreHandleResultP2(@NonNull PreHandleResult preHandleResult) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void logStartUserTransactionPreHandleResultP3(@NonNull PreHandleResult preHandleResult) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void logEndTransactionRecord(@NonNull final TransactionID txID, @NonNull final TransactionRecord transactionRecord) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // =========== Formatting Methods =========================================================================
    /**
     * Format entity id keys in form 0.0.123 rather than default toString() long form.
     *
     * @param key The key to format
     * @return The formatted key
     * @param <K> The type of the key
     */
    private static <K> String formatKey(@Nullable final K key) {
        if (key == null) {
            return "null";
        } else if (key instanceof AccountID accountID) {
            return accountID.shardNum() + "." + accountID.realmNum() + '.' + accountID.accountNum();
        } else if (key instanceof FileID fileID) {
            return fileID.shardNum() + "." + fileID.realmNum() + '.' + fileID.fileNum();
        } else if (key instanceof TokenID tokenID) {
            return tokenID.shardNum() + "." + tokenID.realmNum() + '.' + tokenID.tokenNum();
        } else if (key instanceof TopicID topicID) {
            return topicID.shardNum() + "." + topicID.realmNum() + '.' + topicID.topicNum();
        } else if (key instanceof ScheduleID scheduleID) {
            return scheduleID.shardNum() + "." + scheduleID.realmNum() + '.' + scheduleID.scheduleNum();
        }
        return key.toString();
    }

    /**
     * Nicer formatting for transaction IDs.
     *
     * @param transactionID The transaction ID to format
     * @return The formatted transaction ID
     */
    private static String formatTransactionId(@Nullable final TransactionID transactionID) {
        if (transactionID == null || transactionID.transactionValidStart() == null) {
            return "null";
        }
        return "TransactionID[transactionValidStart=" + Instant.ofEpochSecond(transactionID.transactionValidStart().seconds(), transactionID.transactionValidStart().nanos()) + ", accountID=" + formatKey(transactionID.accountID()) + ", scheduled=" + transactionID.scheduled() + ", nonce=" + transactionID.nonce() + "]";
    }
}
