package fr.mma.df.codinggame.api.config.ratelimit;

@org.aspectj.lang.annotation.Aspect()
@org.springframework.stereotype.Component()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\tH\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2 = {"Lfr/mma/df/codinggame/api/config/ratelimit/RateLimitingAspect;", "", "rateLimitRepository", "Lfr/mma/df/codinggame/api/config/ratelimit/RateLimitRepository;", "errorService", "Lfr/mma/df/codinggame/api/feature/error/ErrorService;", "(Lfr/mma/df/codinggame/api/config/ratelimit/RateLimitRepository;Lfr/mma/df/codinggame/api/feature/error/ErrorService;)V", "rateLimit", "joinPoint", "Lorg/aspectj/lang/ProceedingJoinPoint;", "3026-backend"})
public class RateLimitingAspect {
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.config.ratelimit.RateLimitRepository rateLimitRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.error.ErrorService errorService = null;
    
    public RateLimitingAspect(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.config.ratelimit.RateLimitRepository rateLimitRepository, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.error.ErrorService errorService) {
        super();
    }
    
    @org.aspectj.lang.annotation.Around(value = "@annotation(fr.mma.df.codinggame.api.config.ratelimit.RateLimited)")
    @org.jetbrains.annotations.NotNull()
    public java.lang.Object rateLimit(@org.jetbrains.annotations.NotNull()
    org.aspectj.lang.ProceedingJoinPoint joinPoint) {
        return null;
    }
}