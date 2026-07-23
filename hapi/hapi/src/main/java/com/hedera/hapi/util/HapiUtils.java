// SPDX-License-Identifier: Apache-2.0
package com.hedera.hapi.util;

import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.ContractID;
import com.hedera.hapi.node.base.HederaFunctionality;
import com.hedera.hapi.node.base.Key;
import com.hedera.hapi.node.base.KeyList;
import com.hedera.hapi.node.base.SemanticVersion;
import com.hedera.hapi.node.base.ServiceEndpoint;
import com.hedera.hapi.node.base.Timestamp;
import com.hedera.hapi.node.state.token.Account;
import com.hedera.hapi.node.transaction.Query;
import com.hedera.hapi.node.transaction.TransactionBody;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.time.Instant;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.Objects;
import java.util.Set;
import java.util.regex.Pattern;

/**
 * Utility class for working with the HAPI. We might move this to the HAPI project.
 */
public class HapiUtils {

    /**
     * A {@link Comparator} for {@link SemanticVersion}s that ignores
     * any semver part that cannot be parsed as an integer.
     */
    public static final Comparator<SemanticVersion> SEMANTIC_VERSION_COMPARATOR = Comparator.nullsFirst(Comparator.comparingInt(SemanticVersion::major).thenComparingInt(SemanticVersion::minor).thenComparingInt(SemanticVersion::patch).thenComparingInt(semVer -> parsedAlphaIntOrMaxValue(semVer.pre())).thenComparingInt(semVer -> parsedIntOrZero(semVer.build())));

    /**
     * A simple {@link Comparator} for {@link Timestamp}s.
     */
    public static final Comparator<Timestamp> TIMESTAMP_COMPARATOR = Comparator.comparingLong(Timestamp::seconds).thenComparingInt(Timestamp::nanos);

    private static final String ALPHA_PREFIX = "alpha.";

    private static final int ALPHA_PREFIX_LENGTH = ALPHA_PREFIX.length();

    private static final int EVM_ADDRESS_ALIAS_LENGTH = 20;

    public static final Key EMPTY_KEY_LIST = Key.newBuilder().keyList(KeyList.DEFAULT).build();

    public static final long FUNDING_ACCOUNT_EXPIRY = 33197904000L;

    /**
     * Arbitrary limit to prevent stack overflow when parsing unrealistically long versions.
     */
    private static final int MAX_VERSION_LENGTH = 100;

    /**
     * From <a href="https://semver.org/#is-there-a-suggested-regular-expression-regex-to-check-a-semver-string"></a>
     */
    // suppress the warning that the regular expression is too complicated
    @SuppressWarnings({ "java:S5843", "java:S5998" })
    public static final Pattern SEMVER_SPEC_REGEX = Pattern.compile("^(0|[1-9]\\d*)\\.(0|[1-9]\\d*)\\.(0|[1-9]\\d*)(?:-((?:0|[1-9]\\d*|\\d*[a-zA-Z-][0-9a-zA-Z-]*)" + "(?:\\." + "(?:0|[1-9]\\d*|\\d*[a-zA-Z-][0-9a-zA-Z-]*))*))?(?:\\+([0-9a-zA-Z-]+(?:\\.[0-9a-zA-Z-]+)" + "*))?$");

    /**
     * pattern to match an IPv4 address
     */
    private static final Pattern IPV4_ADDRESS_PATTERN = Pattern.compile("^((25[0-5]|(2[0-4]|1\\d|[1-9]|)\\d)\\.?\\b){4}$");

    /**
     * A {@link Comparator} for {@link AccountID}s. Sorts first by account number, then by alias.
     */
    public static final Comparator<AccountID> ACCOUNT_ID_COMPARATOR = (o1, o2) -> {
        if (o1 == o2)
            return 0;
        if (o1.hasAccountNum() && !o2.hasAccountNum())
            return -1;
        if (!o1.hasAccountNum() && o2.hasAccountNum())
            return 1;
        if (o1.hasAccountNum()) {
            return Long.compare(o1.accountNumOrThrow(), o2.accountNumOrThrow());
        } else {
            final var alias1 = o1.aliasOrElse(Bytes.EMPTY);
            final var alias2 = o2.aliasOrElse(Bytes.EMPTY);
            // FUTURE: Can replace with Bytes.compare or a built-in Bytes comparator when available
            final var diff = alias1.length() - alias2.length();
            if (diff < 0)
                return -1;
            if (diff > 0)
                return 1;
            for (long i = 0; i < alias1.length(); i++) {
                final var b1 = alias1.getByte(i);
                final var b2 = alias2.getByte(i);
                if (b1 < b2)
                    return -1;
                if (b1 > b2)
                    return 1;
            }
        }
        return 0;
    };

    /**
     * A {@link Comparator} for {@link ContractID}s. Sorts first by contract number, then by evm address.
     */
    public static final Comparator<ContractID> CONTRACT_ID_COMPARATOR = (o1, o2) -> {
        if (o1 == o2)
            return 0;
        if (o1.hasContractNum() && !o2.hasContractNum())
            return -1;
        if (!o1.hasContractNum() && o2.hasContractNum())
            return 1;
        if (o1.hasContractNum()) {
            return Long.compare(o1.contractNumOrThrow(), o2.contractNumOrThrow());
        } else {
            final var alias1 = o1.evmAddressOrElse(Bytes.EMPTY);
            final var alias2 = o2.evmAddressOrElse(Bytes.EMPTY);
            // FUTURE: Can replace with Bytes.compare or a built-in Bytes comparator when available
            final var diff = alias1.length() - alias2.length();
            if (diff < 0)
                return -1;
            if (diff > 0)
                return 1;
            for (long i = 0; i < alias1.length(); i++) {
                final var b1 = alias1.getByte(i);
                final var b2 = alias2.getByte(i);
                if (b1 < b2)
                    return -1;
                if (b1 > b2)
                    return 1;
            }
        }
        return 0;
    };

    private HapiUtils() {
    }

    public static boolean isHollow(@NonNull final Account account) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Timestamp asTimestamp(@NonNull final Instant instant) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Instant asInstant(@NonNull final Timestamp timestamp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Timestamp minus(@NonNull final Timestamp ts, final long seconds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isBefore(@NonNull final Timestamp t1, @NonNull final Timestamp t2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int countOfCryptographicKeys(@NonNull final Key key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Suppressing the warning that this field is not used
    @SuppressWarnings("java:S1068")
    private static final Set<HederaFunctionality> QUERY_FUNCTIONS = EnumSet.of(HederaFunctionality.CONSENSUS_GET_TOPIC_INFO, HederaFunctionality.GET_BY_SOLIDITY_ID, HederaFunctionality.CONTRACT_CALL_LOCAL, HederaFunctionality.CONTRACT_GET_INFO, HederaFunctionality.CONTRACT_GET_BYTECODE, HederaFunctionality.CONTRACT_GET_RECORDS, HederaFunctionality.CRYPTO_GET_ACCOUNT_BALANCE, HederaFunctionality.CRYPTO_GET_ACCOUNT_RECORDS, HederaFunctionality.CRYPTO_GET_INFO, HederaFunctionality.CRYPTO_GET_LIVE_HASH, HederaFunctionality.FILE_GET_CONTENTS, HederaFunctionality.FILE_GET_INFO, HederaFunctionality.TRANSACTION_GET_RECEIPT, HederaFunctionality.TRANSACTION_GET_RECORD, HederaFunctionality.GET_VERSION_INFO, HederaFunctionality.TOKEN_GET_INFO, HederaFunctionality.SCHEDULE_GET_INFO, HederaFunctionality.TOKEN_GET_NFT_INFO, HederaFunctionality.TOKEN_GET_NFT_INFOS, HederaFunctionality.TOKEN_GET_ACCOUNT_NFT_INFOS, HederaFunctionality.NETWORK_GET_EXECUTION_TIME, HederaFunctionality.GET_ACCOUNT_DETAILS);

    public static HederaFunctionality functionOf(final TransactionBody txn) throws UnknownHederaFunctionality {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static HederaFunctionality functionOf(final Query txn) throws UnknownHederaFunctionality {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String toString(@Nullable final SemanticVersion version) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SemanticVersion fromString(@NonNull final String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static AccountID parseAccountFromLegacy(@NonNull final String string, final long shard, final long realm) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String toString(@NonNull final AccountID id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String asReadableIp(@NonNull final Bytes ipV4Addr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String asAccountString(@NonNull final AccountID accountID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ServiceEndpoint endpointFor(@NonNull final String hostOrIp, final int port) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static int parsedAlphaIntOrMaxValue(@NonNull final String s) {
        if (s.isBlank() || !s.startsWith(ALPHA_PREFIX)) {
            return Integer.MAX_VALUE;
        } else {
            try {
                return Integer.parseInt(s.substring(ALPHA_PREFIX_LENGTH));
            } catch (NumberFormatException ignore) {
                return Integer.MAX_VALUE;
            }
        }
    }

    private static int parsedIntOrZero(@NonNull final String s) {
        if (s.isBlank() || "0".equals(s)) {
            return 0;
        } else {
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException ignore) {
                return 0;
            }
        }
    }
}
