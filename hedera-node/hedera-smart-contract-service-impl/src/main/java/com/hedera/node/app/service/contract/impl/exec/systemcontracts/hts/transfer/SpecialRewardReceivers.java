// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.systemcontracts.hts.transfer;

import static com.hedera.node.app.service.contract.impl.exec.utils.FrameUtils.recordBuilderFor;
import com.hedera.hapi.node.base.TransferList;
import com.hedera.hapi.node.token.CryptoTransferTransactionBody;
import com.hedera.hapi.node.transaction.AssessedCustomFee;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.List;
import org.hyperledger.besu.evm.frame.MessageFrame;

/**
 * Provides logic to detect account ids that need to be treated as in special
 * reward situations for mono-service fidelity.
 */
public class SpecialRewardReceivers {

    public static final SpecialRewardReceivers SPECIAL_REWARD_RECEIVERS = new SpecialRewardReceivers();

    public void addInFrame(@NonNull final MessageFrame frame, @NonNull final CryptoTransferTransactionBody body, @NonNull final List<AssessedCustomFee> assessedCustomFees) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
