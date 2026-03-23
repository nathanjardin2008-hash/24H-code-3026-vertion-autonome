package fr.mma.df.codinggame.api.config.security;

@org.springframework.stereotype.Component()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J \u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2 = {"Lfr/mma/df/codinggame/api/config/security/HeaderAuthentificationFilter;", "Lorg/springframework/web/filter/OncePerRequestFilter;", "signUpCodeService", "Lfr/mma/df/codinggame/api/feature/signupCode/SignUpCodeService;", "(Lfr/mma/df/codinggame/api/feature/signupCode/SignUpCodeService;)V", "doFilterInternal", "", "request", "Ljakarta/servlet/http/HttpServletRequest;", "response", "Ljakarta/servlet/http/HttpServletResponse;", "filterChain", "Ljakarta/servlet/FilterChain;", "3026-backend"})
public class HeaderAuthentificationFilter extends org.springframework.web.filter.OncePerRequestFilter {
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.signupCode.SignUpCodeService signUpCodeService = null;
    
    public HeaderAuthentificationFilter(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.signupCode.SignUpCodeService signUpCodeService) {
        super();
    }
    
    @java.lang.Override()
    public void doFilterInternal(@org.jetbrains.annotations.NotNull()
    jakarta.servlet.http.HttpServletRequest request, @org.jetbrains.annotations.NotNull()
    jakarta.servlet.http.HttpServletResponse response, @org.jetbrains.annotations.NotNull()
    jakarta.servlet.FilterChain filterChain) {
    }
}