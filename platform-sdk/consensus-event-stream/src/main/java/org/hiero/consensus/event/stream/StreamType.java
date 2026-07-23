// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.event.stream;

import java.io.File;

public interface StreamType {

    /**
     * get the description of the streamType, used for logging
     * @return the description of the streamType, used for logging
     */
    String getDescription();

    /**
     * get file name extension
     * @return file name extension
     */
    String getExtension();

    /**
     * get file name extension of signature file
     * @return file name extension of signature file
     */
    String getSigExtension();

    /**
     * get the header which is written in the beginning of a stream file,
     * before writing the Object Stream Version
     * @return stream file header
     */
    int[] getFileHeader();

    /**
     * get the header which is written in the beginning of a stream signature file,
     * before writing the Object Stream Signature Version
     * @return signature file header
     */
    byte[] getSigFileHeader();

    default boolean isStreamFile(final String fileName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean isStreamFile(final File file) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean isStreamSigFile(final String fileName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean isStreamSigFile(final File file) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
