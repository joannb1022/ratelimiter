package org.example.ratelimiter.ratelimiter;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class RateLimiterFactory {

    private final Map<RateLimitAlgorithm, RateLimiterStrategy> rateLimiterStrategyMap;

    public RateLimiterFactory(List<RateLimiterStrategy> rateLimiterStrategyList) {
        this.rateLimiterStrategyMap = rateLimiterStrategyList.stream()
                .collect(Collectors
                        .toMap(RateLimiterStrategy::supportedAlgorithm, Function.identity()));
    }

    public RateLimiterStrategy getStrategy(RateLimitAlgorithm algorithm) {
        return rateLimiterStrategyMap.get(algorithm);
    }
}
