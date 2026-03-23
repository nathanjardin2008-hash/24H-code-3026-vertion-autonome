package fr.mma.df.codinggame.api.feature.discovered.islands;

@org.springframework.stereotype.Service()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B5\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u00a2\u0006\u0002\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0004H\u0016J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0003H\u0016J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0004H\u0017J\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u001d\u001a\u00020\u0004H\u0016J\u0016\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u001d\u001a\u00020\u0004H\u0016J\u0018\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0004H\u0017J\u0018\u0010 \u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\"H\u0017R\u000e\u0010\u000b\u001a\u00020\fX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006#"}, d2 = {"Lfr/mma/df/codinggame/api/feature/discovered/islands/DiscoveredIslandsService;", "Lfr/mma/df/codinggame/api/feature/backoffice/AbstractBackOfficeService;", "Lfr/mma/df/codinggame/api/feature/discovered/islands/DiscoveredIslands;", "Lfr/mma/df/codinggame/api/feature/discovered/islands/DiscoveredIslandsDto;", "", "repository", "Lfr/mma/df/codinggame/api/feature/discovered/islands/DiscoveredIslandsRepository;", "mapper", "Lfr/mma/df/codinggame/api/feature/discovered/islands/DiscoveredIslandsMapper;", "playerRepository", "Lfr/mma/df/codinggame/api/feature/player/PlayerRepository;", "islandRepository", "Lfr/mma/df/codinggame/api/feature/island/IslandRepository;", "messageService", "Lfr/mma/df/codinggame/api/feature/message/MessageService;", "serverParameters", "Lfr/mma/df/codinggame/api/config/parameters/ServerParameters;", "(Lfr/mma/df/codinggame/api/feature/discovered/islands/DiscoveredIslandsRepository;Lfr/mma/df/codinggame/api/feature/discovered/islands/DiscoveredIslandsMapper;Lfr/mma/df/codinggame/api/feature/player/PlayerRepository;Lfr/mma/df/codinggame/api/feature/island/IslandRepository;Lfr/mma/df/codinggame/api/feature/message/MessageService;Lfr/mma/df/codinggame/api/config/parameters/ServerParameters;)V", "countNumberOfTimeIslandAcknowledged", "", "islandId", "create", "dto", "deleteDiscoveredIslandsNotKnown", "", "idPlayer", "getKnownIslandByPlayerId", "", "Lfr/mma/df/codinggame/api/feature/island/Island;", "playerId", "getVisitedIslandByPlayerId", "rewardDiscoverIsland", "updateStatusOnPlayerDiscoveredIslands", "targetState", "Lfr/mma/df/codinggame/api/feature/island/IslandStateEnum;", "3026-backend"})
public class DiscoveredIslandsService extends fr.mma.df.codinggame.api.feature.backoffice.AbstractBackOfficeService<fr.mma.df.codinggame.api.feature.discovered.islands.DiscoveredIslands, fr.mma.df.codinggame.api.feature.discovered.islands.DiscoveredIslandsDto, java.lang.String> {
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.discovered.islands.DiscoveredIslandsRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.discovered.islands.DiscoveredIslandsMapper mapper = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.player.PlayerRepository playerRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.island.IslandRepository islandRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.message.MessageService messageService = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.config.parameters.ServerParameters serverParameters = null;
    
    public DiscoveredIslandsService(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.discovered.islands.DiscoveredIslandsRepository repository, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.discovered.islands.DiscoveredIslandsMapper mapper, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.player.PlayerRepository playerRepository, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.island.IslandRepository islandRepository, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.message.MessageService messageService, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.config.parameters.ServerParameters serverParameters) {
        super(null, null);
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public fr.mma.df.codinggame.api.feature.discovered.islands.DiscoveredIslandsDto create(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.discovered.islands.DiscoveredIslandsDto dto) {
        return null;
    }
    
    public int countNumberOfTimeIslandAcknowledged(@org.jetbrains.annotations.NotNull()
    java.lang.String islandId) {
        return 0;
    }
    
    @org.springframework.transaction.annotation.Transactional()
    public void updateStatusOnPlayerDiscoveredIslands(@org.jetbrains.annotations.NotNull()
    java.lang.String idPlayer, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.island.IslandStateEnum targetState) {
    }
    
    @org.springframework.transaction.annotation.Transactional()
    public void deleteDiscoveredIslandsNotKnown(@org.jetbrains.annotations.NotNull()
    java.lang.String idPlayer) {
    }
    
    @org.springframework.transaction.annotation.Transactional()
    public int rewardDiscoverIsland(@org.jetbrains.annotations.NotNull()
    java.lang.String playerId, @org.jetbrains.annotations.NotNull()
    java.lang.String islandId) {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public java.util.List<fr.mma.df.codinggame.api.feature.island.Island> getKnownIslandByPlayerId(@org.jetbrains.annotations.NotNull()
    java.lang.String playerId) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public java.util.List<fr.mma.df.codinggame.api.feature.island.Island> getVisitedIslandByPlayerId(@org.jetbrains.annotations.NotNull()
    java.lang.String playerId) {
        return null;
    }
}