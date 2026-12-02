package org.example.ratelimiter.ratelimiter;


public interface RateLimiterStrategy {
    boolean allowRequest(String key);
    RateLimitAlgorithm supportedAlgorithm();
}
