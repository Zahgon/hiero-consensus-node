// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.event.stream.internal;

import static com.swirlds.logging.legacy.LogMarker.EXCEPTION;
import static com.swirlds.logging.legacy.LogMarker.FREEZE;
import static com.swirlds.logging.legacy.LogMarker.OBJECT_STREAM;
import static com.swirlds.logging.legacy.LogMarker.OBJECT_STREAM_FILE;
import static org.hiero.base.crypto.DigestType.SHA_384;
import static org.hiero.base.crypto.SignatureType.RSA;
import static org.hiero.consensus.event.stream.LinkedObjectStreamUtilities.generateSigFilePath;
import static org.hiero.consensus.event.stream.LinkedObjectStreamUtilities.generateStreamFileNameFromInstant;
import static org.hiero.consensus.event.stream.LinkedObjectStreamUtilities.getPeriod;
import static org.hiero.consensus.model.stream.StreamAligned.NO_ALIGNMENT;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Instant;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.base.crypto.Hash;
import org.hiero.base.crypto.HashingOutputStream;
import org.hiero.base.crypto.RunningHash;
import org.hiero.base.crypto.RunningHashable;
import org.hiero.base.crypto.SerializableHashable;
import org.hiero.base.crypto.Signature;
import org.hiero.base.crypto.SignatureType;
import org.hiero.base.crypto.Signer;
import org.hiero.base.io.streams.SerializableDataOutputStream;
import org.hiero.consensus.event.stream.LinkedObjectStream;
import org.hiero.consensus.event.stream.StreamType;
import org.hiero.consensus.model.stream.StreamAligned;
import org.hiero.consensus.model.stream.Timestamped;

/**
 * <p>
 * Objects that pass through this stream are written to a file. Depending on the object's timestamp,
 * it may be written to an existing file, or a new file may be created to hold the object. This object
 * also generates signature files.
 * </p>
 *
 * <p>
 * An important property of this stream is determinism. If two similarly configured instances of this stream are
 * fed the same sequence of objects, then both instances will produce the exact same files.
 * </p>
 *
 * @param <T>
 * 		the type of the object being streamed
 */
public class TimestampStreamFileWriter<T extends StreamAligned & RunningHashable & SerializableHashable & Timestamped> implements LinkedObjectStream<T> {

    /**
     * a unique class type identifier
     */
    private static final long SIGNATURE_CLASS_ID = 0x13dc4b399b245c69L;

    /**
     * the current serialization version
     */
    private static final int CLASS_VERSION = 1;

    /**
     * The serialization format of the stream files.
     */
    public static final int OBJECT_STREAM_VERSION = 1;

    /**
     * The serialization format of the signature files.
     */
    public static final int OBJECT_STREAM_SIG_VERSION = 1;

    private static final Logger logger = LogManager.getLogger(TimestampStreamFileWriter.class);

    private static final SignatureType SIGNATURE_TYPE = RSA;

    /**
     * Describes the type of object being streamed. (e.g. record stream / event stream).
     */
    private final StreamType streamType;

    /**
     * The location where files are written.
     */
    private final String directory;

    /**
     * An object capable of signing things.
     */
    private final Signer signer;

    /**
     * The desired amount of time that data should be written into a file before starting a new file.
     */
    private final long windowSizeMs;

    /**
     * A message digest used to hash entire stream files.
     */
    private final MessageDigest streamDigest;

    /**
     * A message digest used to hash metadata in the stream file and generating the metadata hash.
     * Metadata contains bytes before startRunningHash + startRunningHash + endRunningHash (+ denotes concatenation).
     */
    private final MessageDigest metadataStreamDigest;

    /**
     * The file stream for the current file.
     */
    private FileOutputStream fileStream = null;

    /**
     * Data destined for the output file should be written to this stream.
     */
    private SerializableDataOutputStream out = null;

    /**
     * Metadata should be written to this stream. Any data written to this stream is used to generate a running
     * metadata hash.
     */
    private SerializableDataOutputStream metadataOut = null;

    /**
     * The current file being written.
     */
    private File currentFile;

    /**
     * The current running hash of objects added to the stream.
     */
    private RunningHash runningHash;

    /**
     * The previous object that was passed to the stream.
     */
    private T previousObject;

    /**
     * Tracks if the previous object was held back in the previous file due to its alignment.
     */
    private boolean previousHeldBackByAlignment;

    /**
     * If true, then only start writing when it can be guaranteed only complete files are written. (This may cause
     * several of the first objects that pass through the stream to be ignored.) If false then immediately start writing
     * when the first object is received.
     */
    private boolean startWriteAtCompleteWindow;

    /**
     * Create a new stream.
     *
     * @param directory
     * 		the directory where files will be written
     * @param windowSizeMs
     * 		the desired time window for a single file
     * @param signer
     * 		an object that can sign things
     * @param startWriteAtCompleteWindow
     * 		if true, then only start writing files when it can be guaranteed
     * 		that partial files will not be written
     * @param streamType
     * 		describes the type of object being passed through this stream
     */
    public TimestampStreamFileWriter(final String directory, final long windowSizeMs, final Signer signer, final boolean startWriteAtCompleteWindow, final StreamType streamType) {
        this.directory = directory;
        this.windowSizeMs = windowSizeMs;
        this.signer = signer;
        this.startWriteAtCompleteWindow = startWriteAtCompleteWindow;
        this.streamType = streamType;
        try {
            streamDigest = MessageDigest.getInstance(SHA_384.algorithmName());
            metadataStreamDigest = MessageDigest.getInstance(SHA_384.algorithmName());
        } catch (NoSuchAlgorithmException e) {
            // This is unrecoverable. No need to force the caller to catch this exception.
            throw new RuntimeException(e);
        }
    }

    public static void writeSignatureFile(final Hash entireHash, final Signature entireSignature, final Hash metaHash, final Signature metaSignature, final String sigFilePath, final StreamType streamType) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Serialize an object.
     */
    private void serialize(final T object) {
        try {
            out.writeSerializable(object, true);
            out.flush();
        } catch (IOException e) {
            logger.warn(EXCEPTION.getMarker(), "IOException when serializing {}", object, e);
        }
    }

    /**
     * Create a new file which will eventually contain the provided object.
     *
     * @param object
     * 		the first object that will eventually be written to the new file
     */
    private void startNewFile(final T object) {
        currentFile = new File(generateStreamFilePath(object));
        try {
            if (currentFile.exists() && !currentFile.isDirectory()) {
                logger.info(OBJECT_STREAM.getMarker(), "Stream file already exists {}", currentFile::getName);
            } else {
                fileStream = new FileOutputStream(currentFile, false);
                out = new SerializableDataOutputStream(new BufferedOutputStream(new HashingOutputStream(streamDigest, fileStream)));
                metadataOut = new SerializableDataOutputStream(new HashingOutputStream(metadataStreamDigest));
                logger.info(OBJECT_STREAM_FILE.getMarker(), "Stream file created {}", currentFile::getName);
            }
        } catch (final FileNotFoundException e) {
            logger.error(EXCEPTION.getMarker(), "startNewFile :: FileNotFound: ", e);
        }
    }

    /**
     * write the beginning part of the file:
     * File Version ID, and initial runningHash
     */
    private void begin() {
        try {
            // write file header
            for (int num : streamType.getFileHeader()) {
                out.writeInt(num);
                metadataOut.writeInt(num);
            }
            // write file version
            out.writeInt(OBJECT_STREAM_VERSION);
            metadataOut.writeInt(OBJECT_STREAM_VERSION);
            logger.info(OBJECT_STREAM_FILE.getMarker(), "begin :: write OBJECT_STREAM_VERSION {}", OBJECT_STREAM_VERSION);
            // write startRunningHash
            Hash startRunningHash = runningHash.getFutureHash().getAndRethrow();
            out.writeSerializable(startRunningHash, true);
            metadataOut.writeSerializable(startRunningHash, true);
            logger.info(OBJECT_STREAM_FILE.getMarker(), "begin :: write startRunningHash {}", startRunningHash);
        } catch (final IOException e) {
            logger.error(EXCEPTION.getMarker(), "begin :: Got IOException when writing startRunningHash to {}", currentFile.getName(), e);
        } catch (final InterruptedException e) {
            Thread.currentThread().interrupt();
            logger.error(EXCEPTION.getMarker(), "begin :: Got interrupted when getting startRunningHash for writing {}", currentFile.getName(), e);
        }
    }

    public void closeCurrentAndSign() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * If stream is not null, close current file and save it to disk.
     */
    private void closeFile() {
        final String fileName = currentFile == null ? "null" : currentFile.getName();
        if (fileStream != null) {
            try {
                out.flush();
                fileStream.flush();
                fileStream.getChannel().force(true);
                fileStream.getFD().sync();
                out.close();
                fileStream.close();
                metadataOut.close();
                currentFile = null;
                fileStream = null;
                out = null;
                metadataOut = null;
            } catch (final IOException e) {
                logger.warn(EXCEPTION.getMarker(), "Exception in close file", e);
            }
            logger.info(OBJECT_STREAM_FILE.getMarker(), "File {} is closed at {}", () -> fileName, Instant::now);
        }
    }

    public boolean shouldStartNewFile(final T nextObject) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Generate the full file path from the object that will be the first thing in the file.
     */
    private String generateStreamFilePath(final T object) {
        return directory + File.separator + generateStreamFileNameFromInstant(object.getTimestamp(), streamType);
    }

    @Override
    public void setRunningHash(final Hash hash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addObject(final T object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean getStartWriteAtCompleteWindow() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setStartWriteAtCompleteWindow(final boolean startWriteAtCompleteWindow) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
