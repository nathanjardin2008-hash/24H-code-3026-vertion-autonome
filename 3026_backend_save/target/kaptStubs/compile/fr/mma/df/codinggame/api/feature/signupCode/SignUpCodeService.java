package fr.mma.df.codinggame.api.feature.signupCode;

@org.springframework.stereotype.Service()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0017\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u001f\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003H\u0016J\u001e\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00032\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003H\u0016J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0003H\u0016J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u0003H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2 = {"Lfr/mma/df/codinggame/api/feature/signupCode/SignUpCodeService;", "", "secretKey", "", "mailService", "Lfr/mma/df/codinggame/api/feature/mail/MailService;", "whitelistService", "Lfr/mma/df/codinggame/api/feature/whitelist/WhitelistService;", "(Ljava/lang/String;Lfr/mma/df/codinggame/api/feature/mail/MailService;Lfr/mma/df/codinggame/api/feature/whitelist/WhitelistService;)V", "createJwt", "mail", "createJwtWithRole", "playerId", "roles", "", "createSignupCode", "parseJwt", "Lcom/auth0/jwt/interfaces/DecodedJWT;", "token", "verifyJwt", "", "Companion", "3026-backend"})
public class SignUpCodeService {
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String secretKey = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.mail.MailService mailService = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.whitelist.WhitelistService whitelistService = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String ISSUER = "codinggame";
    @org.jetbrains.annotations.NotNull()
    public static final fr.mma.df.codinggame.api.feature.signupCode.SignUpCodeService.Companion Companion = null;
    
    public SignUpCodeService(@org.springframework.beans.factory.annotation.Value(value = "${admin.secret.key}")
    @org.jetbrains.annotations.NotNull()
    java.lang.String secretKey, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.mail.MailService mailService, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.whitelist.WhitelistService whitelistService) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public java.lang.String createSignupCode(@org.jetbrains.annotations.NotNull()
    java.lang.String mail) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public java.lang.String createJwt(@org.jetbrains.annotations.NotNull()
    java.lang.String mail) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public java.lang.String createJwtWithRole(@org.jetbrains.annotations.NotNull()
    java.lang.String playerId, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> roles) {
        return null;
    }
    
    public boolean verifyJwt(@org.jetbrains.annotations.NotNull()
    java.lang.String token) {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public com.auth0.jwt.interfaces.DecodedJWT parseJwt(@org.jetbrains.annotations.NotNull()
    java.lang.String token) {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2 = {"Lfr/mma/df/codinggame/api/feature/signupCode/SignUpCodeService$Companion;", "", "()V", "ISSUER", "", "3026-backend"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}