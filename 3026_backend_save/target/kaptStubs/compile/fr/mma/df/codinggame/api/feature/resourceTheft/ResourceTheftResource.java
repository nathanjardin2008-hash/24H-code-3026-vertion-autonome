package fr.mma.df.codinggame.api.feature.resourceTheft;

@org.springframework.web.bind.annotation.RestController()
@org.springframework.web.bind.annotation.RequestMapping(value = {"/thefts"})
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0017J\u0012\u0010\n\u001a\u00020\t2\b\b\u0001\u0010\u000b\u001a\u00020\fH\u0017J\u0012\u0010\r\u001a\u00020\t2\b\b\u0001\u0010\u000b\u001a\u00020\u000eH\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2 = {"Lfr/mma/df/codinggame/api/feature/resourceTheft/ResourceTheftResource;", "", "service", "Lfr/mma/df/codinggame/api/feature/resourceTheft/ResourceTheftService;", "mapper", "Lfr/mma/df/codinggame/api/feature/resourceTheft/ResourceTheftMapper;", "(Lfr/mma/df/codinggame/api/feature/resourceTheft/ResourceTheftService;Lfr/mma/df/codinggame/api/feature/resourceTheft/ResourceTheftMapper;)V", "getPlayerThiefs", "", "Lfr/mma/df/codinggame/api/feature/resourceTheft/ResourceTheftDto;", "triggerAdmin", "req", "Lfr/mma/df/codinggame/api/feature/resourceTheft/AdminTheftRequestDto;", "triggerPlayer", "Lfr/mma/df/codinggame/api/feature/resourceTheft/PlayerTheftRequestDto;", "3026-backend"})
public class ResourceTheftResource {
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.resourceTheft.ResourceTheftService service = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.resourceTheft.ResourceTheftMapper mapper = null;
    
    public ResourceTheftResource(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.resourceTheft.ResourceTheftService service, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.resourceTheft.ResourceTheftMapper mapper) {
        super();
    }
    
    @org.springframework.web.bind.annotation.PostMapping(value = {"/admin"})
    @org.springframework.security.access.prepost.PreAuthorize(value = "hasRole(\'ADMIN\')")
    @org.jetbrains.annotations.NotNull()
    public fr.mma.df.codinggame.api.feature.resourceTheft.ResourceTheftDto triggerAdmin(@org.springframework.web.bind.annotation.RequestBody()
    @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.resourceTheft.AdminTheftRequestDto req) {
        return null;
    }
    
    @org.springframework.web.bind.annotation.PostMapping(value = {"/player"})
    @org.springframework.security.access.prepost.PreAuthorize(value = "hasRole(\'USER\')")
    @org.jetbrains.annotations.NotNull()
    public fr.mma.df.codinggame.api.feature.resourceTheft.ResourceTheftDto triggerPlayer(@org.springframework.web.bind.annotation.RequestBody()
    @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.resourceTheft.PlayerTheftRequestDto req) {
        return null;
    }
    
    @org.springframework.web.bind.annotation.GetMapping()
    @org.springframework.security.access.prepost.PreAuthorize(value = "hasRole(\'USER\')")
    @org.jetbrains.annotations.NotNull()
    public java.util.List<fr.mma.df.codinggame.api.feature.resourceTheft.ResourceTheftDto> getPlayerThiefs() {
        return null;
    }
}