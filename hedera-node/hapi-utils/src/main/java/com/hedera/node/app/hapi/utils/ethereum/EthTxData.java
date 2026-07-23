// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.utils.ethereum;

import com.esaulpaugh.headlong.rlp.RLPDecoder;
import com.esaulpaugh.headlong.rlp.RLPEncoder;
import com.esaulpaugh.headlong.rlp.RLPItem;
import com.esaulpaugh.headlong.rlp.RLPList;
import com.esaulpaugh.headlong.util.Integers;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.MoreObjects;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.HexFormat;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import org.apache.commons.codec.binary.Hex;
import org.bouncycastle.jcajce.provider.digest.Keccak;
import org.bouncycastle.util.BigIntegers;

public record EthTxData(byte[] rawTx, EthTransactionType type, byte[] chainId, long nonce, byte[] gasPrice, byte[] maxPriorityGas, byte[] maxGas, long gasLimit, byte[] to, // weibar, always positive - note that high-bit might be ON in RLP encoding: still positive
BigInteger value, byte[] callData, byte[] accessList, Object[] accessListAsRlp, // "recovery id" part of a v,r,s ECDSA signature - range 0..1
int recId, // actual `v` value, incoming, recovery id (`recId` above) (possibly) encoded with chain id
byte[] v, byte[] r, byte[] s) {

    // Enforce the parser invariant at the type level: chainId is always a byte[] (possibly empty),
    // never null. matchesChainId() and downstream callers can rely on this without re-guarding.
    public EthTxData {
        Objects.requireNonNull(chainId, "chainId");
    }

    /**
     * A "wiebar" is 10⁻¹⁸ of an hbar.  The relationship is weibar : hbar as wei : ether.  Ethereum
     * transactions come in with transfer amounts in units of weibar.  Elsewhere in Hedera we use
     * units of tinybar (10⁻⁸ of an hbar), and here is the conversion factor:
     */
    public static final BigInteger WEIBARS_IN_A_TINYBAR = BigInteger.valueOf(10_000_000_000L);

    // Copy of constants from besu-native, remove when next besu-native publishes
    static final int SECP256K1_FLAGS_TYPE_COMPRESSION = 1 << 1;

    static final int SECP256K1_FLAGS_BIT_COMPRESSION = 1 << 8;

    static final int SECP256K1_EC_COMPRESSED = (SECP256K1_FLAGS_TYPE_COMPRESSION | SECP256K1_FLAGS_BIT_COMPRESSION);

    // EIP155 note support for v = 27|28 cases in unprotected transaction cases
    static final long LEGACY_V_BYTE_SIGNATURE_0 = 27L;

    static final long LEGACY_V_BYTE_SIGNATURE_1 = 28L;

    // The specific transaction bytes that are used to deploy the Deterministic Deployer contract
    // see -  https://github.com/Arachnid/deterministic-deployment-proxy?tab=readme-ov-file#deployment-transaction
    public static final byte[] DETERMINISTIC_DEPLOYER_TRANSACTION = HexFormat.of().parseHex("f8a58085174876e800830186a08080b853604580600e600039806000f350fe7fffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffe03601600081602082378035828234f58015156039578182fd5b8082525050506014600cf31ba02222222222222222222222222222222222222222222222222222222222222222a02222222222222222222222222222222222222222222222222222222222222222");

    public static EthTxData populateEthTxData(final byte[] data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public EthTxData replaceCallData(final byte[] newCallData) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public EthTxData replaceGasLimit(final long newGasLimit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    EthTxData replaceValue(@NonNull final BigInteger replacementValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // For more information on "recovery id" see
    // https://coinsbench.com/understanding-digital-signatures-the-role-of-v-r-s-in-cryptographic-security-and-signature-b9d2b89bbc0c
    // For more information on encoding `v` see EIP-155 - https://eips.ethereum.org/EIPS/eip-155
    public byte[] encodeTx() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getAmount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BigInteger getMaxGasAsBigInteger(final long tinybarGasPrice) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long effectiveOfferedGasPriceInTinybars(final long weibarGasPrice) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long effectiveTinybarValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte[] getEthereumHash() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public enum EthTransactionType {

        LEGACY_ETHEREUM, EIP2930, EIP1559
    }

    @Override
    public boolean equals(final Object other) {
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

    public boolean hasCallData() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasToAddress() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean matchesChainId(final byte[] hederaChainId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    public EthTxData replaceTo(final byte[] newTo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    public EthTxData replaceRecId(final int newRecId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    public EthTxData replaceR(final byte[] newR) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    public EthTxData replaceS(final byte[] newS) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Encodes the transaction data into a EthTxData according to legacy RLP format.
     *
     * @return the encoded transaction data
     */
    private static EthTxData populateLegacyEthTxData(final RLPItem rlpItem, final byte[] rawTx) {
        final List<RLPItem> rlpList = rlpItem.asRLPList().elements();
        if (rlpList.size() != 9) {
            return null;
        }
        final byte[] val = rlpList.get(6).asBytes();
        final BigInteger vBI = new BigInteger(1, val);
        final byte recId = vBI.testBit(0) ? (byte) 0 : 1;
        final byte[] chainId = deriveChainId(vBI);
        return new EthTxData(rawTx, EthTransactionType.LEGACY_ETHEREUM, chainId, // nonce
        asLong(rlpList.get(0)), // gasPrice
        rlpList.get(1).asBytes(), // maxPriorityGas
        null, // maxGas
        null, // gasLimit
        asLong(rlpList.get(2)), // to
        rlpList.get(3).data(), // value
        rlpList.get(4).asBigInt(), // callData
        rlpList.get(5).data(), // accessList
        null, null, recId, val, // r
        rlpList.get(7).data(), // s
        rlpList.get(8).data());
    }

    /**
     * Encodes the transaction data into a EthTxData according to EIP 1559 RLP format.
     *
     * @return the encoded transaction data
     */
    private static EthTxData populateEip1559EthTxData(final RLPItem rlpItem, final byte[] rawTx) {
        if (!rlpItem.isList()) {
            return null;
        }
        final List<RLPItem> rlpList = rlpItem.asRLPList().elements();
        if (rlpList.size() != 12) {
            return null;
        }
        return new EthTxData(rawTx, EthTransactionType.EIP1559, // chainId
        rlpList.get(0).data(), // nonce
        asLong(rlpList.get(1)), // gasPrice
        null, // maxPriorityGas
        rlpList.get(2).data(), // maxGas
        rlpList.get(3).data(), // gasLimit
        asLong(rlpList.get(4)), // to
        rlpList.get(5).data(), // value
        rlpList.get(6).asBigInt(), // callData
        rlpList.get(7).data(), // accessList
        rlpList.get(8).data(), rlpList.get(8) != null && rlpList.get(8).isList() ? encodeRlpList(rlpList.get(8).asRLPList()) : // accessList as RLPList
        new Object[0], // recId
        asByte(rlpList.get(9)), // v
        null, // r
        rlpList.get(10).data(), // s
        rlpList.get(11).data());
    }

    /**
     * Encodes the transaction data into a EthTxData according to EIP 2930 RLP format.
     *
     * @return the encoded transaction data
     */
    private static EthTxData populateEip2390EthTxData(final RLPItem rlpItem, final byte[] rawTx) {
        if (!rlpItem.isList()) {
            return null;
        }
        final List<RLPItem> rlpList = rlpItem.asRLPList().elements();
        if (rlpList.size() != 11) {
            return null;
        }
        return new EthTxData(rawTx, EthTransactionType.EIP2930, // chainId
        rlpList.get(0).data(), // nonce
        asLong(rlpList.get(1)), // gasPrice
        rlpList.get(2).data(), // maxPriorityGas
        null, // maxGas
        null, // gasLimit
        asLong(rlpList.get(3)), // to
        rlpList.get(4).data(), // value
        rlpList.get(5).asBigInt(), // callData
        rlpList.get(6).data(), // accessList
        rlpList.get(7).data(), rlpList.get(7).isList() ? encodeRlpList(rlpList.get(7).asRLPList()) : // accessList encoded as Object
        new Object[0], // recId
        asByte(rlpList.get(8)), // v
        null, // r
        rlpList.get(9).data(), // s
        rlpList.get(10).data());
    }

    // before EIP155 the value of v in
    // (unprotected) ethereum transactions is either 27 or 28
    private static boolean isLegacyUnprotectedEtx(@NonNull final long vBI) {
        return vBI == LEGACY_V_BYTE_SIGNATURE_0 || vBI == LEGACY_V_BYTE_SIGNATURE_1;
    }

    // Derives the chain id from the legacy `v` byte per EIP-155 (https://eips.ethereum.org/EIPS/eip-155).
    // Fast path: real-world v (recId + chainId*2 + 35) fits in a signed long; primitive arithmetic avoids
    // two BigInteger allocations (subtract + shiftRight) per ethereum tx parsed. Strict `<` (vs `<=`)
    // keeps v within signed-long range, so longValueExact is provably safe — `<=` would admit values in
    // [2^63, 2^64-1] that fit unsigned-64 but overflow signed-64 and would throw ArithmeticException.
    // The else branch is a defensive fallback for oversized v in malformed RLP.
    private static byte[] deriveChainId(@NonNull final BigInteger vBI) {
        if (vBI.bitLength() < Long.SIZE) {
            final long v = vBI.longValueExact();
            if (isLegacyUnprotectedEtx(v)) {
                return new byte[0];
            }
            // after EIP155 the chain id is equal to CHAIN_ID = (v - {0,1} - 35) / 2.
            // asUnsignedByteArray avoids the leading sign byte BigInteger.toByteArray adds when the
            // top bit is set — see https://github.com/hashgraph/hedera-services/issues/15953
            return BigIntegers.asUnsignedByteArray(BigInteger.valueOf((v - 35) >> 1));
        }
        return BigIntegers.asUnsignedByteArray(vBI.subtract(BigInteger.valueOf(35)).shiftRight(1));
    }

    // `asByte` and `asLong` always return positive values by replacing out of range values with
    // `MAX_VALUE`.  (`RLPItem.asBigInt` cannot return negative values: Negative values cannot be
    // encoded in RLP.)
    private static byte asByte(@NonNull final RLPItem rlpItem) {
        final var v = rlpItem.asBigInt(false);
        if (v.compareTo(BigInteger.ZERO) < 0)
            throwOutOfRange();
        if (v.compareTo(BigInteger.valueOf(Byte.MAX_VALUE)) > 0)
            throwOutOfRange();
        return v.byteValueExact();
    }

    private static long asLong(@NonNull final RLPItem rlpItem) {
        final var v = rlpItem.asBigInt(false);
        if (v.compareTo(BigInteger.ZERO) < 0)
            throwOutOfRange();
        if (v.compareTo(BigInteger.valueOf(Long.MAX_VALUE)) > 0)
            throwOutOfRange();
        return v.longValueExact();
    }

    private static void throwOutOfRange() {
        class OutOfRangeException extends IllegalArgumentException {

            public OutOfRangeException() {
                super("EthTxData has RLPItem out of range");
            }
        }
        throw new OutOfRangeException();
    }

    private static final int MAX_ACCESS_LIST_DEPTH = 2;

    private static Object[] encodeRlpList(final RLPList rlpList) {
        return encodeRlpList(rlpList, 0);
    }

    private static Object[] encodeRlpList(final RLPList rlpList, final int depth) {
        if (depth > MAX_ACCESS_LIST_DEPTH) {
            throw new IllegalArgumentException("RLP access list nested too deeply");
        }
        return rlpList.elements().stream().map(rlpItem -> rlpItem.isList() ? encodeRlpList(rlpItem.asRLPList(), depth + 1) : rlpItem.data()).toArray();
    }
}
