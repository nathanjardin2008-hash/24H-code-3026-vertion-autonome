package fr.mma.df.codinggame.api.feature.playerBo;

@org.springframework.web.bind.annotation.RestController()
@org.springframework.web.bind.annotation.RequestMapping(value = {"/boPlayers"})
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u001e\u0010\u0007\u001a\u00020\u00012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0001\u0010\n\u001a\u00020\u000bH\u0017J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2 = {"Lfr/mma/df/codinggame/api/feature/playerBo/PlayerBoResource;", "", "playerBoService", "Lfr/mma/df/codinggame/api/feature/playerBo/PlayerBoService;", "islandService", "Lfr/mma/df/codinggame/api/feature/island/IslandService;", "(Lfr/mma/df/codinggame/api/feature/playerBo/PlayerBoService;Lfr/mma/df/codinggame/api/feature/island/IslandService;)V", "getPlayerBOs", "playerId", "", "limit", "", "getPlayerRanking", "", "Lfr/mma/df/codinggame/api/feature/playerBo/RankedPlayer;", "3026-backend"})
public class PlayerBoResource {
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.playerBo.PlayerBoService playerBoService = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.island.IslandService islandService = null;
    
    public PlayerBoResource(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.playerBo.PlayerBoService playerBoService, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.island.IslandService islandService) {
        super();
    }
    
    /**
     * GET /boPlayers?playerId=xxx&limit=10
     * - si playerId est présent → retourne UN PlayerBO
     * - sinon → retourne la liste complète
     */
    @org.springframework.web.bind.annotation.GetMapping()
    @org.jetbrains.annotations.NotNull()
    public java.lang.Object getPlayerBOs(@org.springframework.web.bind.annotation.RequestParam(required = false)
    @org.jetbrains.annotations.Nullable()
    java.lang.String playerId, @org.springframework.web.bind.annotation.RequestParam(required = false, defaultValue = "1")
    int limit) {
        return null;
    }
    
    @org.springframework.web.bind.annotation.GetMapping(value = {"/ranking"})
    @org.jetbrains.annotations.NotNull()
    public java.util.List<fr.mma.df.codinggame.api.feature.playerBo.RankedPlayer> getPlayerRanking() {
        return null;
    }
}