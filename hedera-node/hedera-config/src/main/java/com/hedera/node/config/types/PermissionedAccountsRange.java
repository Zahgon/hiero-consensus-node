// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.config.types;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.commons.lang3.StringUtils;

public class PermissionedAccountsRange {

    private static final Pattern DEGENERATE = Pattern.compile("\\d+");

    private static final Pattern NON_DEGENERATE = Pattern.compile("(\\d+)-(\\d+)");

    private static final Pattern NON_DEGENERATE_WILDCARD = Pattern.compile("(\\d+)-[*]");

    private static final Pattern INCLUSION_LIST = Pattern.compile("(\\d+(?:-\\d+|-\\*)?(?:,\\d+(?:-\\d+|-\\*)?)*)");

    final List<Range> allowedRanges;

    /**
     * A class that represents a single range
     */
    public static class Range {

        final Long from;

        final Long inclusiveTo;

        public Range(long from, long to) {
            this.from = from;
            this.inclusiveTo = to;
        }

        public Range(Long from) {
            this.from = from;
            this.inclusiveTo = null;
        }

        private Long from() {
            return from;
        }

        private Long inclusiveTo() {
            return inclusiveTo;
        }

        private boolean contains(long num) {
            if (inclusiveTo == null) {
                return num == from;
            } else {
                return from <= num && num <= inclusiveTo;
            }
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static PermissionedAccountsRange from(String description) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PermissionedAccountsRange(List<Range> allowedRanges) {
        this.allowedRanges = List.copyOf(allowedRanges);
    }

    public Long from() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Long inclusiveTo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean contains(long num) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
