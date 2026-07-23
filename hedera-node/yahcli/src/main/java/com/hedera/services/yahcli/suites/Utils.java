// SPDX-License-Identifier: Apache-2.0
package com.hedera.services.yahcli.suites;

import static com.hedera.services.bdd.spec.HapiPropertySource.asEntityString;
import static com.hedera.services.bdd.spec.transactions.TxnUtils.isIdLiteral;
import com.hedera.services.bdd.spec.HapiPropertySource;
import com.hedera.services.yahcli.config.ConfigManager;
import com.hederahashgraph.api.proto.java.FileID;
import java.io.File;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

public class Utils {

    private static final DateTimeFormatter DATE_TIME_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd.HH:mm:ss").withZone(ZoneId.of("Etc/UTC"));

    public static final long FIRST_SPECIAL_FILE_NUM = 150L;

    public static final long LAST_SPECIAL_FILE_NUM = 159L;

    public static boolean isSpecialFile(final long num) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String specialFileLoc(final String srcDir, final long num) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String extractEntity(final long shard, final long realm, final String entity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // (FUTURE) Remove this method. It's temporary scaffolding until all yahcli ops are properly using shard/realm
    public static String extractAccount(final String account) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Instant parseFormattedInstant(final String timeStampInStr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public enum ServiceType {

        CRYPTO,
        CONSENSUS,
        TOKEN,
        FILE,
        CONTRACT,
        SCHEDULED,
        INVALID
    }

    private static final Map<String, ServiceType> SERVICES_TO_ENUM = Map.ofEntries(Map.entry("crypto", ServiceType.CRYPTO), Map.entry("consensus", ServiceType.CONSENSUS), Map.entry("token", ServiceType.TOKEN), Map.entry("file", ServiceType.FILE), Map.entry("contract", ServiceType.CONTRACT), Map.entry("scheduled", ServiceType.SCHEDULED));

    private static final Set<ServiceType> VALID_SERVICE_TYPES = new HashSet<>(SERVICES_TO_ENUM.values());

    private static final Map<String, Long> NAMES_TO_NUMBERS = Map.ofEntries(Map.entry("address-book", 101L), Map.entry("addressBook.json", 101L), Map.entry("node-details", 102L), Map.entry("nodeDetails.json", 102L), Map.entry("rates", 112L), Map.entry("exchangeRates.json", 112L), Map.entry("fees", 111L), Map.entry("feeSchedules.json", 111L), Map.entry("simpleFees", 113L), Map.entry("simpleFeesSchedules.json", 113L), Map.entry("props", 121L), Map.entry("application.properties", 121L), Map.entry("permissions", 122L), Map.entry("api-permission.properties", 122L), Map.entry("throttles", 123L), Map.entry("throttles.json", 123L), Map.entry("software-zip", 150L), Map.entry("telemetry-zip", 159L));

    private static final Map<FileID, String> IDS_TO_NAMES = NAMES_TO_NUMBERS.entrySet().stream().filter(entry -> !entry.getKey().contains(".")).collect(Collectors.toMap((Map.Entry<String, Long> entry) -> FileID.newBuilder().setFileNum(entry.getValue()).build(), Map.Entry::getKey));

    private static final Set<Long> VALID_NUMBERS = new HashSet<>(NAMES_TO_NUMBERS.values());

    public static String nameOf(FileID fid) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void mismatchedShardRealmMsg(ConfigManager config, final String entityId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static EnumSet<ServiceType> rationalizedServices(final String[] services) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long rationalized(String sysfile) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long[] rationalized(String[] sysfiles) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static long getFileId(String file) {
        long fileId;
        try {
            fileId = Long.parseLong(file);
        } catch (Exception e) {
            fileId = NAMES_TO_NUMBERS.getOrDefault(file, 0L);
            if (fileId == 0) {
                throw new IllegalArgumentException("No such system file '" + file + "'!");
            }
        }
        return fileId;
    }
}
