// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.util.impl.handlers;

import com.hedera.hapi.node.base.HederaFunctionality;
import com.hedera.hapi.node.base.ResponseCodeEnum;
import com.hedera.hapi.node.base.SubType;
import com.hedera.node.app.service.util.impl.records.PrngStreamBuilder;
import com.hedera.node.app.spi.fees.FeeContext;
import com.hedera.node.app.spi.fees.Fees;
import com.hedera.node.app.spi.workflows.HandleContext;
import com.hedera.node.app.spi.workflows.PreCheckException;
import com.hedera.node.app.spi.workflows.PreHandleContext;
import com.hedera.node.app.spi.workflows.PureChecksContext;
import com.hedera.node.app.spi.workflows.TransactionHandler;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.nio.ByteBuffer;
import javax.inject.Inject;
import javax.inject.Singleton;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * A {@link TransactionHandler} for handling {@link HederaFunctionality#UTIL_PRNG} transactions.
 *
 * <p>This transaction uses the n-3 running hash to generate a pseudo-random number. The n-3 running hash is updated
 * and maintained by the application, based on the record files generated based on preceding transactions. In this way,
 * the number is both essentially unpredictable and deterministic. While a given node *could* determine the n-3 running
 * hash that *will be*, after it has run the hashgraph, it will then not be able to craft and insert a transaction that
 * can take advantage of that information. So for all intents and purposes, the number is unpredictable.
 */
@Singleton
public class UtilPrngHandler implements TransactionHandler {

    private static final Logger log = LogManager.getLogger(UtilPrngHandler.class);

    private static final Bytes MISSING_N_MINUS_3_RUNNING_HASH = Bytes.wrap(new byte[48]);

    @Inject
    public UtilPrngHandler() {
        // Dagger2
    }

    @Override
    public void preHandle(@NonNull final PreHandleContext context) throws PreCheckException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void pureChecks(@NonNull final PureChecksContext context) throws PreCheckException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public Fees calculateFees(@NonNull FeeContext feeContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void handle(@NonNull final HandleContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Generate a random number from the given bytes in the given range.
     * @param pseudoRandomBytes bytes to generate random number from
     * @param range range of the random number
     * @return random number
     */
    private int randomNumFromBytes(@NonNull final Bytes pseudoRandomBytes, final int range) {
        // Use the initial 4 bytes of the random number to extract the integer value. This might be a negative number,
        // which when used with the modulus operator will result in a negative number. To avoid this, we mask off the
        // high bit to make sure we always have a positive number for the mod operator.
        final var initialBitsValue = ByteBuffer.wrap(pseudoRandomBytes.toByteArray(), 0, 4).getInt();
        return (int) mod(initialBitsValue, range);
    }

    public static long mod(long dividend, int divisor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
