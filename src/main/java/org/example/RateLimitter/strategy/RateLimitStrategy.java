package org.example.RateLimitter.strategy;

public interface RateLimitStrategy {

    public boolean allowRequest();
}
