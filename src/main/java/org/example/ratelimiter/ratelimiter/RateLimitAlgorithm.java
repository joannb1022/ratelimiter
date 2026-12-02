package org.example.ratelimiter.ratelimiter;

public enum RateLimitAlgorithm{
    TOKEN_BUCKET, 
    FIXED_WINDOW,
    SLIDING_WINDOW_LOG,
    LEAKY_BUCKET
}
