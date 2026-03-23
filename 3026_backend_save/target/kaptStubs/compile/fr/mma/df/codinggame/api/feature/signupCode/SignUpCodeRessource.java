package fr.mma.df.codinggame.api.feature.signupCode;

@org.springframework.web.bind.annotation.RestController()
@org.springframework.web.bind.annotation.RequestMapping(value = {"/signupcodes"})
@org.springframework.web.bind.annotation.CrossOrigin(origins = {"*"})
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J$\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\b\b\u0001\u0010\t\u001a\u00020\nH\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2 = {"Lfr/mma/df/codinggame/api/feature/signupCode/SignUpCodeRessource;", "", "signupCodeService", "Lfr/mma/df/codinggame/api/feature/signupCode/SignUpCodeService;", "(Lfr/mma/df/codinggame/api/feature/signupCode/SignUpCodeService;)V", "createSignupCode", "Lorg/springframework/http/ResponseEntity;", "", "", "request", "Lfr/mma/df/codinggame/api/feature/signupCode/SignUpRequestDto;", "3026-backend"})
public class SignUpCodeRessource {
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.signupCode.SignUpCodeService signupCodeService = null;
    
    public SignUpCodeRessource(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.signupCode.SignUpCodeService signupCodeService) {
        super();
    }
    
    @org.springframework.web.bind.annotation.PostMapping()
    @org.jetbrains.annotations.NotNull()
    public org.springframework.http.ResponseEntity<java.util.Map<java.lang.String, java.lang.String>> createSignupCode(@jakarta.validation.Valid()
    @org.springframework.web.bind.annotation.RequestBody()
    @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.signupCode.SignUpRequestDto request) {
        return null;
    }
}