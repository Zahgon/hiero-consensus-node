// SPDX-License-Identifier: Apache-2.0
package com.swirlds.logging.legacy.json;

import static com.swirlds.logging.legacy.payload.AbstractLogPayload.extractPayloadType;
import static com.swirlds.logging.legacy.payload.AbstractLogPayload.parsePayload;
import com.fasterxml.jackson.databind.JsonNode;
import com.swirlds.base.utility.ToStringBuilder;
import com.swirlds.logging.legacy.payload.LogPayload;
import java.time.Instant;
import java.util.Objects;

/**
 * A single entry in a json log file.
 */
public class JsonLogEntry {

    private final Instant timestamp;

    private final String thread;

    private final String level;

    private final String loggerName;

    private final String marker;

    private final String exceptionType;

    private final String exceptionMessage;

    private final String payload;

    public JsonLogEntry(JsonNode node) {
        long seconds = Long.parseLong(node.get("instant").get("epochSecond").asText());
        long nanoseconds = Long.parseLong(node.get("instant").get("nanoOfSecond").asText());
        timestamp = Instant.ofEpochSecond(seconds, nanoseconds);
        thread = node.get("thread").asText();
        level = node.get("level").asText();
        loggerName = node.get("loggerName").asText();
        marker = node.get("marker").get("name").asText();
        if (node.has("thrown")) {
            exceptionType = node.get("thrown").get("name").asText();
            JsonNode exceptionMessageField = node.get("thrown").get("message");
            if (exceptionMessageField != null && !exceptionMessageField.isNull()) {
                exceptionMessage = exceptionMessageField.asText();
            } else {
                exceptionMessage = "";
            }
        } else {
            exceptionType = null;
            exceptionMessage = null;
        }
        payload = node.get("message").asText();
    }

    public JsonLogEntry(Instant timestamp, String thread, String level, String loggerName, String marker, String exceptionType, String exceptionMessage, String payload) {
        this.timestamp = timestamp;
        this.thread = thread;
        this.level = level;
        this.loggerName = loggerName;
        this.marker = marker;
        this.exceptionType = exceptionType;
        this.exceptionMessage = exceptionMessage;
        this.payload = payload;
    }

    public Instant getTimestamp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getThread() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getLevel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getLoggerName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getMarker() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasException() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getExceptionType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getExceptionMessage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getRawPayload() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T extends LogPayload> T getPayload(Class<T> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getPayloadType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(final Object other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
