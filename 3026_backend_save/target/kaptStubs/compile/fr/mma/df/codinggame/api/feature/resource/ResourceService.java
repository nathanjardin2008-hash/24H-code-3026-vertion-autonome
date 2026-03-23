package fr.mma.df.codinggame.api.feature.resource;

@org.springframework.stereotype.Service()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\b\u0017\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B-\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u00a2\u0006\u0002\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0003H\u0016J\u000e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0013H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2 = {"Lfr/mma/df/codinggame/api/feature/resource/ResourceService;", "Lfr/mma/df/codinggame/api/feature/backoffice/AbstractBackOfficeService;", "Lfr/mma/df/codinggame/api/feature/resource/Resource;", "Lfr/mma/df/codinggame/api/feature/resource/ResourceDto;", "", "repository", "Lfr/mma/df/codinggame/api/feature/resource/ResourceRepository;", "mapper", "Lfr/mma/df/codinggame/api/feature/resource/ResourceMapper;", "playerService", "Lfr/mma/df/codinggame/api/feature/player/PlayerService;", "playerRepository", "Lfr/mma/df/codinggame/api/feature/player/PlayerRepository;", "resourceBusinessService", "Lfr/mma/df/codinggame/api/feature/resource/ResourceBusinessService;", "(Lfr/mma/df/codinggame/api/feature/resource/ResourceRepository;Lfr/mma/df/codinggame/api/feature/resource/ResourceMapper;Lfr/mma/df/codinggame/api/feature/player/PlayerService;Lfr/mma/df/codinggame/api/feature/player/PlayerRepository;Lfr/mma/df/codinggame/api/feature/resource/ResourceBusinessService;)V", "create", "dto", "readAllForCurrentPlayer", "", "3026-backend"})
public class ResourceService extends fr.mma.df.codinggame.api.feature.backoffice.AbstractBackOfficeService<fr.mma.df.codinggame.api.feature.resource.Resource, fr.mma.df.codinggame.api.feature.resource.ResourceDto, java.lang.String> {
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.resource.ResourceRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.resource.ResourceMapper mapper = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.player.PlayerService playerService = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.player.PlayerRepository playerRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.resource.ResourceBusinessService resourceBusinessService = null;
    
    public ResourceService(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.resource.ResourceRepository repository, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.resource.ResourceMapper mapper, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.player.PlayerService playerService, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.player.PlayerRepository playerRepository, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.resource.ResourceBusinessService resourceBusinessService) {
        super(null, null);
    }
    
    /**
     * Retourne toutes les ressources du joueur authentifié
     */
    @org.jetbrains.annotations.NotNull()
    public java.util.List<fr.mma.df.codinggame.api.feature.resource.ResourceDto> readAllForCurrentPlayer() {
        return null;
    }
    
    /**
     * Ajoute une quantité à une ressource existante du joueur.
     * Utilise addQty pour respecter les limites de stockage et notifier le joueur.
     * Ne crée pas de nouvelle ressource — chaque joueur a exactement 3 ressources.
     */
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public fr.mma.df.codinggame.api.feature.resource.ResourceDto create(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.resource.ResourceDto dto) {
        return null;
    }
}