// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.utils;

import com.google.common.annotations.VisibleForTesting;
import com.google.protobuf.ByteOutput;
import com.google.protobuf.ByteString;
import com.google.protobuf.UnsafeByteOperations;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.function.Function;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Protobuf related utilities shared by client and server.
 */
public final class ByteStringUtils {

    private static final Logger log = LogManager.getLogger(ByteStringUtils.class);

    public static ByteString wrapUnsafely(@NonNull final byte[] bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte[] unwrapUnsafelyIfPossible(@NonNull final ByteString byteString) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static byte[] internalUnwrap(final ByteString byteString, final UnsafeByteOutput byteOutput) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static class UnsafeByteOutput extends ByteOutput {

        // Size of the object header plus a compressed object reference to bytes field
        static final short SIZE = 12 + 4;

        static final Function<String, Class<?>> CLASS_BY_NAME = name -> {
            try {
                return Class.forName(name);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException(e);
            }
        };

        private static final String SUPPORTED_NAME = ByteString.class.getName() + "$LiteralByteString";

        private static final Class<?> SUPPORTED_CLASS = CLASS_BY_NAME.apply(SUPPORTED_NAME);

        private byte[] bytes;

        @Override
        public void write(final byte value) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void write(final byte[] bytes, final int offset, final int length) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void write(final ByteBuffer value) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void writeLazy(final byte[] bytes, final int offset, final int length) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void writeLazy(final ByteBuffer value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @VisibleForTesting
        byte[] getBytes() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @VisibleForTesting
        static boolean supports(final ByteString byteString) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private ByteStringUtils() {
        throw new UnsupportedOperationException("Utility Class");
    }
}
