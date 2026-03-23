package fr.mma.df.codinggame.api.config.ratelimit;

@jakarta.persistence.Entity()
@jakarta.persistence.Table(name = "rate_limit")
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e\u00a8\u0006\u000f"}, d2 = {"Lfr/mma/df/codinggame/api/config/ratelimit/RateLimit;", "", "rateLimitId", "Lfr/mma/df/codinggame/api/config/ratelimit/RateLimitId;", "lastCall", "Ljava/time/LocalDateTime;", "(Lfr/mma/df/codinggame/api/config/ratelimit/RateLimitId;Ljava/time/LocalDateTime;)V", "getLastCall", "()Ljava/time/LocalDateTime;", "setLastCall", "(Ljava/time/LocalDateTime;)V", "getRateLimitId", "()Lfr/mma/df/codinggame/api/config/ratelimit/RateLimitId;", "setRateLimitId", "(Lfr/mma/df/codinggame/api/config/ratelimit/RateLimitId;)V", "3026-backend"})
public final class RateLimit {
    @jakarta.persistence.EmbeddedId()
    @org.jetbrains.annotations.NotNull()
    private fr.mma.df.codinggame.api.config.ratelimit.RateLimitId rateLimitId;
    @jakarta.persistence.Column(name = "lastCall", nullable = false)
    @org.jetbrains.annotations.NotNull()
    private java.time.LocalDateTime lastCall;
    
    public RateLimit(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.config.ratelimit.RateLimitId rateLimitId, @org.jetbrains.annotations.NotNull()
    java.time.LocalDateTime lastCall) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final fr.mma.df.codinggame.api.config.ratelimit.RateLimitId getRateLimitId() {
        return null;
    }
    
    public final void setRateLimitId(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.config.ratelimit.RateLimitId p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.time.LocalDateTime getLastCall() {
        return null;
    }
    
    public final void setLastCall(@org.jetbrains.annotations.NotNull()
    java.time.LocalDateTime p0) {
    }
}