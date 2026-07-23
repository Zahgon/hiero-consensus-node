// SPDX-License-Identifier: Apache-2.0
package com.swirlds.logging.api;

import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;

/**
 * The logger interface. That is the interface that is used by the application to log messages.
 */
public interface Logger {

    default void error(@NonNull final String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void error(@NonNull final String message, @Nullable final Throwable throwable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void error(@NonNull final String message, @Nullable final Object... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void error(@NonNull final String message, @Nullable final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void error(@NonNull final String message, @Nullable final Object arg1, @Nullable final Object arg2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void error(@NonNull final String message, @Nullable final Throwable throwable, @Nullable final Object... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void error(@NonNull final String message, @Nullable final Throwable throwable, @Nullable final Object arg1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void error(@NonNull final String message, @Nullable final Throwable throwable, @Nullable final Object arg1, @Nullable final Object arg2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void warn(@NonNull final String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void warn(@NonNull final String message, @Nullable final Throwable throwable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void warn(@NonNull final String message, @Nullable final Object... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void warn(@NonNull final String message, @Nullable final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void warn(@NonNull final String message, @Nullable final Object arg1, @Nullable final Object arg2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void warn(@NonNull final String message, @Nullable final Throwable throwable, @Nullable final Object... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void warn(@NonNull final String message, @Nullable final Throwable throwable, @Nullable final Object arg1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void warn(@NonNull final String message, @Nullable final Throwable throwable, @Nullable final Object arg1, @Nullable final Object arg2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void info(@NonNull final String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void info(@NonNull final String message, @Nullable final Throwable throwable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void info(@NonNull final String message, @Nullable final Object... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void info(@NonNull final String message, @Nullable final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void info(@NonNull final String message, @Nullable final Object arg1, @Nullable final Object arg2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void info(@NonNull final String message, @Nullable final Throwable throwable, @Nullable final Object... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void info(@NonNull final String message, @Nullable final Throwable throwable, @Nullable final Object arg1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void info(String message, @Nullable final Throwable throwable, @Nullable final Object arg1, @Nullable final Object arg2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void debug(@NonNull final String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void debug(@NonNull final String message, @Nullable final Throwable throwable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void debug(@NonNull final String message, @Nullable final Object... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void debug(@NonNull final String message, @Nullable final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void debug(@NonNull final String message, @Nullable final Object arg1, @Nullable final Object arg2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void debug(@NonNull final String message, @Nullable final Throwable throwable, @Nullable final Object... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void debug(@NonNull final String message, @Nullable final Throwable throwable, @Nullable final Object arg1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void debug(@NonNull final String message, @Nullable final Throwable throwable, @Nullable final Object arg1, @Nullable final Object arg2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void trace(@NonNull final String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void trace(@NonNull final String message, @Nullable final Throwable throwable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void trace(@NonNull final String message, @Nullable final Object... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void trace(@NonNull final String message, @Nullable final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void trace(@NonNull final String message, @Nullable final Object arg1, @Nullable final Object arg2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void trace(@NonNull final String message, @Nullable final Throwable throwable, @Nullable final Object... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void trace(@NonNull final String message, @Nullable final Throwable throwable, @Nullable final Object arg1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void trace(@NonNull final String message, @Nullable final Throwable throwable, @Nullable final Object arg1, @Nullable final Object arg2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Log a message at the given level.
     *
     * @param level   the level to log at
     * @param message the message to log
     */
    void log(@NonNull final Level level, @NonNull final String message);

    /**
     * Log a message (+ exception) at the given level.
     *
     * @param level     the level to log at
     * @param message   the message to log
     * @param throwable the exception to log
     */
    void log(@NonNull final Level level, @NonNull final String message, @Nullable final Throwable throwable);

    /**
     * Log a message at the given level. The message can contain placeholders ({@code {}}) that will be replaced by the
     * given arguments.
     *
     * @param level   the level to log at
     * @param message the message to log
     * @param args    the arguments to replace the placeholders with
     */
    void log(@NonNull final Level level, @NonNull final String message, @Nullable final Object... args);

    /**
     * Log a message at the given level. The message can contain a placeholder ({@code {}}) that will be replaced by the
     * given argument.
     *
     * @param level   the level to log at
     * @param message the message to log
     * @param arg     the argument to replace the placeholder with
     */
    void log(@NonNull final Level level, @NonNull final String message, @Nullable final Object arg);

    /**
     * Log a message at the given level. The message can contain placeholders ({@code {}}) that will be replaced by the
     * given arguments.
     *
     * @param level   the level to log at
     * @param message the message to log
     * @param arg1    the argument to replace the first placeholder with
     * @param arg2    the argument to replace the second placeholder with
     */
    void log(@NonNull final Level level, @NonNull final String message, @Nullable final Object arg1, @Nullable final Object arg2);

    /**
     * Log a message (+ exception) at the given level. The message can contain placeholders ({@code {}}) that will be
     * replaced by the given arguments.
     *
     * @param level     the level to log at
     * @param message   the message to log
     * @param throwable the exception to log
     * @param args      the arguments to replace the placeholders with
     */
    void log(@NonNull final Level level, @NonNull final String message, @Nullable final Throwable throwable, @Nullable final Object... args);

    /**
     * Log a message (+ exception) at the given level. The message can contain a placeholder ({@code {}}) that will be
     * replaced by the given argument.
     *
     * @param level     the level to log at
     * @param message   the message to log
     * @param throwable the exception to log
     * @param arg1      the argument to replace the first placeholder with
     */
    void log(@NonNull final Level level, @NonNull final String message, @Nullable final Throwable throwable, @Nullable final Object arg1);

    /**
     * Log a message (+ exception) at the given level. The message can contain placeholders ({@code {}}) that will be
     * replaced by the given arguments.
     *
     * @param level     the level to log at
     * @param message   the message to log
     * @param throwable the exception to log
     * @param arg1      the argument to replace the first placeholder with
     * @param arg2      the argument to replace the second placeholder with
     */
    void log(@NonNull final Level level, @NonNull final String message, @Nullable final Throwable throwable, @Nullable final Object arg1, @Nullable final Object arg2);

    /**
     * Returns a clone of the current logger with the given marker.
     *
     * @param markerName the name of the marker to add
     * @return a clone of the current logger with the given marker
     */
    @NonNull
    Logger withMarker(@NonNull final String markerName);

    /**
     * Returns a clone of the current logger with the given context parameter.
     *
     * @param key   the key of the context parameter
     * @param value the value of the context parameter
     * @return a clone of the current logger with the given context
     */
    @NonNull
    Logger withContext(@NonNull final String key, @Nullable final String value);

    /**
     * Returns a clone of the current logger with the given context parameter.
     *
     * @param key    the key of the context parameter
     * @param values an array that defines the value of the context parameter
     * @return a clone of the current logger with the given context
     */
    @NonNull
    Logger withContext(@NonNull final String key, @Nullable final String... values);

    @NonNull
    default Logger withContext(@NonNull final String key, final int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    default Logger withContext(@NonNull final String key, @Nullable final int... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    default Logger withContext(@NonNull final String key, final long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    default Logger withContext(@NonNull final String key, @Nullable final long... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    default Logger withContext(@NonNull final String key, final double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    default Logger withContext(@NonNull final String key, @Nullable final double... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    default Logger withContext(@NonNull final String key, final float value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    default Logger withContext(@NonNull final String key, @Nullable final float... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    default Logger withContext(@NonNull final String key, final boolean value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    default Logger withContext(@NonNull final String key, @Nullable final boolean... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns true if the given level is enabled.
     *
     * @param level the level to check
     * @return true if the given level is enabled
     */
    boolean isEnabled(@NonNull final Level level);

    default boolean isTraceEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean isDebugEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean isInfoEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean isWarnEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean isErrorEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the name of the logger.
     *
     * @return the name of the logger
     */
    @NonNull
    String getName();
}
