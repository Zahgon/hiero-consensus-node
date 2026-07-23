// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.systemcontracts;

import static com.hedera.hapi.node.base.HederaFunctionality.UTIL_PRNG;
import static com.hedera.node.app.hapi.utils.CommonPbjConverters.toPbj;
import static com.hedera.node.app.hapi.utils.ValidationUtils.validateTrue;
import static com.hedera.node.app.service.contract.impl.exec.utils.FrameUtils.systemContractGasCalculatorOf;
import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.numberOfLongZero;
import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.tuweniToPbjBytes;
import static com.hedera.node.app.service.contract.impl.utils.SystemContractUtils.successResultOfZeroValueTraceable;
import static com.hedera.node.app.service.contract.impl.utils.SystemContractUtils.txSuccessResultOfZeroValueTraceable;
import static com.hederahashgraph.api.proto.java.ResponseCodeEnum.FAIL_INVALID;
import static com.hederahashgraph.api.proto.java.ResponseCodeEnum.INVALID_TRANSACTION_BODY;
import static java.util.Objects.requireNonNull;
import static org.hyperledger.besu.evm.frame.ExceptionalHaltReason.INVALID_OPERATION;
import com.hedera.hapi.node.base.ContractID;
import com.hedera.hapi.node.contract.ContractFunctionResult;
import com.hedera.hapi.node.contract.EvmTransactionResult;
import com.hedera.hapi.node.contract.InternalCallContext;
import com.hedera.hapi.node.transaction.TransactionBody;
import com.hedera.hapi.node.util.UtilPrngTransactionBody;
import com.hedera.node.app.hapi.utils.InvalidTransactionException;
import com.hedera.node.app.service.contract.impl.exec.gas.DispatchType;
import com.hedera.node.app.service.contract.impl.exec.scope.VerificationStrategy.Decision;
import com.hedera.node.app.service.contract.impl.records.ContractCallStreamBuilder;
import com.hedera.node.app.service.contract.impl.state.AbstractProxyEvmAccount;
import com.hedera.node.app.service.contract.impl.state.ProxyWorldUpdater;
import com.hederahashgraph.api.proto.java.ResponseCodeEnum;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Optional;
import javax.inject.Inject;
import javax.inject.Singleton;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.tuweni.bytes.Bytes;
import org.hyperledger.besu.datatypes.Address;
import org.hyperledger.besu.evm.frame.MessageFrame;
import org.hyperledger.besu.evm.gascalculator.GasCalculator;
import org.hyperledger.besu.evm.precompile.PrecompiledContract;

/**
 * System contract to generate random numbers. This will generate 256-bit pseudorandom number when
 * no range is provided using n-3 record's running hash. If 32-bit integer "range" and 256-bit
 * "seed" is provided returns a pseudorandom 32-bit integer X belonging to [0, range).
 */
@Singleton
public class PrngSystemContract extends AbstractFullContract implements HederaSystemContract {

    private static final Logger log = LogManager.getLogger(PrngSystemContract.class);

    private static final String PRECOMPILE_NAME = "PRNG";

    // random256BitGenerator(uint256)
    static final int PSEUDORANDOM_SEED_GENERATOR_SELECTOR = 0xd83bf9a1;

    public static final String PRNG_PRECOMPILE_ADDRESS = "0x169";

    // The system contract ID always uses shard 0 and realm 0 so we cannot use ConversionUtils methods for this
    public static final ContractID PRNG_CONTRACT_ID = ContractID.newBuilder().contractNum(numberOfLongZero(Address.fromHexString(PRNG_PRECOMPILE_ADDRESS))).build();

    private long gasRequirement;

    @Inject
    public PrngSystemContract(@NonNull final GasCalculator gasCalculator) {
        super(PRECOMPILE_NAME, gasCalculator);
    }

    @Override
    public FullResult computeFully(@NonNull ContractID contractID, @NonNull final Bytes input, @NonNull final MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void createSuccessfulRecord(@NonNull MessageFrame frame, @NonNull final Bytes randomNum, @NonNull final ContractID contractID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void createFailedRecord(@NonNull MessageFrame frame, @NonNull final ResponseCodeEnum responseCode, @NonNull final ContractID contractID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private TransactionBody synthBody() {
        return TransactionBody.newBuilder().utilPrng(UtilPrngTransactionBody.DEFAULT).build();
    }

    Bytes generatePseudoRandomData(@NonNull final Bytes input, @NonNull final MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Bytes random256BitGenerator(final MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    long calculateGas(@NonNull final MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
