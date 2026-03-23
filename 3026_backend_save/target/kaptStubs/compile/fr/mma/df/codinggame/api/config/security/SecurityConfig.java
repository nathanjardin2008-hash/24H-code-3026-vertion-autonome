package fr.mma.df.codinggame.api.config.security;

@org.springframework.context.annotation.Configuration()
@org.springframework.security.config.annotation.web.configuration.EnableWebSecurity()
@org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0017J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2 = {"Lfr/mma/df/codinggame/api/config/security/SecurityConfig;", "", "headerAuthentificationFilter", "Lfr/mma/df/codinggame/api/config/security/HeaderAuthentificationFilter;", "(Lfr/mma/df/codinggame/api/config/security/HeaderAuthentificationFilter;)V", "corsConfigurationSource", "Lorg/springframework/web/cors/CorsConfigurationSource;", "securityFilterChain", "Lorg/springframework/security/web/SecurityFilterChain;", "http", "Lorg/springframework/security/config/annotation/web/builders/HttpSecurity;", "3026-backend"})
public class SecurityConfig {
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.config.security.HeaderAuthentificationFilter headerAuthentificationFilter = null;
    
    public SecurityConfig(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.config.security.HeaderAuthentificationFilter headerAuthentificationFilter) {
        super();
    }
    
    @org.springframework.context.annotation.Bean()
    @org.jetbrains.annotations.NotNull()
    public org.springframework.security.web.SecurityFilterChain securityFilterChain(@org.jetbrains.annotations.NotNull()
    org.springframework.security.config.annotation.web.builders.HttpSecurity http) {
        return null;
    }
    
    @org.springframework.context.annotation.Bean()
    @org.jetbrains.annotations.NotNull()
    public org.springframework.web.cors.CorsConfigurationSource corsConfigurationSource() {
        return null;
    }
}