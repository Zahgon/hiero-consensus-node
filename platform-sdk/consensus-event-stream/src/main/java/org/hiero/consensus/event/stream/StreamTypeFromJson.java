// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.event.stream;

/**
 * Contains properties related to certain stream file type.
 * The object can be built from a json file
 */
public final class StreamTypeFromJson implements StreamType {

    /**
     * description of the streamType, used for logging
     */
    private String description;

    /**
     * file name extension
     */
    private String extension;

    /**
     * file name extension of signature file
     */
    private String sigExtension;

    /**
     * Header which is written in the beginning of a stream file, before writing the Object Stream Version.
     */
    private int[] fileHeader;

    /**
     * Header which is written in the beginning of a stream signature file, before writing the Object Stream Signature
     * Version.
     */
    private byte[] sigFileHeader;

    @Override
    public String getDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getExtension() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getSigExtension() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int[] getFileHeader() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte[] getSigFileHeader() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
