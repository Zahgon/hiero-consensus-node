// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.records.impl.producers.formats.v6;

import com.hedera.hapi.node.base.SemanticVersion;
import com.hedera.hapi.streams.HashAlgorithm;
import com.hedera.hapi.streams.HashObject;
import com.hedera.hapi.streams.SignatureFile;
import com.hedera.hapi.streams.SignatureObject;
import com.hedera.hapi.streams.SignatureType;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.hedera.pbj.runtime.io.stream.WritableStreamingData;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.base.crypto.DigestType;
import org.hiero.base.crypto.HashingOutputStream;
import org.hiero.base.crypto.Signer;
import org.hiero.base.io.streams.SerializableDataOutputStream;

/**
 * Simple stateless class with static methods to write signature files. It cleanly separates out the code for generating
 * signature files.
 */
final class SignatureWriterV6 {

    /**
     * Logger to use
     */
    private static final Logger logger = LogManager.getLogger(SignatureWriterV6.class);

    /**
     * The suffix added to RECORD_EXTENSION for the record signature files
     */
    private static final String RECORD_SIG_EXTENSION_SUFFIX = "_sig";

    private SignatureWriterV6() {
        // prohibit instantiation
    }

    static void writeSignatureFile(@NonNull final Path recordFilePath, @NonNull Bytes recordFileHash, @NonNull final Signer signer, final boolean writeMetadataSignature, final int recordFileVersion, final SemanticVersion hapiProtoVersion, final long blockNumber, @NonNull final Bytes startRunningHash, @NonNull final Bytes endRunningHash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Given a hash produce the HAPI signature object for that hash
     *
     * @param signer The signer to use
     * @param hash The hash to sign
     * @return Signature object
     */
    private static SignatureObject generateSignatureObject(@NonNull final Signer signer, @NonNull final Bytes hash) {
        final Bytes signature = signer.sign(hash.toByteArray()).getBytes();
        return SignatureObject.newBuilder().type(SignatureType.SHA_384_WITH_RSA).length((int) signature.length()).checksum(// simple checksum to detect if at wrong place in
        101 - (int) signature.length()).signature(signature).hashObject(new HashObject(HashAlgorithm.SHA_384, (int) hash.length(), hash)).build();
    }

    /**
     * Get the signature file path for a record file
     *
     * @param recordFilePath the path to the record file
     * @return the path to the signature file
     */
    private static Path getSigFilePath(@NonNull final Path recordFilePath) {
        String recordFileName = recordFilePath.getFileName().toString();
        if (recordFileName.endsWith(BlockRecordWriterV6.COMPRESSION_ALGORITHM_EXTENSION)) {
            recordFileName = recordFileName.substring(0, recordFileName.length() - BlockRecordWriterV6.COMPRESSION_ALGORITHM_EXTENSION.length());
        }
        return recordFilePath.resolveSibling(recordFileName + RECORD_SIG_EXTENSION_SUFFIX);
    }
}
