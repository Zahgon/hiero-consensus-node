// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.state.signed;

import static com.swirlds.logging.legacy.LogMarker.EXCEPTION;
import com.swirlds.base.time.Time;
import com.swirlds.common.context.PlatformContext;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.time.Duration;
import java.time.Instant;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.base.CompareTo;
import org.hiero.base.constructable.RuntimeObjectRecord;
import org.hiero.base.constructable.RuntimeObjectRegistry;
import org.hiero.consensus.concurrent.throttle.RateLimiter;
import org.hiero.consensus.state.config.StateConfig;
import org.hiero.consensus.state.signed.SignedState;
import org.hiero.consensus.state.signed.SignedStateHistory;

/**
 * This object is responsible for observing the lifespans of signed states, and taking action if a state suspected of a
 * memory leak is observed.
 */
public class DefaultSignedStateSentinel implements SignedStateSentinel {

    private static final Logger logger = LogManager.getLogger(DefaultSignedStateSentinel.class);

    private final RateLimiter rateLimiter;

    private final Duration maxSignedStateAge;

    /**
     * Create an object that monitors signed state lifespans.
     *
     * @param platformContext the current platform's context
     */
    public DefaultSignedStateSentinel(@NonNull final PlatformContext platformContext) {
        final StateConfig stateConfig = platformContext.getConfiguration().getConfigData(StateConfig.class);
        maxSignedStateAge = stateConfig.suspiciousSignedStateAgeGap();
        final Duration rateLimitPeriod = stateConfig.signedStateAgeNotifyRateLimit();
        rateLimiter = new RateLimiter(Time.getCurrent(), rateLimitPeriod);
    }

    @Override
    public void checkSignedStates(@NonNull final Instant now) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
