// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.base.example.server;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.sun.net.httpserver.HttpExchange;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * Utility class for transforming information
 */
public class DataTransferUtils {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    static {
        MAPPER.configure(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, false);
    }

    private DataTransferUtils() {
    }

    @NonNull
    public static <T> String serializeToJson(@Nullable final T object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public static <T> T deserializeJson(@Nullable final String json, @NonNull final Class<T> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public static <T> T deserializeJsonFromExchange(@NonNull final HttpExchange exchange, @NonNull final Class<T> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static List<String> urlToList(@NonNull final String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static Map<String, String> getUrlParams(@NonNull final HttpExchange exchange) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static Date parseDate(@NonNull final String dateString) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Date fromEpoc(long epoch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
