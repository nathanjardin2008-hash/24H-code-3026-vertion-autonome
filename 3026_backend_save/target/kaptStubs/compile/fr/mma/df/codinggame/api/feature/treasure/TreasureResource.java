package fr.mma.df.codinggame.api.feature.treasure;

@org.springframework.web.bind.annotation.RestController()
@org.springframework.web.bind.annotation.RequestMapping(value = {"/treasures"})
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\u001e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\u000e\b\u0001\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\tH\u0017J\u0012\u0010\f\u001a\u00020\u00032\b\b\u0001\u0010\r\u001a\u00020\u000eH\u0017J\b\u0010\u000f\u001a\u00020\u0003H\u0017R\u000e\u0010\u0005\u001a\u00020\u0006X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"}, d2 = {"Lfr/mma/df/codinggame/api/feature/treasure/TreasureResource;", "Lfr/mma/df/codinggame/api/feature/backoffice/AbstractBackOfficeResource;", "Lfr/mma/df/codinggame/api/feature/treasure/Treasure;", "Lfr/mma/df/codinggame/api/feature/treasure/TreasureDto;", "", "treasureService", "Lfr/mma/df/codinggame/api/feature/treasure/TreasureService;", "(Lfr/mma/df/codinggame/api/feature/treasure/TreasureService;)V", "createBulk", "", "requests", "Lfr/mma/df/codinggame/api/feature/treasure/TreasureCreateRequest;", "createWithXY", "request", "Lfr/mma/df/codinggame/api/feature/treasure/TreasureCreateWithXYRequest;", "search", "3026-backend"})
public class TreasureResource extends fr.mma.df.codinggame.api.feature.backoffice.AbstractBackOfficeResource<fr.mma.df.codinggame.api.feature.treasure.Treasure, fr.mma.df.codinggame.api.feature.treasure.TreasureDto, java.lang.String> {
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.treasure.TreasureService treasureService = null;
    
    public TreasureResource(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.treasure.TreasureService treasureService) {
        super(null);
    }
    
    @org.springframework.web.bind.annotation.PostMapping(value = {"/withcoords"})
    @org.springframework.security.access.prepost.PreAuthorize(value = "hasRole(\'ADMIN\')")
    @org.jetbrains.annotations.NotNull()
    public fr.mma.df.codinggame.api.feature.treasure.TreasureDto createWithXY(@jakarta.validation.Valid()
    @org.springframework.web.bind.annotation.RequestBody()
    @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.treasure.TreasureCreateWithXYRequest request) {
        return null;
    }
    
    @org.springframework.web.bind.annotation.PostMapping(value = {"/bulk"})
    @org.springframework.security.access.prepost.PreAuthorize(value = "hasRole(\'ADMIN\')")
    @org.jetbrains.annotations.NotNull()
    public java.util.List<fr.mma.df.codinggame.api.feature.treasure.TreasureDto> createBulk(@jakarta.validation.Valid()
    @org.springframework.web.bind.annotation.RequestBody()
    @org.jetbrains.annotations.NotNull()
    java.util.List<fr.mma.df.codinggame.api.feature.treasure.TreasureCreateRequest> requests) {
        return null;
    }
    
    /**
     * Cherche et réclame un trésor situé sur une cellule.
     *
     * Le playerId est extrait automatiquement du contexte d'authentification (header codinggame-id).
     *
     * @param cellId identifiant de la Cell à explorer
     * @return TreasureDto si un trésor a été trouvé et réclaimé
     * @throws BusinessException si aucun trésor n'existe sur la cellule
     */
    @org.springframework.web.bind.annotation.PostMapping(value = {"/search"})
    @fr.mma.df.codinggame.api.config.ratelimit.RateLimited(rate = 15000)
    @org.jetbrains.annotations.NotNull()
    public fr.mma.df.codinggame.api.feature.treasure.TreasureDto search() {
        return null;
    }
}