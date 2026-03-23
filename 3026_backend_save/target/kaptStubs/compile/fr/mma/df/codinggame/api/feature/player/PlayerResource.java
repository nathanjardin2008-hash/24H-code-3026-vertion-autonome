package fr.mma.df.codinggame.api.feature.player;

@org.springframework.web.bind.annotation.RestController()
@org.springframework.web.bind.annotation.RequestMapping(value = {"/players"})
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\b\u0017\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0001\u0010\t\u001a\u00020\u0004\u00a2\u0006\u0002\u0010\nJ\u001c\u0010\u000b\u001a\u00020\f2\b\b\u0001\u0010\r\u001a\u00020\u000e2\b\b\u0001\u0010\u000f\u001a\u00020\u0004H\u0017J&\u0010\u0010\u001a\u00020\f2\b\b\u0001\u0010\r\u001a\u00020\u000e2\b\b\u0001\u0010\u000f\u001a\u00020\u00042\b\b\u0001\u0010\u0011\u001a\u00020\u0004H\u0017J\u0012\u0010\u0012\u001a\u00020\u00132\b\b\u0001\u0010\r\u001a\u00020\u0003H\u0017J\"\u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00170\u00160\u00152\u0006\u0010\u0018\u001a\u00020\u0019H\u0017J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0018\u001a\u00020\u0019H\u0017J\u0012\u0010\u001b\u001a\u00020\u00032\b\b\u0001\u0010\u001c\u001a\u00020\u0004H\u0017J\u000e\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u001eH\u0017R\u000e\u0010\t\u001a\u00020\u0004X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001f"}, d2 = {"Lfr/mma/df/codinggame/api/feature/player/PlayerResource;", "Lfr/mma/df/codinggame/api/feature/backoffice/AbstractBackOfficeResource;", "Lfr/mma/df/codinggame/api/feature/player/Player;", "Lfr/mma/df/codinggame/api/feature/player/PlayerDto;", "", "service", "Lfr/mma/df/codinggame/api/feature/player/PlayerService;", "storageService", "Lfr/mma/df/codinggame/api/feature/storage/StorageService;", "adminSecretCode", "(Lfr/mma/df/codinggame/api/feature/player/PlayerService;Lfr/mma/df/codinggame/api/feature/storage/StorageService;Ljava/lang/String;)V", "create", "Lfr/mma/df/codinggame/api/feature/player/CodingGameIdDTO;", "player", "Lfr/mma/df/codinggame/api/feature/player/PlayerRegistrationDTO;", "signUpCode", "createAdminAccount", "adminSecret", "creditMoney", "", "getMyPlayer", "Lorg/springframework/http/ResponseEntity;", "", "", "authentication", "Lorg/springframework/security/core/Authentication;", "getPlayer", "read", "id", "readAll", "", "3026-backend"})
public class PlayerResource extends fr.mma.df.codinggame.api.feature.backoffice.AbstractBackOfficeResource<fr.mma.df.codinggame.api.feature.player.Player, fr.mma.df.codinggame.api.feature.player.PlayerDto, java.lang.String> {
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.player.PlayerService service = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.storage.StorageService storageService = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String adminSecretCode = null;
    
    public PlayerResource(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.player.PlayerService service, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.storage.StorageService storageService, @org.springframework.beans.factory.annotation.Value(value = "${admin.account.creation.secret.code}")
    @org.jetbrains.annotations.NotNull()
    java.lang.String adminSecretCode) {
        super(null);
    }
    
    @org.springframework.web.bind.annotation.GetMapping(value = {"/{id}"})
    @org.springframework.security.access.prepost.PreAuthorize(value = "hasRole(\'ADMIN\')")
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public fr.mma.df.codinggame.api.feature.player.PlayerDto read(@org.springframework.web.bind.annotation.PathVariable()
    @org.jetbrains.annotations.NotNull()
    java.lang.String id) {
        return null;
    }
    
    @org.springframework.web.bind.annotation.GetMapping()
    @org.springframework.security.access.prepost.PreAuthorize(value = "hasRole(\'ADMIN\')")
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.util.List<fr.mma.df.codinggame.api.feature.player.PlayerDto> readAll() {
        return null;
    }
    
    @jakarta.annotation.security.PermitAll()
    @org.springframework.web.bind.annotation.PostMapping(value = {"/register"})
    @org.springframework.web.bind.annotation.ResponseStatus(value = org.springframework.http.HttpStatus.CREATED)
    @org.jetbrains.annotations.NotNull()
    public fr.mma.df.codinggame.api.feature.player.CodingGameIdDTO create(@org.springframework.web.bind.annotation.RequestBody()
    @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.player.PlayerRegistrationDTO player, @org.springframework.web.bind.annotation.RequestHeader(value = "codinggame-signupcode")
    @org.jetbrains.annotations.NotNull()
    java.lang.String signUpCode) {
        return null;
    }
    
    @org.springframework.web.bind.annotation.PostMapping(value = {"/register/admin"})
    @org.springframework.web.bind.annotation.ResponseStatus(value = org.springframework.http.HttpStatus.CREATED)
    @org.jetbrains.annotations.NotNull()
    public fr.mma.df.codinggame.api.feature.player.CodingGameIdDTO createAdminAccount(@org.springframework.web.bind.annotation.RequestBody()
    @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.player.PlayerRegistrationDTO player, @org.springframework.web.bind.annotation.RequestHeader(value = "codinggame-signupcode")
    @org.jetbrains.annotations.NotNull()
    java.lang.String signUpCode, @org.springframework.web.bind.annotation.RequestHeader(value = "admin-secret-code")
    @org.jetbrains.annotations.NotNull()
    java.lang.String adminSecret) {
        return null;
    }
    
    @org.springframework.web.bind.annotation.GetMapping(value = {"/details"})
    @org.springframework.security.access.prepost.PreAuthorize(value = "hasRole(\'USER\')")
    @org.jetbrains.annotations.Nullable()
    public fr.mma.df.codinggame.api.feature.player.PlayerDto getPlayer(@org.jetbrains.annotations.NotNull()
    org.springframework.security.core.Authentication authentication) {
        return null;
    }
    
    @org.springframework.web.bind.annotation.GetMapping(value = {"/me"})
    @org.springframework.security.access.prepost.PreAuthorize(value = "hasRole(\'USER\')")
    @org.jetbrains.annotations.NotNull()
    public org.springframework.http.ResponseEntity<java.util.Map<java.lang.String, java.lang.Object>> getMyPlayer(@org.jetbrains.annotations.NotNull()
    org.springframework.security.core.Authentication authentication) {
        return null;
    }
    
    @org.springframework.web.bind.annotation.PostMapping(value = {"/money/credit"})
    @org.springframework.web.bind.annotation.ResponseStatus(value = org.springframework.http.HttpStatus.NO_CONTENT)
    @org.springframework.security.access.prepost.PreAuthorize(value = "hasRole(\'ADMIN\')")
    public void creditMoney(@org.springframework.web.bind.annotation.RequestBody()
    @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.player.PlayerDto player) {
    }
}