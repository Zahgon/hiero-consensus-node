// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.token;

import static com.hedera.node.app.hapi.utils.keys.KeyUtils.isValid;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.Key;
import com.hedera.hapi.node.base.ResponseCodeEnum;
import com.hedera.hapi.node.state.token.Account;
import com.hedera.node.app.hapi.utils.EthSigsUtils;
import com.hedera.node.app.spi.workflows.HandleException;
import com.hedera.node.app.spi.workflows.PreCheckException;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.HexFormat;

/**
 * A collection of static utility methods for working with aliases on {@link Account}s.
 */
public final class AliasUtils {

    /**
     * The first 12 bytes of an "entity num alias". See {@link #isEntityNumAlias(Bytes)}.
     */
    private static final byte[] ENTITY_NUM_ALIAS_PREFIX = new byte[12];

    /**
     * All EVM addresses are 20 bytes long, and key-encoded keys are not.
     */
    private static final int EVM_ADDRESS_SIZE = 20;

    /**
     * All valid ECDSA protobuf encoded keys have this prefix.
     */
    private static final Bytes ECDSA_KEY_ALIAS_PREFIX = Bytes.wrap(HexFormat.of().parseHex("3a21"));

    /**
     * All valid ECDSA protobuf encoded keys are 33 bytes long.
     */
    private static final int ECDSA_SECP256K1_ALIAS_SIZE = 33;

    /**
     * All valid ED25519 protobuf encoded keys are 32 bytes long.
     */
    private static final int ED25519_ALIAS_SIZE = 32;

    private AliasUtils() {
        throw new UnsupportedOperationException("Utility Class");
    }

    public static boolean isOfEvmAddressSize(@NonNull final Bytes alias) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public static Bytes extractEvmAddress(@NonNull final Bytes alias) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public static Bytes extractEvmAddress(@Nullable final Key key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isEntityNumAlias(final Bytes alias) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isKeyAlias(@NonNull final Bytes alias) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static Bytes recoverAddressFromPubKey(@NonNull final Bytes alias) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isSerializedProtoKey(@NonNull final Bytes alias) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Long extractIdFromAddressAlias(final Bytes addressAlias) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isAlias(@NonNull final AccountID idOrAlias) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static Key asKeyFromAlias(@NonNull final Bytes alias) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static Key asKeyFromAliasPreCheck(@NonNull final Bytes alias) throws PreCheckException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public static Key asKeyFromAliasOrElse(@NonNull final Bytes alias, @Nullable final Key def) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isAliasSizeGreaterThanEvmAddress(@NonNull final Bytes alias) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
