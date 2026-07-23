// SPDX-License-Identifier: Apache-2.0
package com.swirlds.logging.legacy.payload;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

/**
 * Provides boiler plate implementation for LogPayload methods.
 */
public abstract class AbstractLogPayload implements LogPayload {

    private String message;

    /**
     * Reuse this object, but do not share between threads.
     */
    private static final ObjectMapper mapper;

    static {
        mapper = new ObjectMapper();
        mapper.configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false);
        // make output a readable ISO-8601 format :2021-09-30T16:02:01.656445Z
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        mapper.registerModule(new JavaTimeModule());
    }

    public AbstractLogPayload() {
    }

    public AbstractLogPayload(final String message) {
        setMessage(message);
    }

    @JsonIgnore
    @Override
    public final String getMessage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonIgnore
    @Override
    public final void setMessage(String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Write the json part of the payload.
     */
    private String serializeData() {
        try {
            return mapper.writeValueAsString(this);
        } catch (JsonProcessingException e) {
            throw new IllegalStateException(e);
        }
    }

    @JsonIgnore
    @Override
    public final String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonIgnore
    public static String getMessageIdentifier(Class<? extends AbstractLogPayload> c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String extractPayloadType(final String data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Extract json data from a string.
     *
     * @param data
     * 		a (potentially) formatted string
     * @return json data if it is present
     * @throws PayloadParsingException
     * 		thrown if well-formatted json data is not found
     */
    private static JsonNode extractJsonData(final String data) {
        try {
            // The json data will start with the first '{' and end with the last '}'
            final int startIndex = data.indexOf('{');
            final int endIndex = data.lastIndexOf('}') + 1;
            final String jsonString = data.substring(startIndex, endIndex);
            return mapper.readTree(jsonString);
        } catch (IndexOutOfBoundsException | JsonProcessingException e) {
            throw new PayloadParsingException(e);
        }
    }

    /**
     * Attempt to extract the human readable message from the data.
     *
     * @param data
     * 		a (potentially) formatted string
     * @return the human readable string, if present.
     */
    private static String extractMessage(final String data) {
        try {
            // The message is all of the text up until the first instance of '{', minus the ' ' that proceeds the '{'
            final int endIndex = data.indexOf('{') - 1;
            return data.substring(0, endIndex);
        } catch (IndexOutOfBoundsException ignored) {
            return "";
        }
    }

    public static <T extends LogPayload> T parsePayload(final Class<T> type, final String data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
