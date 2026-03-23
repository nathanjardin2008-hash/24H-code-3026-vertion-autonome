package fr.mma.df.codinggame.api.feature.resource;

@org.springframework.web.bind.annotation.RestController()
@org.springframework.web.bind.annotation.RequestMapping(value = {"/resources"})
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\b\u0017\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\fH\u0017R\u0016\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\tX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2 = {"Lfr/mma/df/codinggame/api/feature/resource/ResourceResource;", "Lfr/mma/df/codinggame/api/feature/backoffice/AbstractBackOfficeResource;", "Lfr/mma/df/codinggame/api/feature/resource/Resource;", "Lfr/mma/df/codinggame/api/feature/resource/ResourceDto;", "", "resourceService", "Lfr/mma/df/codinggame/api/feature/resource/ResourceService;", "(Lfr/mma/df/codinggame/api/feature/resource/ResourceService;)V", "log", "Lorg/slf4j/Logger;", "kotlin.jvm.PlatformType", "readAll", "", "3026-backend"})
public class ResourceResource extends fr.mma.df.codinggame.api.feature.backoffice.AbstractBackOfficeResource<fr.mma.df.codinggame.api.feature.resource.Resource, fr.mma.df.codinggame.api.feature.resource.ResourceDto, java.lang.String> {
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.resource.ResourceService resourceService = null;
    private final org.slf4j.Logger log = null;
    
    public ResourceResource(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.resource.ResourceService resourceService) {
        super(null);
    }
    
    /**
     * Retourne toutes les ressources du joueur authentifié.
     * Accessible aux joueurs (USER) contrairement au readAll() admin hérité.
     */
    @org.springframework.web.bind.annotation.GetMapping()
    @org.springframework.security.access.prepost.PreAuthorize(value = "hasRole(\'USER\')")
    @org.springframework.web.bind.annotation.ResponseStatus(value = org.springframework.http.HttpStatus.OK)
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.util.List<fr.mma.df.codinggame.api.feature.resource.ResourceDto> readAll() {
        return null;
    }
}