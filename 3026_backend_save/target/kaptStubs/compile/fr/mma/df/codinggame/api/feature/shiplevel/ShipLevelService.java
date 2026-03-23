package fr.mma.df.codinggame.api.feature.shiplevel;

@org.springframework.stereotype.Service()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\b\u0017\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B-\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u00a2\u0006\u0002\u0010\u000fJ\b\u0010\u0013\u001a\u00020\u0014H\u0012J\u0010\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004H\u0016J$\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00040\u00182\u0006\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u001cH\u0012J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0016\u001a\u00020\u0004H\u0016J\u0010\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0004H\u0017J\u000e\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00030!H\u0017R\u0016\u0010\u0010\u001a\n \u0012*\u0004\u0018\u00010\u00110\u0011X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\""}, d2 = {"Lfr/mma/df/codinggame/api/feature/shiplevel/ShipLevelService;", "Lfr/mma/df/codinggame/api/feature/backoffice/AbstractBackOfficeService;", "Lfr/mma/df/codinggame/api/feature/shiplevel/ShipLevel;", "Lfr/mma/df/codinggame/api/feature/shiplevel/ShipLevelDto;", "", "repository", "Lfr/mma/df/codinggame/api/feature/shiplevel/ShipLevelRepository;", "mapper", "Lfr/mma/df/codinggame/api/feature/shiplevel/ShipLevelMapper;", "playerRepository", "Lfr/mma/df/codinggame/api/feature/player/PlayerRepository;", "serverParameters", "Lfr/mma/df/codinggame/api/config/parameters/ServerParameters;", "resourceBusinessService", "Lfr/mma/df/codinggame/api/feature/resource/ResourceBusinessService;", "(Lfr/mma/df/codinggame/api/feature/shiplevel/ShipLevelRepository;Lfr/mma/df/codinggame/api/feature/shiplevel/ShipLevelMapper;Lfr/mma/df/codinggame/api/feature/player/PlayerRepository;Lfr/mma/df/codinggame/api/config/parameters/ServerParameters;Lfr/mma/df/codinggame/api/feature/resource/ResourceBusinessService;)V", "logger", "Lorg/slf4j/Logger;", "kotlin.jvm.PlatformType", "getAuthenticatedPlayer", "Lfr/mma/df/codinggame/api/feature/player/Player;", "getMaxMovementPerLevel", "id", "resolveShipCosts", "", "", "player", "param", "Lfr/mma/df/codinggame/api/config/parameters/ShipLevelParameterDto;", "shipLevelExists", "", "showShipLevel", "showShipLevels", "", "3026-backend"})
public class ShipLevelService extends fr.mma.df.codinggame.api.feature.backoffice.AbstractBackOfficeService<fr.mma.df.codinggame.api.feature.shiplevel.ShipLevel, fr.mma.df.codinggame.api.feature.shiplevel.ShipLevelDto, java.lang.Integer> {
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.shiplevel.ShipLevelRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.shiplevel.ShipLevelMapper mapper = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.player.PlayerRepository playerRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.config.parameters.ServerParameters serverParameters = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.resource.ResourceBusinessService resourceBusinessService = null;
    private final org.slf4j.Logger logger = null;
    
    public ShipLevelService(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.shiplevel.ShipLevelRepository repository, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.shiplevel.ShipLevelMapper mapper, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.player.PlayerRepository playerRepository, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.config.parameters.ServerParameters serverParameters, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.resource.ResourceBusinessService resourceBusinessService) {
        super(null, null);
    }
    
    /**
     * Retourne tous les niveaux de bateau avec les coûts résolus selon le joueur connecté.
     */
    @jakarta.transaction.Transactional()
    @org.jetbrains.annotations.NotNull()
    public java.util.List<fr.mma.df.codinggame.api.feature.shiplevel.ShipLevelDto> showShipLevels() {
        return null;
    }
    
    /**
     * Retourne un niveau de bateau avec les coûts résolus selon le joueur connecté.
     * Lève une exception si le niveau n'existe pas.
     */
    @jakarta.transaction.Transactional()
    @org.jetbrains.annotations.NotNull()
    public fr.mma.df.codinggame.api.feature.shiplevel.ShipLevelDto showShipLevel(int id) {
        return null;
    }
    
    /**
     * Vérifie qu'un niveau de bateau existe dans ServerParameters.
     */
    public boolean shipLevelExists(int id) {
        return false;
    }
    
    /**
     * Retourne le nombre de mouvements maximum pour un niveau donné.
     */
    public int getMaxMovementPerLevel(int id) {
        return 0;
    }
    
    /**
     * Résout les coûts Pers/A/B en noms de ressources réels selon le joueur.
     * Utilise ResourceBusinessService.buildCosts() pour la résolution.
     */
    private java.util.Map<java.lang.String, java.lang.Integer> resolveShipCosts(fr.mma.df.codinggame.api.feature.player.Player player, fr.mma.df.codinggame.api.config.parameters.ShipLevelParameterDto param) {
        return null;
    }
    
    /**
     * Récupère le joueur authentifié depuis le SecurityContext.
     */
    private fr.mma.df.codinggame.api.feature.player.Player getAuthenticatedPlayer() {
        return null;
    }
}