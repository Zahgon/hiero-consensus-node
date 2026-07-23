// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.pces.impl.common;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import org.hiero.consensus.model.event.PlatformEvent;
import org.hiero.consensus.pces.config.PcesFileWriterType;

/**
 * Represents a preconsensus event file that can be written to.
 */
public class PcesMutableFile {

    /**
     * Describes the file that is being written to.
     */
    private final PcesFile descriptor;

    private final PcesFileWriter writer;

    /**
     * The highest ancient indicator of all events written to the file.
     */
    private long highestAncientIdentifierInFile;

    /**
     * Create a new preconsensus event file that can be written to.
     *
     * @param descriptor a description of the file
     * @param pcesFileWriterType the type of writer
     */
    PcesMutableFile(@NonNull final PcesFile descriptor, @NonNull final PcesFileWriterType pcesFileWriterType) throws IOException {
        if (Files.exists(descriptor.getPath())) {
            throw new IOException("File " + descriptor.getPath() + " already exists");
        }
        Files.createDirectories(descriptor.getPath().getParent());
        this.descriptor = descriptor;
        this.writer = PcesUtilities.createWriter(pcesFileWriterType, descriptor.getPath());
        writer.writeVersion(PcesFileVersion.currentVersionNumber());
        highestAncientIdentifierInFile = descriptor.getLowerBound();
    }

    public boolean canContain(final long ancientIdentifier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long writeEvent(final PlatformEvent event) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PcesFile compressSpan(final long upperBoundInPreviousFile) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void flush() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void sync() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void close() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long fileSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getUtilizedSpan() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getUnUtilizedSpan() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getSpan() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
