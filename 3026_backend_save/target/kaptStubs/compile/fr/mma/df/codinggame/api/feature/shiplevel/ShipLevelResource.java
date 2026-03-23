package fr.mma.df.codinggame.api.feature.shiplevel;

@org.springframework.web.bind.annotation.RestController()
@io.swagger.v3.oas.annotations.tags.Tag(name = "Ship-Level Controller", description = "Op\u00e9rations li\u00e9es \u00e0 aux niveaux des vaisseaux")
@org.springframework.web.bind.annotation.RequestMapping(value = {"/ship-levels"}, produces = {"application/json"})
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\b\u0017\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\u0012\u0010\b\u001a\u00020\u00032\b\b\u0001\u0010\t\u001a\u00020\u0004H\u0017J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bH\u0017R\u000e\u0010\u0005\u001a\u00020\u0006X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2 = {"Lfr/mma/df/codinggame/api/feature/shiplevel/ShipLevelResource;", "Lfr/mma/df/codinggame/api/feature/backoffice/AbstractBackOfficeResource;", "Lfr/mma/df/codinggame/api/feature/shiplevel/ShipLevel;", "Lfr/mma/df/codinggame/api/feature/shiplevel/ShipLevelDto;", "", "shipLevelService", "Lfr/mma/df/codinggame/api/feature/shiplevel/ShipLevelService;", "(Lfr/mma/df/codinggame/api/feature/shiplevel/ShipLevelService;)V", "read", "id", "readAll", "", "3026-backend"})
public class ShipLevelResource extends fr.mma.df.codinggame.api.feature.backoffice.AbstractBackOfficeResource<fr.mma.df.codinggame.api.feature.shiplevel.ShipLevel, fr.mma.df.codinggame.api.feature.shiplevel.ShipLevelDto, java.lang.Integer> {
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.shiplevel.ShipLevelService shipLevelService = null;
    
    public ShipLevelResource(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.shiplevel.ShipLevelService shipLevelService) {
        super(null);
    }
    
    @org.springframework.web.bind.annotation.GetMapping()
    @org.springframework.security.access.prepost.PreAuthorize(value = "hasRole(\'ADMIN\')")
    @org.springframework.web.bind.annotation.ResponseStatus(value = org.springframework.http.HttpStatus.OK)
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.util.List<fr.mma.df.codinggame.api.feature.shiplevel.ShipLevelDto> readAll() {
        return null;
    }
    
    @org.springframework.web.bind.annotation.GetMapping(value = {"/{id}"})
    @org.springframework.security.access.prepost.PreAuthorize(value = "hasRole(\'ADMIN\')")
    @org.springframework.web.bind.annotation.ResponseStatus(value = org.springframework.http.HttpStatus.OK)
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public fr.mma.df.codinggame.api.feature.shiplevel.ShipLevelDto read(@org.springframework.web.bind.annotation.PathVariable()
    int id) {
        return null;
    }
}