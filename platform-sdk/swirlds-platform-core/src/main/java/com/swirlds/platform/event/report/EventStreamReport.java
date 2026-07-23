// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.event.report;

import static com.swirlds.base.formatting.StringFormattingUtils.commaSeparatedNumber;
import static com.swirlds.base.formatting.TextEffect.BRIGHT_CYAN;
import static com.swirlds.base.formatting.TextEffect.BRIGHT_RED;
import static com.swirlds.base.formatting.TextEffect.BRIGHT_YELLOW;
import static com.swirlds.base.units.DataUnit.UNIT_BYTES;
import com.swirlds.base.formatting.HorizontalAlignment;
import com.swirlds.base.formatting.TextHistogram;
import com.swirlds.base.formatting.TextTable;
import com.swirlds.base.formatting.UnitFormatter;
import java.time.Duration;
import java.util.List;
import org.hiero.consensus.model.event.CesEvent;

/**
 * Useful information about an event stream
 *
 * @param granularInfo
 * 		information about the event stream broken down into small time periods
 * @param summary
 * 		a summary about the entire event stream
 */
public record EventStreamReport(List<EventStreamInfo> granularInfo, EventStreamInfo summary) {

    private static final int HASH_STRING_LENGTH = 12;

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
