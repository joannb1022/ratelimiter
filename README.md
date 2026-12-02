## First solution

Have `RateLimiterFilter` extend `OncePerRequestFilter`. 
To determine which `RateLimiter` to use, add annotation `@Qualifier` (and `@Component("tokenBucket")`)
or configure it in properties (with `ConditionalOnProperty` above each of the `RateLimiter` class).

```java
@Component
public class RateLimitFilter extends OncePerRequestFilter {

    private final RateLimiter rateLimiter;

    public RateLimitFilter(RateLimiter rateLimiter) {
        this.rateLimiter = rateLimiter;
    }
}
```

```java
@Component
@ConditionalOnProperty(
    name = "rate-limit.algorithm",
    havingValue = "TOKEN_BUCKET"
)
public class TokenBucketRateLimiter implements RateLimiter {
}
```

```properties
rate-limit.algorithm=TOKEN_BUCKET
```

## Second solution (implemented)

To make it possible for each endpoint to have its own rate limiter, create new annotation `@RateLimit` 
and use AOP mechanism to limit the requests coming to a specific endpoint.

