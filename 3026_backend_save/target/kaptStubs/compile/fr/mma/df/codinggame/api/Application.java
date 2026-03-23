package fr.mma.df.codinggame.api;

@org.springframework.boot.autoconfigure.SpringBootApplication()
@org.springframework.boot.autoconfigure.condition.ConditionalOnProperty(name = {"scheduling.enabled"}, havingValue = "true", matchIfMissing = true)
@org.springframework.scheduling.annotation.EnableScheduling()
@org.springframework.context.annotation.EnableAspectJAutoProxy()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lfr/mma/df/codinggame/api/Application;", "", "()V", "3026-backend"})
public class Application {
    
    public Application() {
        super();
    }
}