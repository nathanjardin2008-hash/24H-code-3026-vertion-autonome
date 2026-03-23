package fr.mma.df.codinggame.api.feature.ship;

@org.springframework.web.bind.annotation.RestController()
@org.springframework.web.bind.annotation.RequestMapping(value = {"/ship"})
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0017J\u0012\u0010\u0007\u001a\u00020\b2\b\b\u0001\u0010\t\u001a\u00020\nH\u0017J\b\u0010\u000b\u001a\u00020\fH\u0017J\b\u0010\r\u001a\u00020\u000eH\u0017J\u0012\u0010\u000f\u001a\u00020\f2\b\b\u0001\u0010\u0010\u001a\u00020\u0011H\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2 = {"Lfr/mma/df/codinggame/api/feature/ship/ShipResource;", "", "service", "Lfr/mma/df/codinggame/api/feature/ship/ShipService;", "(Lfr/mma/df/codinggame/api/feature/ship/ShipService;)V", "create", "Lfr/mma/df/codinggame/api/feature/ship/ShipIdDto;", "move", "Lfr/mma/df/codinggame/api/feature/ship/MovementResponseDto;", "movement", "Lfr/mma/df/codinggame/api/feature/ship/MovementRequestDto;", "read", "Lfr/mma/df/codinggame/api/feature/ship/ShipDto;", "readNextLevel", "Lfr/mma/df/codinggame/api/feature/shiplevel/ShipLevelDto;", "upgrade", "upgradePayload", "Lfr/mma/df/codinggame/api/feature/ship/UpgradePayload;", "3026-backend"})
public class ShipResource {
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.ship.ShipService service = null;
    
    public ShipResource(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.ship.ShipService service) {
        super();
    }
    
    /**
     * Retourne les informations du bateau du joueur connecté.
     */
    @org.springframework.web.bind.annotation.GetMapping()
    @org.springframework.security.access.prepost.PreAuthorize(value = "hasRole(\'USER\')")
    @org.springframework.web.bind.annotation.ResponseStatus(value = org.springframework.http.HttpStatus.OK)
    @org.jetbrains.annotations.NotNull()
    public fr.mma.df.codinggame.api.feature.ship.ShipDto read() {
        return null;
    }
    
    /**
     * Retourne les caractéristiques du prochain niveau de bateau.
     * Permet au joueur de savoir ce qu'il faut pour upgrader.
     */
    @org.springframework.web.bind.annotation.GetMapping(value = {"/next-level"})
    @org.springframework.security.access.prepost.PreAuthorize(value = "hasRole(\'USER\')")
    @org.springframework.web.bind.annotation.ResponseStatus(value = org.springframework.http.HttpStatus.OK)
    @org.jetbrains.annotations.NotNull()
    public fr.mma.df.codinggame.api.feature.shiplevel.ShipLevelDto readNextLevel() {
        return null;
    }
    
    @org.springframework.web.bind.annotation.PostMapping(value = {"/build"})
    @org.springframework.security.access.prepost.PreAuthorize(value = "hasRole(\'USER\')")
    @org.springframework.web.bind.annotation.ResponseStatus(value = org.springframework.http.HttpStatus.CREATED)
    @org.jetbrains.annotations.NotNull()
    public fr.mma.df.codinggame.api.feature.ship.ShipIdDto create() {
        return null;
    }
    
    @org.springframework.web.bind.annotation.PutMapping(value = {"/upgrade"})
    @org.springframework.security.access.prepost.PreAuthorize(value = "hasRole(\'USER\')")
    @org.jetbrains.annotations.NotNull()
    public fr.mma.df.codinggame.api.feature.ship.ShipDto upgrade(@org.springframework.web.bind.annotation.RequestBody()
    @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.ship.UpgradePayload upgradePayload) {
        return null;
    }
    
    @org.springframework.web.bind.annotation.PostMapping(value = {"/move"})
    @org.springframework.security.access.prepost.PreAuthorize(value = "hasRole(\'USER\')")
    @org.springframework.web.bind.annotation.ResponseStatus(value = org.springframework.http.HttpStatus.OK)
    @org.jetbrains.annotations.NotNull()
    public fr.mma.df.codinggame.api.feature.ship.MovementResponseDto move(@org.springframework.web.bind.annotation.RequestBody()
    @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.ship.MovementRequestDto movement) {
        return null;
    }
}