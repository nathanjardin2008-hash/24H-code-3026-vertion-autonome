package fr.mma.df.codinggame.api.feature.playerBo;

@org.springframework.stereotype.Service()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u00a2\u0006\u0002\u0010\u000eJ\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u00162\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u000e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0016H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0019"}, d2 = {"Lfr/mma/df/codinggame/api/feature/playerBo/PlayerBoService;", "", "playerRepository", "Lfr/mma/df/codinggame/api/feature/player/PlayerRepository;", "playerBOMapper", "Lfr/mma/df/codinggame/api/feature/playerBo/PlayerBoMapper;", "positionHistoryRepository", "Lfr/mma/df/codinggame/api/feature/positionhistory/PositionHistoryRepository;", "resourceMapper", "Lfr/mma/df/codinggame/api/feature/resource/ResourceMapper;", "shipMapper", "Lfr/mma/df/codinggame/api/feature/ship/ShipMapper;", "positionHistoryMapper", "Lfr/mma/df/codinggame/api/feature/positionhistory/PositionHistoryMapper;", "(Lfr/mma/df/codinggame/api/feature/player/PlayerRepository;Lfr/mma/df/codinggame/api/feature/playerBo/PlayerBoMapper;Lfr/mma/df/codinggame/api/feature/positionhistory/PositionHistoryRepository;Lfr/mma/df/codinggame/api/feature/resource/ResourceMapper;Lfr/mma/df/codinggame/api/feature/ship/ShipMapper;Lfr/mma/df/codinggame/api/feature/positionhistory/PositionHistoryMapper;)V", "getPlayerBO", "Lfr/mma/df/codinggame/api/feature/playerBo/PlayerBO;", "playerId", "", "limit", "", "listPlayerBO", "", "listRankedPlayers", "Lfr/mma/df/codinggame/api/feature/playerBo/RankedPlayer;", "3026-backend"})
public class PlayerBoService {
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.player.PlayerRepository playerRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.playerBo.PlayerBoMapper playerBOMapper = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.positionhistory.PositionHistoryRepository positionHistoryRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.resource.ResourceMapper resourceMapper = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.ship.ShipMapper shipMapper = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.positionhistory.PositionHistoryMapper positionHistoryMapper = null;
    
    public PlayerBoService(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.player.PlayerRepository playerRepository, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.playerBo.PlayerBoMapper playerBOMapper, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.positionhistory.PositionHistoryRepository positionHistoryRepository, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.resource.ResourceMapper resourceMapper, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.ship.ShipMapper shipMapper, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.positionhistory.PositionHistoryMapper positionHistoryMapper) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public java.util.List<fr.mma.df.codinggame.api.feature.playerBo.PlayerBO> listPlayerBO(int limit) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public java.util.List<fr.mma.df.codinggame.api.feature.playerBo.RankedPlayer> listRankedPlayers() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public fr.mma.df.codinggame.api.feature.playerBo.PlayerBO getPlayerBO(@org.jetbrains.annotations.NotNull()
    java.lang.String playerId, int limit) {
        return null;
    }
}