// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.health.filesystem;

import static com.swirlds.platform.health.OSHealthCheckUtils.timeSupplier;
import com.swirlds.platform.health.OSHealthCheckUtils;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Supplier;
import org.hiero.consensus.io.counting.CounterType;
import org.hiero.consensus.io.counting.CountingInputStream;

/**
 * Checks that the operating system is able to open a file and read a byte from it without throwing an exception or
 * timing out.
 */
public final class OSFileSystemCheck {

    /**
     * The default number of milliseconds to wait for the file check to complete before timing out.
     */
    private static final long DEFAULT_READ_TIMEOUT_MILLIS = 20;

    private OSFileSystemCheck() {
    }

    public static Report execute(final Path fileToRead) throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Report execute(final Path fileToRead, final long timeoutMillis) throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Contains data about the OS's ability to read data from a file.
     *
     * @param code
     * 		the test result code
     * @param readNanos
     * 		the number of nanoseconds it took to open and read the first byte of a file, or {@code null} if the test
     * 		failed
     * @param data
     * 		the first byte of the provided file, or {@code null} if the file could not be read
     * @param exception
     * 		if the check resulted in an exception, the exception that was thrown. Otherwise, {@code null}
     */
    public record Report(TestResultCode code, Long readNanos, Integer data, Exception exception) {

        private static final String NAME = "File System Check";

        public static Report failure(final TestResultCode code) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static Report failure(final TestResultCode code, final Exception e) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static Report success(final long readNanos, int byteRead) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static String name() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public enum TestResultCode {

        /**
         * The test succeeded
         */
        SUCCESS,
        /**
         * The file to read does not exist
         */
        FILE_DOES_NOT_EXIST,
        /**
         * The file provided is a directory
         */
        FILE_IS_DIRECTORY,
        /**
         * The file provided is not readable
         */
        FILE_NOT_READABLE,
        /**
         * The read timed out
         */
        TIMED_OUT,
        /**
         * The file provided was empty
         */
        FILE_EMPTY,
        /**
         * An exception was thrown while reading
         */
        EXCEPTION
    }
}
