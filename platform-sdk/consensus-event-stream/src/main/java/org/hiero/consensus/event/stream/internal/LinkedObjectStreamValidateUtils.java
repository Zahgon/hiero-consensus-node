// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.event.stream.internal;

import static com.swirlds.logging.legacy.LogMarker.EXCEPTION;
import static com.swirlds.logging.legacy.LogMarker.OBJECT_STREAM;
import static org.hiero.base.utility.CommonUtils.hex;
import static org.hiero.consensus.event.stream.internal.StreamValidationResult.PARSE_STREAM_FILE_FAIL;
import com.swirlds.base.utility.Pair;
import com.swirlds.logging.legacy.payload.StreamParseErrorPayload;
import java.io.File;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PublicKey;
import java.security.SignatureException;
import java.util.Iterator;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.base.crypto.Cryptography;
import org.hiero.base.crypto.CryptographyProvider;
import org.hiero.base.crypto.Hash;
import org.hiero.base.crypto.Signature;
import org.hiero.base.crypto.SignatureType;
import org.hiero.base.io.SelfSerializable;
import org.hiero.consensus.event.stream.InvalidStreamFileException;
import org.hiero.consensus.event.stream.LinkedObjectStreamUtilities;
import org.hiero.consensus.event.stream.StreamType;

/**
 * Utilities methods for validating stream files and stream signature files
 */
public final class LinkedObjectStreamValidateUtils {

    /**
     * use this for all logging, as controlled by the optional data/log4j2.xml file
     */
    private static final Logger logger = LogManager.getLogger(LinkedObjectStreamValidateUtils.class);

    /**
     * used for hashing
     */
    private static final Cryptography CRYPTOGRAPHY = CryptographyProvider.getInstance();

    private LinkedObjectStreamValidateUtils() {
    }

    public static StreamValidationResult validateFileAndSignature(final File streamFile, final File sigFile, final PublicKey publicKey, final StreamType streamType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static StreamValidationResult validateSignature(final Hash entireHash, final File sigFile, final PublicKey publicKey, final StreamType streamType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Pair<StreamValidationResult, Hash> validateDirOrFile(final File objectDirOrFile, final StreamType streamType) throws InvalidStreamFileException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Pair<StreamValidationResult, Hash> validateFileList(final List<File> fileList, final StreamType streamType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T extends SelfSerializable> Pair<StreamValidationResult, Hash> validateIterator(final Iterator<T> iterator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Code duplicated in order to avoid wasting time on the event stream which will be removed soon
    public static boolean verifySignature(final Hash hash, final Signature signature, final PublicKey publicKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
