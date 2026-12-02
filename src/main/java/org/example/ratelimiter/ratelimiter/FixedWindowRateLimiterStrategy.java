package org.example.ratelimiter.ratelimiter;

public class FixedWindowRateLimiterStrategy implements RateLimiterStrategy {

    @Override
    public boolean allowRequest(String key) {
        return false; //TODO
    }

    @Override
    public RateLimitAlgorithm supportedAlgorithm() {
        return RateLimitAlgorithm.FIXED_WINDOW;
    }
}
